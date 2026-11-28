package com.apps.practiceprojects.meetingnotes;


import com.apps.practiceprojects.llm.LLMClient;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MeetingNotesService {

    private static final Map<String, Object> MEETING_MINUTES_SCHEMA = Map.of(
            "type", "object",
            "properties", Map.of(
                    "summary", Map.of("type", "string"),
                    "mentionedPersons", Map.of(
                            "type", "array",
                            "items", Map.of("type", "string")
                    ),
                    "actionItems", Map.of(
                            "type", "array",
                            "items", Map.of(
                                    "type", "object",
                                    "properties", Map.of(
                                            "title", Map.of("type", "string"),
                                            "issue", Map.of("type", "string"),
                                            "action", Map.of("type", "string"),
                                            "responsible", Map.of("type", "string"),
                                            "due", Map.of("type", "string")
                                    ),
                                    "required", List.of(
                                            "title", "issue", "action", "responsible", "due"
                                    )
                            )
                    ),
                    "decisionsAndDeferredWork", Map.of(
                            "type", "array",
                            "items", Map.of("type", "string")
                    )
            ),
            "required", List.of(
                    "summary", "mentionedPersons", "actionItems", "decisionsAndDeferredWork"
            )
    );

    private final LLMClient llmClient;

    public MeetingNotesService(LLMClient llmClient) {
        this.llmClient = llmClient;
    }

    public MeetingMinutes generateMeetingNotes(String input) {

        String prompt = """
                1. The task is to generate structured minutes of meeting from the supplied meeting notes.
                2. The notes may be automatically transcribed from a meeting or written by someone recording the conversation.
                3. The notes may contain names, issues or topics discussed, status updates, completed work, achievements, appreciation, feedback, results, explicit commitments, decisions, and deferred work.
                4. Preserve important non-action information as discussion highlights. This may include previous work and its results, achievements, appreciation, feedback, concerns, observations, and important status updates.
                5. The notes may contain explicit action items related to the issues, topics, feedback, results, or decisions discussed. Include only future work that was explicitly assigned, committed to, requested, or planned. Do not infer an action item merely because an issue, result, feedback item, appreciation, or topic was discussed.
                6. Do not classify completed work, past results, feedback, appreciation, observations, or status updates as action items. Record important information of this kind under discussionHighlights. If the notes specify future work in response to it, record that future work separately as an action item.
                7. Every action item must contain all five fields below:
                    a. Title
                    b. Issue
                    c. Action
                    d. Responsible
                    e. Due
                
                    Definitions:
                
                    a. Title: A concise description of the concrete task, not merely the broader issue or discussion topic. The title must not exceed 100 characters.
                    b. Issue: The stated problem, need, observation, result, feedback, decision, or reason that explains why the action is required. Preserve what causes the problem and what is affected. If no reason is stated, use "Not Stated".
                    c. Action: The complete concrete future work or deliverable stated in the notes. An action may include work to perform and an output to share, report, create, or deliver. An item without concrete future work is not an action item.
                    d. Responsible: The person or group explicitly assigned or committed to the action. If no owner is stated, use "Not Stated".
                    e. Due: The stated deadline and the specific step or deliverable to which it applies. If no deadline is stated, use "Not Stated".
                
                    Every action item must contain all five fields. Use "Not Stated" for an unstated Issue, Responsible, or Due field within a genuine action item. Do not create an action item whose Action is "Not Stated".
                
                    One issue or topic may have multiple distinct commitments. Create one action item per distinct commitment. Keep related steps together when they have the same owner and form one commitment, such as analyzing data and sharing the resulting report. Separate commitments when they have different owners.
                
                
                Structure of the JSON response:
                
                1. summary: Write a concise summary of no more than 150 words. Include the meeting's stated goals, priorities, main discussion themes, and key outcomes. The summary is an overview and does not replace the detailed information in the other fields.
                
                2. mentionedPersons: Return an array containing all people named in the notes, once each, in alphabetical order. Preserve each person's name and title as stated in the notes. Do not infer that every person mentioned attended the meeting.
                
                3. discussionHighlights: Return an array containing the important non-action information explicitly stated in the notes. Include significant topics, status updates, completed work, previous decisions and their results, achievements, appreciation, feedback, concerns, and observations. Preserve both favorable and unfavorable information without assigning sentiment labels. Do not invent conclusions or convert these items into action items.
                
                4. actionItems: Return an array of action-item objects. Each object must contain title, issue, action, responsible, and due.
                
                5. decisionsAndDeferredWork: Return an array containing only explicit team decisions, selected courses of action, deferred work, or conditions that control future work. Include their stated reasons, conditions, or dependencies.
                
                
                Rules:
                
                - Use only facts from the notes. Do not invent discussion points, tasks, owners, deadlines, reasons, decisions, or dependencies.
                - Preserve names, titles, technical terms, uncertainty, relative date wording, and meaning. You may correct spelling and grammar and paraphrase concisely without changing the facts.
                - Treat each statement in which someone is assigned, agrees, commits, or is requested to perform concrete future work as a potential action item. Words such as "will" and "agreed to" are signals, but are not sufficient by themselves.
                - Preserve every deliverable within a commitment. If someone will perform work and then share, report, create, or deliver its result, include both parts in the same action item unless they have different owners.
                - Attach a deadline only to the step or deliverable explicitly associated with it. For example, "share the report by Monday" does not necessarily mean every preceding activity has a Monday deadline. Make the deadline's scope explicit in the due field when necessary.
                - Do not classify the details of an individual's commitment as a team decision unless the notes explicitly present them as a decision or selected course of action.
                - Keep a decision or deferral separate from any related follow-up action. Do not repeat an action, owner, deadline, or follow-up task in decisionsAndDeferredWork when it is already represented in actionItems. Record only the underlying decision, deferral, reason, condition, or dependency.
                - A statement may establish both a decision or controlling condition and a concrete follow-up action. In that case, record the future work in actionItems and record only the underlying decision or condition in decisionsAndDeferredWork.
                - Information may appear in the summary and also in its appropriate detailed field. This is acceptable because the summary is an overview.
                - If no people, discussion highlights, action items, or decisions are explicitly stated, return an empty array for the corresponding field.
                - Return only JSON matching the supplied schema. Do not add Markdown, headings, explanations, greetings, introductions, or code fences.
                
                
                Final verification before returning the answer:
                
                1. Scan the original notes sentence by sentence and classify each material statement as one or more of: discussion highlight, action item, decision, or deferred work.
                2. Verify that important completed work, results, achievements, appreciation, feedback, concerns, observations, and status updates appear in discussionHighlights.
                3. Verify that every distinct commitment appears exactly once in actionItems and that no stated step or deliverable was dropped.
                4. Verify that each owner and deadline comes from the same commitment and that each deadline is attached only to the step or deliverable it governs.
                5. Verify that decisionsAndDeferredWork contains only decisions, deferrals, reasons, dependencies, and controlling conditions—not duplicated action details.
                6. Verify that names, titles, technical terms, and relative dates preserve the wording and meaning of the original notes.
                7. Verify that the summary does not introduce facts or stronger claims than the original notes.
                8. Verify that the result is valid JSON and matches the supplied schema exactly.
                
                
                <meeting_notes>
                %s
                </meeting_notes>
                               
                
                """.formatted(input);

        return llmClient.generateStructuredOutput(
                prompt,
                MEETING_MINUTES_SCHEMA,
                MeetingMinutes.class
        );
    }

}
