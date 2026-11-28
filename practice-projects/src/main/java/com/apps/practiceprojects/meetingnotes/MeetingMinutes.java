package com.apps.practiceprojects.meetingnotes;

import java.util.List;

public record MeetingMinutes(
        String summary,
        List<String> mentionedPersons,
        List<ActionItem> actionItems,
        List<String> decisionsAndDeferredWork
) {
}
