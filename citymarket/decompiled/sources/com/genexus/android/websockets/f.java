package com.genexus.android.websockets;

import java.util.concurrent.TimeUnit;
import u3.g0;
import va.z;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static e f7819a;

    public static e a() {
        e eVar;
        synchronized (f.class) {
            try {
                if (f7819a == null) {
                    z.a aVar = new z.a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    f7819a = new e(WebSocketClient.WEB_SOCKETS_EVENTS_LISTENER, aVar.e(10L, timeUnit).Q(0L, timeUnit).b(), 10, c.b(g0.f34456a.get()));
                }
                eVar = f7819a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }
}
