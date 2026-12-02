package io.sentry.protocol;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.protocol.SentryId;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements I {
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Feedback a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        String str = null;
        String str2 = null;
        String str3 = null;
        SentryId sentryId = null;
        SentryId sentryId2 = null;
        String str4 = null;
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -964729863:
                    if (M6.equals("associated_event_id")) {
                        c6 = 0;
                    }
                    switch (c6) {
                        case 0:
                            sentryId = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                            break;
                        case 1:
                            sentryId2 = new SentryId.Deserializer().deserialize(objectReader, iLogger);
                            break;
                        case 2:
                            str4 = objectReader.z();
                            break;
                        case 3:
                            str3 = objectReader.z();
                            break;
                        case 4:
                            str2 = objectReader.z();
                            break;
                        case 5:
                            str = objectReader.z();
                            break;
                        default:
                            if (hashMap == null) {
                                hashMap = new HashMap();
                            }
                            objectReader.s(iLogger, hashMap, M6);
                            break;
                    }
                case -454767501:
                    if (M6.equals(SentryReplayEvent.JsonKeys.REPLAY_ID)) {
                        c6 = 1;
                    }
                    switch (c6) {
                    }
                    break;
                case 116079:
                    if (M6.equals("url")) {
                        c6 = 2;
                    }
                    switch (c6) {
                    }
                    break;
                case 3373707:
                    if (M6.equals("name")) {
                        c6 = 3;
                    }
                    switch (c6) {
                    }
                    break;
                case 947010237:
                    if (M6.equals("contact_email")) {
                        c6 = 4;
                    }
                    switch (c6) {
                    }
                    break;
                case 954925063:
                    if (M6.equals("message")) {
                        c6 = 5;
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
        if (str != null) {
            Feedback feedback = new Feedback(str);
            feedback.f10009L = str2;
            feedback.f10010M = str3;
            feedback.f10011Q = sentryId;
            feedback.f10012X = sentryId2;
            feedback.f10013Y = str4;
            feedback.f10014Z = hashMap;
            return feedback;
        }
        IllegalStateException illegalStateException = new IllegalStateException("Missing required field \"message\"");
        iLogger.E(SentryLevel.ERROR, "Missing required field \"message\"", illegalStateException);
        throw illegalStateException;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
