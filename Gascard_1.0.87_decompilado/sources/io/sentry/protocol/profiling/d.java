package io.sentry.protocol.profiling;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10171H;

    /* renamed from: L, reason: collision with root package name */
    public int f10172L;

    /* renamed from: M, reason: collision with root package name */
    public HashMap f10173M;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        if (this.f10171H != null) {
            objectWriter.H("name").v(iLogger, this.f10171H);
        }
        objectWriter.H("priority").v(iLogger, Integer.valueOf(this.f10172L));
        HashMap hashMap = this.f10173M;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f10173M.get(str));
            }
        }
        objectWriter.f();
    }
}
