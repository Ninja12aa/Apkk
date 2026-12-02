package io.sentry;

import B.AbstractC0025m0;
import io.sentry.protocol.User;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D0 implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f8491H;

    /* renamed from: L, reason: collision with root package name */
    public String f8492L;

    /* renamed from: M, reason: collision with root package name */
    public String f8493M;

    /* renamed from: Q, reason: collision with root package name */
    public Long f8494Q;

    /* renamed from: X, reason: collision with root package name */
    public Long f8495X;

    /* renamed from: Y, reason: collision with root package name */
    public Long f8496Y;

    /* renamed from: Z, reason: collision with root package name */
    public Long f8497Z;

    /* renamed from: a0, reason: collision with root package name */
    public ConcurrentHashMap f8498a0;

    public D0(ITransaction iTransaction, Long l4, Long l6) {
        String name;
        this.f8491H = iTransaction.j().toString();
        this.f8492L = iTransaction.o().f10461H.toString();
        if (iTransaction.getName().isEmpty()) {
            name = "unknown";
        } else {
            name = iTransaction.getName();
        }
        this.f8493M = name;
        this.f8494Q = l4;
        this.f8496Y = l6;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && D0.class == obj.getClass()) {
                D0 d02 = (D0) obj;
                if (this.f8491H.equals(d02.f8491H) && this.f8492L.equals(d02.f8492L) && this.f8493M.equals(d02.f8493M) && this.f8494Q.equals(d02.f8494Q) && this.f8496Y.equals(d02.f8496Y) && io.sentry.util.a.h(this.f8497Z, d02.f8497Z) && io.sentry.util.a.h(this.f8495X, d02.f8495X) && io.sentry.util.a.h(this.f8498a0, d02.f8498a0)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f8491H, this.f8492L, this.f8493M, this.f8494Q, this.f8495X, this.f8496Y, this.f8497Z, this.f8498a0});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H(User.JsonKeys.ID).v(iLogger, this.f8491H);
        objectWriter.H("trace_id").v(iLogger, this.f8492L);
        objectWriter.H("name").v(iLogger, this.f8493M);
        objectWriter.H("relative_start_ns").v(iLogger, this.f8494Q);
        objectWriter.H("relative_end_ns").v(iLogger, this.f8495X);
        objectWriter.H("relative_cpu_start_ms").v(iLogger, this.f8496Y);
        objectWriter.H("relative_cpu_end_ms").v(iLogger, this.f8497Z);
        ConcurrentHashMap concurrentHashMap = this.f8498a0;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                AbstractC0025m0.z(this.f8498a0, k6, objectWriter, k6, iLogger);
            }
        }
        objectWriter.f();
    }
}
