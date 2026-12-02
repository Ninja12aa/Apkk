package io.sentry;

import B.AbstractC0025m0;
import io.sentry.SentryBaseEvent;
import io.sentry.Session;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Date;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t1 implements I {
    public static IllegalStateException a(String str, ILogger iLogger) {
        String D4 = AbstractC0025m0.D("Missing required field \"", str, "\"");
        IllegalStateException illegalStateException = new IllegalStateException(D4);
        iLogger.E(SentryLevel.ERROR, D4, illegalStateException);
        return illegalStateException;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x00d4. Please report as an issue. */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        char c6;
        boolean z3;
        objectReader.d();
        Integer num = null;
        ConcurrentHashMap concurrentHashMap = null;
        Session.State state = null;
        Date date = null;
        Date date2 = null;
        String str = null;
        String str2 = null;
        Boolean bool = null;
        Long l4 = null;
        Double d6 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        boolean z4 = false;
        while (true) {
            Integer num2 = num;
            ConcurrentHashMap concurrentHashMap2 = concurrentHashMap;
            Session.State state2 = state;
            Date date3 = date;
            Date date4 = date2;
            if (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                String M6 = objectReader.M();
                M6.getClass();
                switch (M6.hashCode()) {
                    case -1992012396:
                        if (M6.equals("duration")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case -1897185151:
                        if (M6.equals("started")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case -1294635157:
                        if (M6.equals("errors")) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case -892481550:
                        if (M6.equals("status")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case 99455:
                        if (M6.equals("did")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case 113759:
                        if (M6.equals("seq")) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case 113870:
                        if (M6.equals("sid")) {
                            c6 = 6;
                            break;
                        }
                        break;
                    case 3237136:
                        if (M6.equals("init")) {
                            c6 = 7;
                            break;
                        }
                        break;
                    case 55126294:
                        if (M6.equals("timestamp")) {
                            c6 = '\b';
                            break;
                        }
                        break;
                    case 93152418:
                        if (M6.equals("attrs")) {
                            c6 = '\t';
                            break;
                        }
                        break;
                    case 213717026:
                        if (M6.equals("abnormal_mechanism")) {
                            c6 = '\n';
                            break;
                        }
                        break;
                    case 1680630649:
                        if (M6.equals("non_terminating_unhandled_error")) {
                            c6 = 11;
                            break;
                        }
                        break;
                }
                c6 = 65535;
                switch (c6) {
                    case 0:
                        d6 = objectReader.K();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case 1:
                        date = objectReader.O(iLogger);
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date2 = date4;
                        break;
                    case 2:
                        num = objectReader.n();
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case 3:
                        String a6 = io.sentry.util.p.a(objectReader.z());
                        if (a6 != null) {
                            state = Session.State.valueOf(a6);
                            num = num2;
                            concurrentHashMap = concurrentHashMap2;
                            date = date3;
                            date2 = date4;
                            break;
                        }
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                    case 4:
                        str = objectReader.z();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case 5:
                        l4 = objectReader.u();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        String z6 = objectReader.z();
                        if (z6 != null && (z6.length() == 36 || z6.length() == 32)) {
                            str2 = z6;
                        } else {
                            iLogger.r(SentryLevel.ERROR, "%s sid is not valid.", z6);
                        }
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        bool = objectReader.h();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case '\b':
                        date2 = objectReader.O(iLogger);
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        break;
                    case '\t':
                        objectReader.d();
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String M7 = objectReader.M();
                            M7.getClass();
                            switch (M7.hashCode()) {
                                case -85904877:
                                    if (M7.equals(SentryBaseEvent.JsonKeys.ENVIRONMENT)) {
                                        z3 = false;
                                        break;
                                    }
                                    break;
                                case 1090594823:
                                    if (M7.equals("release")) {
                                        z3 = true;
                                        break;
                                    }
                                    break;
                                case 1480014044:
                                    if (M7.equals(User.JsonKeys.IP_ADDRESS)) {
                                        z3 = 2;
                                        break;
                                    }
                                    break;
                                case 1917799825:
                                    if (M7.equals("user_agent")) {
                                        z3 = 3;
                                        break;
                                    }
                                    break;
                            }
                            z3 = -1;
                            switch (z3) {
                                case false:
                                    str5 = objectReader.z();
                                    break;
                                case true:
                                    str6 = objectReader.z();
                                    break;
                                case true:
                                    str3 = objectReader.z();
                                    break;
                                case true:
                                    str4 = objectReader.z();
                                    break;
                                default:
                                    objectReader.m();
                                    break;
                            }
                        }
                        objectReader.f();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case '\n':
                        str7 = objectReader.z();
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    case 11:
                        Boolean h6 = objectReader.h();
                        if (h6 != null && h6.booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        num = num2;
                        concurrentHashMap = concurrentHashMap2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                    default:
                        if (concurrentHashMap2 == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        } else {
                            concurrentHashMap = concurrentHashMap2;
                        }
                        objectReader.s(iLogger, concurrentHashMap, M6);
                        num = num2;
                        state = state2;
                        date = date3;
                        date2 = date4;
                        break;
                }
            } else {
                if (state2 != null) {
                    if (date3 != null) {
                        if (num2 != null) {
                            if (str6 != null) {
                                Session session = new Session(state2, date3, date4, num2.intValue(), str, str2, bool, l4, d6, str3, str4, str5, str6, str7);
                                session.h0 = z4;
                                session.f8724j0 = concurrentHashMap2;
                                objectReader.f();
                                return session;
                            }
                            throw a("release", iLogger);
                        }
                        throw a("errors", iLogger);
                    }
                    throw a("started", iLogger);
                }
                throw a("status", iLogger);
            }
        }
    }
}
