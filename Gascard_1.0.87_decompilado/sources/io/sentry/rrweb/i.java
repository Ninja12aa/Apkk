package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.protocol.User;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements T {

    /* renamed from: H, reason: collision with root package name */
    public int f10270H;

    /* renamed from: L, reason: collision with root package name */
    public float f10271L;

    /* renamed from: M, reason: collision with root package name */
    public float f10272M;

    /* renamed from: Q, reason: collision with root package name */
    public long f10273Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f10274X;

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H(User.JsonKeys.ID).h(this.f10270H);
        objectWriter.H("x").m(this.f10271L);
        objectWriter.H("y").m(this.f10272M);
        objectWriter.H("timeOffset").h(this.f10273Q);
        HashMap hashMap = this.f10274X;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10274X.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
    }
}
