package com.cbs.dto;

import java.util.List;

public class OfferingWithSessionsResponse {

    private Long offeringId;

    private String title;

    private Long teacherId;

    private List<SessionResponse> sessions;

    public OfferingWithSessionsResponse() {
    }

    public OfferingWithSessionsResponse(
            Long offeringId,
            String title,
            Long teacherId,
            List<SessionResponse> sessions
    ) {
        this.offeringId = offeringId;
        this.title = title;
        this.teacherId = teacherId;
        this.sessions = sessions;
    }

    public Long getOfferingId() {
        return offeringId;
    }

    public void setOfferingId(Long offeringId) {
        this.offeringId = offeringId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public List<SessionResponse> getSessions() {
        return sessions;
    }

    public void setSessions(
            List<SessionResponse> sessions
    ) {
        this.sessions = sessions;
    }

   
}