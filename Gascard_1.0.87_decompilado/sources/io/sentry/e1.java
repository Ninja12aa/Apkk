package io.sentry;

import io.sentry.SentryEvent;
import io.sentry.protocol.Feedback;
import io.sentry.protocol.SentryTransaction;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public enum e1 implements T {
    Session("session"),
    Event("event"),
    UserFeedback("user_report"),
    Attachment("attachment"),
    Transaction(SentryEvent.JsonKeys.TRANSACTION),
    Profile("profile"),
    ProfileChunk("profile_chunk"),
    ClientReport("client_report"),
    ReplayEvent(SentryReplayEvent.REPLAY_EVENT_TYPE),
    ReplayRecording("replay_recording"),
    ReplayVideo("replay_video"),
    CheckIn("check_in"),
    Feedback("feedback"),
    Log("log"),
    TraceMetric("trace_metric"),
    Span("span"),
    Unknown("__unknown__");

    private final String itemType;

    e1(String str) {
        this.itemType = str;
    }

    public static e1 resolve(Object obj) {
        if (obj instanceof SentryEvent) {
            if (((Feedback) ((SentryEvent) obj).getContexts().y(Feedback.class, "feedback")) == null) {
                return Event;
            }
            return Feedback;
        }
        if (obj instanceof SentryTransaction) {
            return Transaction;
        }
        if (obj instanceof Session) {
            return Session;
        }
        if (obj instanceof io.sentry.clientreport.b) {
            return ClientReport;
        }
        return Attachment;
    }

    public static e1 valueOfLabel(String str) {
        for (e1 e1Var : values()) {
            if (e1Var.itemType.equals(str)) {
                return e1Var;
            }
        }
        return Unknown;
    }

    public String getItemType() {
        return this.itemType;
    }

    @Override // io.sentry.T
    public void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.q(this.itemType);
    }
}
