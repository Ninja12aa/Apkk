package io.sentry.rrweb;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m implements I {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c0, code lost:
    
        switch(r9) {
            case 0: goto L88;
            case 1: goto L87;
            case 2: goto L86;
            case 3: goto L85;
            case 4: goto L84;
            default: goto L90;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ce, code lost:
    
        r7 = io.sentry.util.a.p((java.util.Map) r10.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d8, code lost:
    
        if (r7 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00da, code lost:
    
        r0.f10288Y = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00dd, code lost:
    
        r0.f10284L = r10.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e4, code lost:
    
        r0.f10286Q = r10.nextDouble();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00eb, code lost:
    
        r0.f10287X = r10.nextDouble();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f2, code lost:
    
        r0.f10285M = r10.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c3, code lost:
    
        if (r6 != null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c5, code lost:
    
        r6 = new j$.util.concurrent.ConcurrentHashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ca, code lost:
    
        r10.s(r11, r6, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        n nVar = new n();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("data")) {
                if (!deserializer.deserializeValue(nVar, M6, objectReader, iLogger)) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.s(iLogger, hashMap, M6);
                }
            } else {
                objectReader.d();
                ConcurrentHashMap concurrentHashMap = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M7 = objectReader.M();
                    M7.getClass();
                    if (!M7.equals(RRWebOptionsEvent.JsonKeys.PAYLOAD)) {
                        if (!M7.equals(RRWebEvent.JsonKeys.TAG)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M7);
                        } else {
                            String z3 = objectReader.z();
                            if (z3 == null) {
                                z3 = "";
                            }
                            nVar.f10283H = z3;
                        }
                    } else {
                        objectReader.d();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String M8 = objectReader.M();
                            M8.getClass();
                            char c6 = 65535;
                            switch (M8.hashCode()) {
                                case -1724546052:
                                    if (M8.equals("description")) {
                                        c6 = 0;
                                        break;
                                    }
                                    break;
                                case -356088197:
                                    if (M8.equals("endTimestamp")) {
                                        c6 = 1;
                                        break;
                                    }
                                    break;
                                case -299216172:
                                    if (M8.equals("startTimestamp")) {
                                        c6 = 2;
                                        break;
                                    }
                                    break;
                                case 3553:
                                    if (M8.equals("op")) {
                                        c6 = 3;
                                        break;
                                    }
                                    break;
                                case 3076010:
                                    if (M8.equals("data")) {
                                        c6 = 4;
                                        break;
                                    }
                                    break;
                            }
                            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            }
                        }
                        nVar.f10290a0 = concurrentHashMap2;
                        objectReader.f();
                    }
                }
                nVar.f10291b0 = concurrentHashMap;
                objectReader.f();
            }
        }
        nVar.f10289Z = hashMap;
        objectReader.f();
        return nVar;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
