package io.sentry.protocol;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.h1;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v implements I {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0039. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [io.sentry.I, java.lang.Object] */
    @Override // io.sentry.I
    public final Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        SentryTransaction sentryTransaction = new SentryTransaction(new ArrayList(), new HashMap(), new h1(1, x.CUSTOM.apiName()));
        SentryBaseEvent.Deserializer deserializer = new SentryBaseEvent.Deserializer();
        ConcurrentHashMap concurrentHashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            char c6 = 65535;
            switch (M6.hashCode()) {
                case -1526966919:
                    if (M6.equals("start_timestamp")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -362243017:
                    if (M6.equals("measurements")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 3575610:
                    if (M6.equals("type")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case 55126294:
                    if (M6.equals("timestamp")) {
                        c6 = 3;
                        break;
                    }
                    break;
                case 109638249:
                    if (M6.equals("spans")) {
                        c6 = 4;
                        break;
                    }
                    break;
                case 508716399:
                    if (M6.equals("transaction_info")) {
                        c6 = 5;
                        break;
                    }
                    break;
                case 2141246174:
                    if (M6.equals(SentryEvent.JsonKeys.TRANSACTION)) {
                        c6 = 6;
                        break;
                    }
                    break;
            }
            switch (c6) {
                case 0:
                    try {
                        Double K6 = objectReader.K();
                        if (K6 == null) {
                            break;
                        } else {
                            sentryTransaction.f10043L = K6;
                            break;
                        }
                    } catch (NumberFormatException unused) {
                        if (objectReader.O(iLogger) == null) {
                            break;
                        } else {
                            sentryTransaction.f10043L = Double.valueOf(r4.getTime() / 1000.0d);
                            break;
                        }
                    }
                case 1:
                    HashMap D4 = objectReader.D(iLogger, new io.sentry.clientreport.a(14));
                    if (D4 == null) {
                        break;
                    } else {
                        sentryTransaction.f10046X.putAll(D4);
                        break;
                    }
                case 2:
                    objectReader.j();
                    break;
                case 3:
                    try {
                        Double K7 = objectReader.K();
                        if (K7 == null) {
                            break;
                        } else {
                            sentryTransaction.f10044M = K7;
                            break;
                        }
                    } catch (NumberFormatException unused2) {
                        if (objectReader.O(iLogger) == null) {
                            break;
                        } else {
                            sentryTransaction.f10044M = Double.valueOf(r4.getTime() / 1000.0d);
                            break;
                        }
                    }
                case 4:
                    ArrayList I4 = objectReader.I(iLogger, new Object());
                    if (I4 == null) {
                        break;
                    } else {
                        sentryTransaction.f10045Q.addAll(I4);
                        break;
                    }
                case 5:
                    objectReader.d();
                    String str = null;
                    ConcurrentHashMap concurrentHashMap2 = null;
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M7 = objectReader.M();
                        M7.getClass();
                        if (!M7.equals("source")) {
                            if (concurrentHashMap2 == null) {
                                concurrentHashMap2 = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap2, M7);
                        } else {
                            str = objectReader.z();
                        }
                    }
                    h1 h1Var = new h1(1, str);
                    h1Var.f9916M = concurrentHashMap2;
                    objectReader.f();
                    sentryTransaction.f10047Y = h1Var;
                    break;
                case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                    sentryTransaction.f10042H = objectReader.z();
                    break;
                default:
                    if (!deserializer.deserializeValue(sentryTransaction, M6, objectReader, iLogger)) {
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader.s(iLogger, concurrentHashMap, M6);
                        break;
                    } else {
                        break;
                    }
            }
        }
        sentryTransaction.f10048Z = concurrentHashMap;
        objectReader.f();
        return sentryTransaction;
    }
}
