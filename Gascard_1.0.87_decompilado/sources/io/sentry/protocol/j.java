package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j implements T {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f10124H = 1;

    /* renamed from: L, reason: collision with root package name */
    public String f10125L;

    /* renamed from: M, reason: collision with root package name */
    public Object f10126M;

    /* renamed from: Q, reason: collision with root package name */
    public AbstractMap f10127Q;

    public /* synthetic */ j() {
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        switch (this.f10124H) {
            case 0:
                objectWriter.d();
                objectWriter.H("value").k((Number) this.f10126M);
                String str = this.f10125L;
                if (str != null) {
                    objectWriter.H("unit").q(str);
                }
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f10127Q;
                if (concurrentHashMap != null) {
                    for (K k6 : concurrentHashMap.keySet()) {
                        AbstractC0025m0.z((ConcurrentHashMap) this.f10127Q, k6, objectWriter, k6, iLogger);
                    }
                }
                objectWriter.f();
                return;
            default:
                objectWriter.d();
                objectWriter.H("type").v(iLogger, this.f10125L);
                objectWriter.H("value").v(iLogger, this.f10126M);
                HashMap hashMap = (HashMap) this.f10127Q;
                if (hashMap != null) {
                    for (String str2 : hashMap.keySet()) {
                        objectWriter.H(str2).v(iLogger, ((HashMap) this.f10127Q).get(str2));
                    }
                }
                objectWriter.f();
                return;
        }
    }

    public j(String str, Number number) {
        this.f10126M = number;
        this.f10125L = str;
    }
}
