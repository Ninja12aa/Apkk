package com.dynatrace.agent.api;

import com.dynatrace.agent.events.EventContent;

/* loaded from: classes.dex */
public class InternalAccess {
    private InternalAccess() {
    }

    public static EventContent getContent(EventData eventData) {
        return eventData.build();
    }

    public static EventContent getContent(ExceptionEventData exceptionEventData) {
        return exceptionEventData.build();
    }

    public static EventContent getContent(SessionPropertyEventData sessionPropertyEventData) {
        return sessionPropertyEventData.build();
    }

    public static EventContent getContent(HttpRequestEventData httpRequestEventData) {
        return httpRequestEventData.build();
    }
}
