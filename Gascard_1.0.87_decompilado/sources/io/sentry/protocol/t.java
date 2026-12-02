package io.sentry.protocol;

import B.AbstractC0025m0;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.AbstractMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t implements T {

    /* renamed from: H, reason: collision with root package name */
    public List f10208H;

    /* renamed from: L, reason: collision with root package name */
    public AbstractMap f10209L;

    /* renamed from: M, reason: collision with root package name */
    public Boolean f10210M;

    /* renamed from: Q, reason: collision with root package name */
    public s f10211Q;

    /* renamed from: X, reason: collision with root package name */
    public ConcurrentHashMap f10212X;

    public t(List list) {
        this.f10208H = list;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10208H != null) {
            objectWriter.H("frames").v(iLogger, this.f10208H);
        }
        if (this.f10209L != null) {
            objectWriter.H("registers").v(iLogger, this.f10209L);
        }
        if (this.f10210M != null) {
            objectWriter.H("snapshot").A(this.f10210M);
        }
        if (this.f10211Q != null) {
            objectWriter.H("instruction_addr_adjustment").v(iLogger, this.f10211Q);
        }
        ConcurrentHashMap concurrentHashMap = this.f10212X;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f10212X, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
