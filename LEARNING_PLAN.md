# AI Learning Plan

Last updated: 2026-12-01

## Learning Method

This repository uses a tutor-first learning process. The learner performs the first meaningful attempt, the assistant reviews the reasoning, and the learner makes the final decision. AI may automate boilerplate after the learner has demonstrated the underlying concept.

The objective is not only to finish applications. It is to develop the ability to define correctness, identify failure modes, evaluate probabilistic behavior, and debug AI systems independently.

## Current Progress

| Project | Stage | Status | Current result |
|---|---|---|---|
| Project 1 — Text Summarizer API | LLM basics | Paused | Core summarizer is complete; formal temperature-quality comparison remains optional. |
| Project 2 — Meeting Notes to Action Items | Structured output | Done | Structured JSON and prompt experiments exposed semantic-completeness limitations. |
| Project 3 — Meeting Statement Classification and Evaluation | Classification and evaluation | Active | Gold dataset draft contains 16 examples across engineering, restaurant, and marketing notes. |

## Current Focus — Project 3, Milestone 1

Learn how a gold dataset is created by experiencing taxonomy overlap, annotation boundaries, ambiguous evidence, multi-label cases, extraction completeness, and incorrect expected answers.

### Available material

- Canonical dataset: `practice-projects/src/test/resources/classification/gold-statements-v1.json`
- Original notes: engineering, restaurant, and marketing meeting notes
- Medium practice note: `product-launch-readiness-meeting.txt`
- Medium-complex practice note: `warehouse-operations-planning-meeting.txt`
- Complex practice note: `data-migration-steering-meeting.txt`

The three new practice notes are stored under `practice-projects/src/test/resources/classification/source-notes/` and intentionally have no gold answers.

### Next learning cycle

1. Write a minimal annotation-guidelines draft containing the five labels and the current boundary rules.
2. Manually annotate 5–10 examples from the product-launch note without AI-generated answers.
3. Use tutor review: identify questionable boundaries first, let the learner adjudicate, and reveal recommendations afterward.
4. Update the guidelines only from ambiguity encountered in real examples.
5. Repeat with the warehouse and data-migration notes until the dataset contains 30–50 reviewed examples.
6. Ensure every label, including `other`, has coverage and retain representative multi-label, missing-owner, scoped-deadline, conditional, and ambiguous cases.
7. Freeze the reviewed artifacts as dataset v1 and annotation-guidelines v1.

## Remaining Project 3 Milestones

1. Build the structured Spring Boot baseline classifier inside the shared `practice-projects` application.
2. Build an evaluation harness for schema validity, exact-label match, per-label precision/recall/F1, extraction errors, and test-category results.
3. Review failures and separate taxonomy ambiguity, missing context, prompt failures, model limitations, validation gaps, and incorrect gold answers.
4. Compare single-stage meeting-minutes generation with statement classification followed by minutes generation.
5. Write a decision explaining whether the extra classification stage provides enough measurable value.

## Transfer Exercises

Completing Project 3 demonstrates the method in one domain. Before treating the skill as generalized, perform two small transfer exercises rather than building two full applications.

### Transfer 1 — Customer-support triage

Create 10–15 examples for a new classification and extraction taxonomy, including severity, intent, product area, escalation, impact, and deadline. The learner should define the taxonomy and boundary rules independently.

### Transfer 2 — Tool-using scheduling agent

Create 10–15 scenarios describing when an agent should act, ask for clarification, wait for confirmation, or refuse. Evaluate expected tool calls, required clarification, forbidden actions, permissions, and recovery behavior.

## Evidence of Learning

The method is learned when the learner can independently:

- define an outcome and its evidence;
- design a usable taxonomy or behavioral rubric;
- find overlap and ambiguous boundaries;
- create representative gold examples;
- detect when the gold answer is wrong;
- distinguish model failure from requirement ambiguity;
- define when an agent should act, ask, wait, or refuse;
- transfer the evaluation process to a different use case.

