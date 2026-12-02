package io.sentry.rrweb;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements I {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0096, code lost:
    
        switch(r9) {
            case 0: goto L72;
            case 1: goto L71;
            case 2: goto L70;
            case 3: goto L69;
            case 4: goto L68;
            case 5: goto L67;
            default: goto L75;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c0, code lost:
    
        r0.f10267Z = r10.nextInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c8, code lost:
    
        r0.f10266Y = r10.nextInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d0, code lost:
    
        r0.f10262L = (io.sentry.rrweb.f) r10.v(r11, new io.sentry.protocol.profiling.b(4));
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00df, code lost:
    
        r0.f10263M = r10.nextInt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e7, code lost:
    
        r0.f10265X = r10.nextFloat();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ef, code lost:
    
        r0.f10264Q = r10.nextFloat();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x009f, code lost:
    
        if (r5.equals("source") == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b4, code lost:
    
        if (r4 != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b6, code lost:
    
        r4 = new java.util.HashMap();
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00bb, code lost:
    
        r10.s(r11, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00a1, code lost:
    
        r5 = (io.sentry.rrweb.c) r10.v(r11, new io.sentry.protocol.profiling.b(3));
        io.sentry.util.a.s("", r5);
        r0.f10261H = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static g a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        g gVar = new g();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("data")) {
                if (!deserializer.deserializeValue(gVar, M6, objectReader, iLogger)) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    objectReader.s(iLogger, hashMap, M6);
                }
            } else {
                objectReader.d();
                HashMap hashMap2 = null;
                while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M7 = objectReader.M();
                    M7.getClass();
                    char c6 = 65535;
                    switch (M7.hashCode()) {
                        case 120:
                            if (M7.equals("x")) {
                                c6 = 0;
                                break;
                            }
                            break;
                        case 121:
                            if (M7.equals("y")) {
                                c6 = 1;
                                break;
                            }
                            break;
                        case 3355:
                            if (M7.equals(User.JsonKeys.ID)) {
                                c6 = 2;
                                break;
                            }
                            break;
                        case 3575610:
                            if (M7.equals("type")) {
                                c6 = 3;
                                break;
                            }
                            break;
                        case 768858903:
                            if (M7.equals("pointerType")) {
                                c6 = 4;
                                break;
                            }
                            break;
                        case 1565043768:
                            if (M7.equals("pointerId")) {
                                c6 = 5;
                                break;
                            }
                            break;
                    }
                    while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    }
                }
                gVar.f10269b0 = hashMap2;
                objectReader.f();
            }
        }
        gVar.f10268a0 = hashMap;
        objectReader.f();
        return gVar;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
