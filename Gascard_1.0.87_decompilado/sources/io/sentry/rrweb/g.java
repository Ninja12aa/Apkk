package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.protocol.User;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends d implements T {

    /* renamed from: L, reason: collision with root package name */
    public f f10262L;

    /* renamed from: M, reason: collision with root package name */
    public int f10263M;

    /* renamed from: Q, reason: collision with root package name */
    public float f10264Q;

    /* renamed from: X, reason: collision with root package name */
    public float f10265X;

    /* renamed from: Y, reason: collision with root package name */
    public int f10266Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f10267Z;

    /* renamed from: a0, reason: collision with root package name */
    public HashMap f10268a0;

    /* renamed from: b0, reason: collision with root package name */
    public HashMap f10269b0;

    public g() {
        super(c.MouseInteraction);
        this.f10266Y = 2;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H("source").v(iLogger, this.f10261H);
        objectWriter.H("type").v(iLogger, this.f10262L);
        objectWriter.H(User.JsonKeys.ID).h(this.f10263M);
        objectWriter.H("x").m(this.f10264Q);
        objectWriter.H("y").m(this.f10265X);
        objectWriter.H("pointerType").h(this.f10266Y);
        objectWriter.H("pointerId").h(this.f10267Z);
        HashMap hashMap = this.f10269b0;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10269b0.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
        HashMap hashMap2 = this.f10268a0;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f10268a0.get(str2);
                objectWriter.H(str2);
                objectWriter.v(iLogger, obj2);
            }
        }
        objectWriter.f();
    }
}
