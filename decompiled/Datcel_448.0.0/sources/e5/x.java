package e5;

import H1.E;
import j5.C0864b;
import java.io.IOException;
import java.net.URI;
import java.util.HashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class x {

    /* renamed from: k, reason: collision with root package name */
    public static long f11663k;

    /* renamed from: a, reason: collision with root package name */
    public b5.m f11664a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f11665b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11666c = false;

    /* renamed from: d, reason: collision with root package name */
    public long f11667d = 0;

    /* renamed from: e, reason: collision with root package name */
    public f5.b f11668e;

    /* renamed from: f, reason: collision with root package name */
    public final E f11669f;

    /* renamed from: g, reason: collision with root package name */
    public ScheduledFuture f11670g;

    /* renamed from: h, reason: collision with root package name */
    public ScheduledFuture f11671h;

    /* renamed from: i, reason: collision with root package name */
    public final C0864b f11672i;

    /* renamed from: j, reason: collision with root package name */
    public final s3.k f11673j;

    public x(L1.a aVar, I0.f fVar, String str, String str2, E e9, String str3) {
        this.f11672i = (C0864b) aVar.f4278c;
        this.f11669f = e9;
        long j9 = f11663k;
        f11663k = 1 + j9;
        this.f11673j = new s3.k((L0.w) aVar.f4281f, "WebSocket", "ws_" + j9, 29);
        str = str == null ? (String) fVar.f3031c : str;
        String str4 = fVar.f3030b ? "wss" : "ws";
        StringBuilder sb = new StringBuilder();
        sb.append(str4);
        sb.append("://");
        sb.append(str);
        sb.append("/.ws?ns=");
        String n2 = B2.v.n(sb, (String) fVar.f3032d, "&v=5");
        URI create = URI.create(str3 != null ? AbstractC1330t.d(n2, "&ls=", str3) : n2);
        HashMap hashMap = new HashMap();
        hashMap.put("User-Agent", aVar.f4277b);
        hashMap.put("X-Firebase-GMPID", (String) aVar.f4282g);
        hashMap.put("X-Firebase-AppCheck", str2);
        this.f11664a = new b5.m(this, new p5.c(aVar, create, hashMap));
    }

    public static void a(x xVar) {
        if (!xVar.f11666c) {
            s3.k kVar = xVar.f11673j;
            if (kVar.N()) {
                kVar.t("closing itself", null, new Object[0]);
            }
            xVar.f();
        }
        xVar.f11664a = null;
        ScheduledFuture scheduledFuture = xVar.f11670g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    public final void b(String str) {
        s3.k kVar = this.f11673j;
        f5.b bVar = this.f11668e;
        if (bVar.f12005t) {
            throw new IllegalStateException("Trying to add string after reading");
        }
        if (str.length() > 0) {
            bVar.f11999a.add(str);
        }
        long j9 = this.f11667d - 1;
        this.f11667d = j9;
        if (j9 == 0) {
            try {
                f5.b bVar2 = this.f11668e;
                if (bVar2.f12005t) {
                    throw new IllegalStateException("Trying to freeze frozen StringListReader");
                }
                bVar2.f12005t = true;
                HashMap u6 = p8.a.u(bVar2.toString());
                this.f11668e = null;
                if (kVar.N()) {
                    kVar.t("handleIncomingFrame complete frame: " + u6, null, new Object[0]);
                }
                this.f11669f.k(u6);
            } catch (IOException e9) {
                kVar.z("Error parsing frame: " + this.f11668e.toString(), e9);
                c();
                f();
            } catch (ClassCastException e10) {
                kVar.z("Error parsing frame (cast error): " + this.f11668e.toString(), e10);
                c();
                f();
            }
        }
    }

    public final void c() {
        s3.k kVar = this.f11673j;
        if (kVar.N()) {
            kVar.t("websocket is being closed", null, new Object[0]);
        }
        this.f11666c = true;
        ((p5.c) this.f11664a.f9451b).a();
        ScheduledFuture scheduledFuture = this.f11671h;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledFuture scheduledFuture2 = this.f11670g;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
    }

    public final void d(int i9) {
        this.f11667d = i9;
        this.f11668e = new f5.b();
        s3.k kVar = this.f11673j;
        if (kVar.N()) {
            kVar.t("HandleNewFrameCount: " + this.f11667d, null, new Object[0]);
        }
    }

    public final void e() {
        if (this.f11666c) {
            return;
        }
        ScheduledFuture scheduledFuture = this.f11670g;
        s3.k kVar = this.f11673j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            if (kVar.N()) {
                kVar.t("Reset keepAlive. Remaining: " + this.f11670g.getDelay(TimeUnit.MILLISECONDS), null, new Object[0]);
            }
        } else if (kVar.N()) {
            kVar.t("Reset keepAlive", null, new Object[0]);
        }
        this.f11670g = this.f11672i.schedule(new v(this, 1), 45000L, TimeUnit.MILLISECONDS);
    }

    public final void f() {
        this.f11666c = true;
        boolean z8 = this.f11665b;
        E e9 = this.f11669f;
        e9.f2521d = null;
        s3.k kVar = (s3.k) e9.f2523f;
        if (z8 || e9.f2519b != 1) {
            if (kVar.N()) {
                kVar.t("Realtime connection lost", null, new Object[0]);
            }
        } else if (kVar.N()) {
            kVar.t("Realtime connection failed", null, new Object[0]);
        }
        e9.e(2);
    }
}
