package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j extends d implements T {

    /* renamed from: L, reason: collision with root package name */
    public int f10275L;

    /* renamed from: M, reason: collision with root package name */
    public List f10276M;

    /* renamed from: Q, reason: collision with root package name */
    public HashMap f10277Q;

    /* renamed from: X, reason: collision with root package name */
    public HashMap f10278X;

    public j() {
        super(c.TouchMove);
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H("source").v(iLogger, this.f10261H);
        List list = this.f10276M;
        if (list != null && !list.isEmpty()) {
            objectWriter.H("positions").v(iLogger, this.f10276M);
        }
        objectWriter.H("pointerId").h(this.f10275L);
        HashMap hashMap = this.f10278X;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10278X.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
        HashMap hashMap2 = this.f10277Q;
        if (hashMap2 != null) {
            for (String str2 : hashMap2.keySet()) {
                Object obj2 = this.f10277Q.get(str2);
                objectWriter.H(str2);
                objectWriter.v(iLogger, obj2);
            }
        }
        objectWriter.f();
    }
}
