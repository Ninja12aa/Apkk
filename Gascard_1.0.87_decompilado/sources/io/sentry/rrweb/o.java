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
public final class o implements I {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0191, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0195, code lost:
    
        if (r6 != null) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0198, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019c, code lost:
    
        r0.f10300b0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01a0, code lost:
    
        r6 = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01a4, code lost:
    
        if (r6 != null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01a6, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01a7, code lost:
    
        r0.f10297Y = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ab, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01af, code lost:
    
        if (r6 != null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01b2, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01b6, code lost:
    
        r0.f10298Z = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ba, code lost:
    
        r0.f10293L = r11.nextInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01c2, code lost:
    
        r0.f10295Q = r11.nextLong();
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0122, code lost:
    
        if (r5 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0124, code lost:
    
        r5 = new j$.util.concurrent.ConcurrentHashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0129, code lost:
    
        r11.s(r12, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011f, code lost:
    
        switch(r10) {
            case 0: goto L166;
            case 1: goto L165;
            case 2: goto L164;
            case 3: goto L163;
            case 4: goto L162;
            case 5: goto L161;
            case 6: goto L160;
            case 7: goto L159;
            case 8: goto L158;
            case 9: goto L157;
            case 10: goto L156;
            case 11: goto L155;
            default: goto L168;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012e, code lost:
    
        r6 = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0132, code lost:
    
        if (r6 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0134, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0135, code lost:
    
        r0.f10301c0 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0139, code lost:
    
        r6 = r11.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013d, code lost:
    
        if (r6 != null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013f, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0140, code lost:
    
        r0.f10296X = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0144, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0148, code lost:
    
        if (r6 != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014b, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x014f, code lost:
    
        r0.f10302d0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0153, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0157, code lost:
    
        if (r6 != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x015a, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x015e, code lost:
    
        r0.f10299a0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0162, code lost:
    
        r6 = r11.u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0166, code lost:
    
        if (r6 != null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0168, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016f, code lost:
    
        r0.f10294M = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x016b, code lost:
    
        r8 = r6.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0173, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0177, code lost:
    
        if (r6 != null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017a, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x017e, code lost:
    
        r0.f10303e0 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0182, code lost:
    
        r6 = r11.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0186, code lost:
    
        if (r6 != null) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0189, code lost:
    
        r9 = r6.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x018d, code lost:
    
        r0.f10304f0 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static p a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        p pVar = new p();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("data")) {
                if (!deserializer.deserializeValue(pVar, M6, objectReader, iLogger)) {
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
                    String str = "";
                    if (!M7.equals(RRWebOptionsEvent.JsonKeys.PAYLOAD)) {
                        if (!M7.equals(RRWebEvent.JsonKeys.TAG)) {
                            if (concurrentHashMap == null) {
                                concurrentHashMap = new ConcurrentHashMap();
                            }
                            objectReader.s(iLogger, concurrentHashMap, M7);
                        } else {
                            String z3 = objectReader.z();
                            if (z3 != null) {
                                str = z3;
                            }
                            pVar.f10292H = str;
                        }
                    } else {
                        objectReader.d();
                        ConcurrentHashMap concurrentHashMap2 = null;
                        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            String M8 = objectReader.M();
                            M8.getClass();
                            int i6 = 0;
                            char c6 = 65535;
                            switch (M8.hashCode()) {
                                case -1992012396:
                                    if (M8.equals("duration")) {
                                        c6 = 0;
                                        break;
                                    }
                                    break;
                                case -1627805778:
                                    if (M8.equals("segmentId")) {
                                        c6 = 1;
                                        break;
                                    }
                                    break;
                                case -1221029593:
                                    if (M8.equals("height")) {
                                        c6 = 2;
                                        break;
                                    }
                                    break;
                                case -410956671:
                                    if (M8.equals("container")) {
                                        c6 = 3;
                                        break;
                                    }
                                    break;
                                case -296512606:
                                    if (M8.equals("frameCount")) {
                                        c6 = 4;
                                        break;
                                    }
                                    break;
                                case 115029:
                                    if (M8.equals("top")) {
                                        c6 = 5;
                                        break;
                                    }
                                    break;
                                case 3317767:
                                    if (M8.equals("left")) {
                                        c6 = 6;
                                        break;
                                    }
                                    break;
                                case 3530753:
                                    if (M8.equals("size")) {
                                        c6 = 7;
                                        break;
                                    }
                                    break;
                                case 113126854:
                                    if (M8.equals("width")) {
                                        c6 = '\b';
                                        break;
                                    }
                                    break;
                                case 545057773:
                                    if (M8.equals("frameRate")) {
                                        c6 = '\t';
                                        break;
                                    }
                                    break;
                                case 1711222099:
                                    if (M8.equals("encoding")) {
                                        c6 = '\n';
                                        break;
                                    }
                                    break;
                                case 2135109831:
                                    if (M8.equals("frameRateType")) {
                                        c6 = 11;
                                        break;
                                    }
                                    break;
                            }
                            while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                            }
                        }
                        pVar.h0 = concurrentHashMap2;
                        objectReader.f();
                    }
                }
                pVar.f10306i0 = concurrentHashMap;
                objectReader.f();
            }
        }
        pVar.f10305g0 = hashMap;
        objectReader.f();
        return pVar;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
