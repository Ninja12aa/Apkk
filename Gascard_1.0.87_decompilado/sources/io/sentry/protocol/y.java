package io.sentry.protocol;

import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.T;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class y implements T {

    /* renamed from: H, reason: collision with root package name */
    public final String f10226H;

    /* renamed from: L, reason: collision with root package name */
    public final List f10227L;

    /* renamed from: M, reason: collision with root package name */
    public HashMap f10228M;

    public y(String str, List list) {
        this.f10226H = str;
        this.f10227L = list;
    }

    @Override // io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.d();
        String str = this.f10226H;
        if (str != null) {
            objectWriter.H("rendering_system").q(str);
        }
        List list = this.f10227L;
        if (list != null) {
            objectWriter.H("windows").v(iLogger, list);
        }
        HashMap hashMap = this.f10228M;
        if (hashMap != null) {
            for (String str2 : hashMap.keySet()) {
                objectWriter.H(str2).v(iLogger, this.f10228M.get(str2));
            }
        }
        objectWriter.f();
    }
}
