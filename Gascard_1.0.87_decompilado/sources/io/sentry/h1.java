package io.sentry;

import B.AbstractC0025m0;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h1 implements T {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9914H;

    /* renamed from: L, reason: collision with root package name */
    public final Object f9915L;

    /* renamed from: M, reason: collision with root package name */
    public AbstractMap f9916M;

    public /* synthetic */ h1(int i6, Object obj) {
        this.f9914H = i6;
        this.f9915L = obj;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        switch (this.f9914H) {
            case 0:
                objectWriter.d();
                objectWriter.H("items").v(iLogger, (List) this.f9915L);
                HashMap hashMap = (HashMap) this.f9916M;
                if (hashMap != null) {
                    for (String str : hashMap.keySet()) {
                        objectWriter.H(str).v(iLogger, ((HashMap) this.f9916M).get(str));
                    }
                }
                objectWriter.f();
                return;
            default:
                objectWriter.d();
                String str2 = (String) this.f9915L;
                if (str2 != null) {
                    objectWriter.H("source").v(iLogger, str2);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f9916M;
                if (concurrentHashMap != null) {
                    for (K k6 : concurrentHashMap.keySet()) {
                        AbstractC0025m0.z((ConcurrentHashMap) this.f9916M, k6, objectWriter, k6, iLogger);
                    }
                }
                objectWriter.f();
                return;
        }
    }
}
