package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D1 implements I {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004e A[SYNTHETIC] */
    @Override // io.sentry.I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryId sentryId = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -602415628:
                    if (M6.equals("comments")) {
                        c6 = 0;
                    }
                    switch (c6) {
                        case 0:
                            str3 = objectReader.z();
                            break;
                        case 1:
                            str = objectReader.z();
                            break;
                        case 2:
                            str2 = objectReader.z();
                            break;
                        case 3:
                            sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M6);
                            break;
                    }
                case 3373707:
                    if (M6.equals("name")) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    break;
                case 96619420:
                    if (M6.equals(User.JsonKeys.EMAIL)) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    break;
                case 278118624:
                    if (M6.equals(SentryBaseEvent.JsonKeys.EVENT_ID)) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                default:
                    switch (c6) {
                    }
                    break;
            }
        }
        objectReader.f();
        if (sentryId != null) {
            UserFeedback userFeedback = new UserFeedback(sentryId, str, str2, str3);
            userFeedback.f8777X = hashMap;
            return userFeedback;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"event_id\"");
        iLogger.E(SentryLevel.ERROR, "Missing required field \"event_id\"", illegalStateException);
        throw illegalStateException;
    }
}
