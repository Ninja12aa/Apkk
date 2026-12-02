package io.sentry.android.replay.capture;

import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.ReplayRecording;
import io.sentry.SentryReplayEvent;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends l {

    /* renamed from: a, reason: collision with root package name */
    public final SentryReplayEvent f9565a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayRecording f9566b;

    public j(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording) {
        this.f9565a = sentryReplayEvent;
        this.f9566b = replayRecording;
    }

    public static void a(j jVar, IScopes iScopes) {
        Hint hint = new Hint();
        if (iScopes != null) {
            SentryReplayEvent sentryReplayEvent = jVar.f9565a;
            hint.setReplayRecording(jVar.f9566b);
            iScopes.captureReplay(sentryReplayEvent, hint);
            return;
        }
        jVar.getClass();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (G5.i.a(this.f9565a, jVar.f9565a) && G5.i.a(this.f9566b, jVar.f9566b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9566b.hashCode() + (this.f9565a.hashCode() * 31);
    }

    public final String toString() {
        return "Created(replay=" + this.f9565a + ", recording=" + this.f9566b + ')';
    }
}
