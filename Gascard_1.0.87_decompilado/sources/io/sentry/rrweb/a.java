package io.sentry.rrweb;

import io.sentry.Breadcrumb;
import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebOptionsEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements I {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00cc, code lost:
    
        switch(r10) {
            case 0: goto L98;
            case 1: goto L97;
            case 2: goto L96;
            case 3: goto L95;
            case 4: goto L75;
            case 5: goto L94;
            default: goto L100;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e1, code lost:
    
        r0.f10256Y = new io.sentry.SentryLevel.Deserializer().deserialize(r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ed, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ee, code lost:
    
        r12.C(io.sentry.SentryLevel.DEBUG, r7, "Error when deserializing SentryLevel", new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00da, code lost:
    
        r0.f10255X = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f9, code lost:
    
        r0.f10252L = r11.nextDouble();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0101, code lost:
    
        r0.f10254Q = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0109, code lost:
    
        r0.f10253M = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0111, code lost:
    
        r7 = io.sentry.util.a.p((java.util.Map) r11.y());
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011b, code lost:
    
        if (r7 == null) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x011d, code lost:
    
        r0.f10257Z = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00cf, code lost:
    
        if (r6 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d1, code lost:
    
        r6 = new j$.util.concurrent.ConcurrentHashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00d6, code lost:
    
        r11.s(r12, r6, r7);
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        b bVar = new b();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("data")) {
                if (!deserializer.deserializeValue(bVar, M6, objectReader, iLogger)) {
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
                            bVar.f10251H = z3;
                        }
                    } else {
                        objectReader.d();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String M8 = objectReader.M();
                            M8.getClass();
                            char c6 = 65535;
                            switch (M8.hashCode()) {
                                case 3076010:
                                    if (M8.equals("data")) {
                                        c6 = 0;
                                        break;
                                    }
                                    break;
                                case 3575610:
                                    if (M8.equals("type")) {
                                        c6 = 1;
                                        break;
                                    }
                                    break;
                                case 50511102:
                                    if (M8.equals(Breadcrumb.JsonKeys.CATEGORY)) {
                                        c6 = 2;
                                        break;
                                    }
                                    break;
                                case 55126294:
                                    if (M8.equals("timestamp")) {
                                        c6 = 3;
                                        break;
                                    }
                                    break;
                                case 102865796:
                                    if (M8.equals("level")) {
                                        c6 = 4;
                                        break;
                                    }
                                    break;
                                case 954925063:
                                    if (M8.equals("message")) {
                                        c6 = 5;
                                        break;
                                    }
                                    break;
                            }
                            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            }
                        }
                        bVar.f10259b0 = concurrentHashMap2;
                        objectReader.f();
                    }
                }
                bVar.f10260c0 = concurrentHashMap;
                objectReader.f();
            }
        }
        bVar.f10258a0 = hashMap;
        objectReader.f();
        return bVar;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
