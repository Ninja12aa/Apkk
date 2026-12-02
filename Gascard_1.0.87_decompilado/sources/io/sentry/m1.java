package io.sentry;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class m1 implements T {

    /* renamed from: H, reason: collision with root package name */
    public final List f9971H;

    /* renamed from: L, reason: collision with root package name */
    public HashMap f9972L;

    public m1(List list) {
        this.f9971H = list;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        objectWriter.H("items").v(iLogger, this.f9971H);
        HashMap hashMap = this.f9972L;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.H(str).v(iLogger, this.f9972L.get(str));
            }
        }
        objectWriter.f();
    }
}
