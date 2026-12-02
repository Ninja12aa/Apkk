package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Message implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10019H;

    /* renamed from: L, reason: collision with root package name */
    public String f10020L;

    /* renamed from: M, reason: collision with root package name */
    public List f10021M;

    /* renamed from: Q, reason: collision with root package name */
    public ConcurrentHashMap f10022Q;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10019H != null) {
            objectWriter.H("formatted").q(this.f10019H);
        }
        if (this.f10020L != null) {
            objectWriter.H("message").q(this.f10020L);
        }
        List list = this.f10021M;
        if (list != null && !list.isEmpty()) {
            objectWriter.H("params").v(iLogger, this.f10021M);
        }
        ConcurrentHashMap concurrentHashMap = this.f10022Q;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10022Q, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
