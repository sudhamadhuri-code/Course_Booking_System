package com.cbs.dto;

import java.util.List;

public class AddSessionRequest {

    private List<SessionData> sessions;

    public List<SessionData> getSessions() {
        return sessions;
    }

    public void setSessions(List<SessionData> sessions) {
        this.sessions = sessions;
    }
}