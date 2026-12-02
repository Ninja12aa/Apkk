package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g implements T {

    /* renamed from: H, reason: collision with root package name */
    public final String f10111H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f10112L;

    /* renamed from: M, reason: collision with root package name */
    public ConcurrentHashMap f10113M;

    public g(String str, boolean z3) {
        this.f10111H = str;
        this.f10112L = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && g.class == obj.getClass()) {
            g gVar = (g) obj;
            if (io.sentry.util.a.h(this.f10111H, gVar.f10111H) && io.sentry.util.a.h(Boolean.valueOf(this.f10112L), Boolean.valueOf(gVar.f10112L))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f10111H, Boolean.valueOf(this.f10112L)});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("flag").q(this.f10111H);
        objectWriter.H("result").I(this.f10112L);
        ConcurrentHashMap concurrentHashMap = this.f10113M;
        if (concurrentHashMap != null) {
            for (K k6 : concurrentHashMap.keySet()) {
                objectWriter.H(k6).v(iLogger, this.f10113M.get(k6));
            }
        }
        objectWriter.f();
    }
}
