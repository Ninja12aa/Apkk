package io.sentry.protocol.profiling;

import O2.R6;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.AbstractMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c implements T {

    /* renamed from: H, reason: collision with root package name */
    public double f10167H;

    /* renamed from: L, reason: collision with root package name */
    public int f10168L;

    /* renamed from: M, reason: collision with root package name */
    public String f10169M;

    /* renamed from: Q, reason: collision with root package name */
    public AbstractMap f10170Q;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("timestamp").v(iLogger, R6.a(this.f10167H));
        objectWriter.H("stack_id").v(iLogger, Integer.valueOf(this.f10168L));
        if (this.f10169M != null) {
            objectWriter.H("thread_id").v(iLogger, this.f10169M);
        }
        AbstractMap abstractMap = this.f10170Q;
        if (abstractMap != null) {
            for (String str : abstractMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10170Q.get(str));
            }
        }
        objectWriter.f();
    }
}
