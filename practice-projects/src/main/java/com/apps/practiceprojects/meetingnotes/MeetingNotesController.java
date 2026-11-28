package com.apps.practiceprojects.meetingnotes;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MeetingNotesController {

    private final MeetingNotesService service;

    public MeetingNotesController(MeetingNotesService service) {
        this.service = service;
    }


    @PostMapping("/meeting-notes")
    public MeetingMinutes generateMeetingNotes(@RequestBody MeetingNotesRequest request) {
        return service.generateMeetingNotes(request.notes());
    }

}
