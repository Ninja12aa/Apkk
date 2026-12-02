package io.sentry.rrweb;

import io.sentry.I;
import io.sentry.ILogger;
import io.sentry.ObjectReader;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements I {
    public static j a(ObjectReader objectReader, ILogger iLogger) {
        objectReader.d();
        j jVar = new j();
        RRWebEvent.Deserializer deserializer = new RRWebEvent.Deserializer();
        HashMap hashMap = null;
        while (objectReader.peek() == io.sentry.vendor.gson.stream.b.NAME) {
            String M6 = objectReader.M();
            M6.getClass();
            if (!M6.equals("data")) {
                if (!deserializer.deserializeValue(jVar, M6, objectReader, iLogger)) {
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
                    if (!M7.equals("pointerId")) {
                        if (!M7.equals("positions")) {
                            if (M7.equals("source")) {
                                c cVar = (c) objectReader.v(iLogger, new io.sentry.protocol.profiling.b(3));
                                io.sentry.util.a.s("", cVar);
                                jVar.f10261H = cVar;
                            } else {
                                if (hashMap2 == null) {
                                    hashMap2 = new HashMap();
                                }
                                objectReader.s(iLogger, hashMap2, M7);
                            }
                        } else {
                            jVar.f10276M = objectReader.I(iLogger, new io.sentry.protocol.profiling.b(5));
                        }
                    } else {
                        jVar.f10275L = objectReader.nextInt();
                    }
                }
                jVar.f10278X = hashMap2;
                objectReader.f();
            }
        }
        jVar.f10277Q = hashMap;
        objectReader.f();
        return jVar;
    }

    @Override // io.sentry.I
    public final /* bridge */ /* synthetic */ Object deserialize(ObjectReader objectReader, ILogger iLogger) {
        return a(objectReader, iLogger);
    }
}
