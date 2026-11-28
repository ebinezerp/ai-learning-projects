package com.apps.practiceprojects.meetingnotes;

public record ActionItem(
        String title,
        String issue,
        String action,
        String responsible,
        String due
) {
}
