package io.sentry.clientreport;

import io.sentry.Breadcrumb;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e implements T {

    /* renamed from: H, reason: collision with root package name */
    public final String f9855H;

    /* renamed from: L, reason: collision with root package name */
    public final String f9856L;

    /* renamed from: M, reason: collision with root package name */
    public final Long f9857M;

    /* renamed from: Q, reason: collision with root package name */
    public HashMap f9858Q;

    public e(String str, String str2, Long l4) {
        this.f9855H = str;
        this.f9856L = str2;
        this.f9857M = l4;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("reason").q(this.f9855H);
        objectWriter.H(Breadcrumb.JsonKeys.CATEGORY).q(this.f9856L);
        objectWriter.H("quantity").k(this.f9857M);
        HashMap hashMap = this.f9858Q;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f9858Q.get(str));
            }
        }
        objectWriter.f();
    }

    public final String toString() {
        return "DiscardedEvent{reason='" + this.f9855H + "', category='" + this.f9856L + "', quantity=" + this.f9857M + '}';
    }
}
