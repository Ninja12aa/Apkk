package io.sentry;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class UserFeedback implements T {

    /* renamed from: H, reason: collision with root package name */
    public final SentryId f8773H;

    /* renamed from: L, reason: collision with root package name */
    public final String f8774L;

    /* renamed from: M, reason: collision with root package name */
    public final String f8775M;

    /* renamed from: Q, reason: collision with root package name */
    public final String f8776Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f8777X;

    public UserFeedback(SentryId sentryId, String str, String str2, String str3) {
        this.f8773H = sentryId;
        this.f8774L = str;
        this.f8775M = str2;
        this.f8776Q = str3;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H(SentryBaseEvent.JsonKeys.EVENT_ID);
        this.f8773H.serialize(objectWriter, iLogger);
        String str = this.f8774L;
        if (str != null) {
            objectWriter.H("name").q(str);
        }
        String str2 = this.f8775M;
        if (str2 != null) {
            objectWriter.H(User.JsonKeys.EMAIL).q(str2);
        }
        String str3 = this.f8776Q;
        if (str3 != null) {
            objectWriter.H("comments").q(str3);
        }
        HashMap hashMap = this.f8777X;
        if (hashMap != null) {
            for (String str4 : hashMap.keySet()) {
                objectWriter.H(str4).v(iLogger, this.f8777X.get(str4));
            }
        }
        objectWriter.f();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserFeedback{eventId=");
        sb.append(this.f8773H);
        sb.append(", name='");
        sb.append(this.f8774L);
        sb.append("', email='");
        sb.append(this.f8775M);
        sb.append("', comments='");
        return AbstractC0025m0.o(sb, this.f8776Q, "'}");
    }
}
