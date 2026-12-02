package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import io.sentry.rrweb.RRWebEvent;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends RRWebEvent implements T {

    /* renamed from: H, reason: collision with root package name */
    public String f10279H;

    /* renamed from: L, reason: collision with root package name */
    public int f10280L;

    /* renamed from: M, reason: collision with root package name */
    public int f10281M;

    /* renamed from: Q, reason: collision with root package name */
    public HashMap f10282Q;

    public l() {
        super(RRWebEventType.Meta);
        this.f10279H = "";
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f10280L == lVar.f10280L && this.f10281M == lVar.f10281M && io.sentry.util.a.h(this.f10279H, lVar.f10279H)) {
            return true;
        }
        return false;
    }

    @Override // io.sentry.rrweb.RRWebEvent
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(super.hashCode()), this.f10279H, Integer.valueOf(this.f10280L), Integer.valueOf(this.f10281M)});
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        new RRWebEvent.Serializer().serialize(this, objectWriter, iLogger);
        objectWriter.H("data");
        objectWriter.d();
        objectWriter.H("href").q(this.f10279H);
        objectWriter.H("height").h(this.f10280L);
        objectWriter.H("width").h(this.f10281M);
        HashMap hashMap = this.f10282Q;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f10282Q.get(str);
                objectWriter.H(str);
                objectWriter.v(iLogger, obj);
            }
        }
        objectWriter.f();
        objectWriter.f();
    }
}
