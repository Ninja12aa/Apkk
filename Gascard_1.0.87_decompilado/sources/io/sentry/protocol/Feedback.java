package io.sentry.protocol;

import com.google.android.libraries.barhopper.RecognitionOptions;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.SentryReplayEvent;
import io.sentry.T;
import java.util.AbstractMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Feedback implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10008H;

    /* renamed from: L, reason: collision with root package name */
    public String f10009L;

    /* renamed from: M, reason: collision with root package name */
    public String f10010M;

    /* renamed from: Q, reason: collision with root package name */
    public SentryId f10011Q;

    /* renamed from: X, reason: collision with root package name */
    public SentryId f10012X;

    /* renamed from: Y, reason: collision with root package name */
    public String f10013Y;

    /* renamed from: Z, reason: collision with root package name */
    public AbstractMap f10014Z;

    public Feedback(String str) {
        if (str.length() > 4096) {
            this.f10008H = str.substring(0, RecognitionOptions.AZTEC);
        } else {
            this.f10008H = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof Feedback) {
                Feedback feedback = (Feedback) obj;
                if (io.sentry.util.a.h(this.f10008H, feedback.f10008H) && io.sentry.util.a.h(this.f10009L, feedback.f10009L) && io.sentry.util.a.h(this.f10010M, feedback.f10010M) && io.sentry.util.a.h(this.f10011Q, feedback.f10011Q) && io.sentry.util.a.h(this.f10012X, feedback.f10012X) && io.sentry.util.a.h(this.f10013Y, feedback.f10013Y) && io.sentry.util.a.h(this.f10014Z, feedback.f10014Z)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10008H, this.f10009L, this.f10010M, this.f10011Q, this.f10012X, this.f10013Y, this.f10014Z});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("message").q(this.f10008H);
        if (this.f10009L != null) {
            objectWriter.H("contact_email").q(this.f10009L);
        }
        if (this.f10010M != null) {
            objectWriter.H("name").q(this.f10010M);
        }
        if (this.f10011Q != null) {
            objectWriter.H("associated_event_id");
            this.f10011Q.serialize(objectWriter, iLogger);
        }
        if (this.f10012X != null) {
            objectWriter.H(SentryReplayEvent.JsonKeys.REPLAY_ID);
            this.f10012X.serialize(objectWriter, iLogger);
        }
        if (this.f10013Y != null) {
            objectWriter.H("url").q(this.f10013Y);
        }
        AbstractMap abstractMap = this.f10014Z;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10014Z.get(str));
            }
        }
        objectWriter.f();
    }

    public final String toString() {
        return "Feedback{message='" + this.f10008H + "', contactEmail='" + this.f10009L + "', name='" + this.f10010M + "', associatedEventId=" + this.f10011Q + ", replayId=" + this.f10012X + ", url='" + this.f10013Y + "', unknown=" + this.f10014Z + '}';
    }
}
