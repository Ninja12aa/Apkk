package com.squareup.picasso;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.squareup.picasso.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* loaded from: classes3.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    final b f25860a;

    /* renamed from: b, reason: collision with root package name */
    final Context f25861b;

    /* renamed from: c, reason: collision with root package name */
    final ExecutorService f25862c;

    /* renamed from: d, reason: collision with root package name */
    final u7.b f25863d;

    /* renamed from: e, reason: collision with root package name */
    final Map f25864e;

    /* renamed from: f, reason: collision with root package name */
    final Map f25865f;

    /* renamed from: g, reason: collision with root package name */
    final Map f25866g;

    /* renamed from: h, reason: collision with root package name */
    final Set f25867h;

    /* renamed from: i, reason: collision with root package name */
    final Handler f25868i;

    /* renamed from: j, reason: collision with root package name */
    final Handler f25869j;

    /* renamed from: k, reason: collision with root package name */
    final u7.a f25870k;

    /* renamed from: l, reason: collision with root package name */
    final v f25871l;

    /* renamed from: m, reason: collision with root package name */
    final List f25872m;

    /* renamed from: n, reason: collision with root package name */
    final c f25873n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f25874o;

    /* renamed from: p, reason: collision with root package name */
    boolean f25875p;

    private static class a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        private final f f25876a;

        /* renamed from: com.squareup.picasso.f$a$a, reason: collision with other inner class name */
        class RunnableC0184a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Message f25877a;

            RunnableC0184a(Message message) {
                this.f25877a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unknown handler message received: " + this.f25877a.what);
            }
        }

        a(Looper looper, f fVar) {
            super(looper);
            this.f25876a = fVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case 1:
                    this.f25876a.v((com.squareup.picasso.a) message.obj);
                    break;
                case 2:
                    this.f25876a.o((com.squareup.picasso.a) message.obj);
                    break;
                case 3:
                case 8:
                default:
                    p.f25915o.post(new RunnableC0184a(message));
                    break;
                case 4:
                    this.f25876a.p((com.squareup.picasso.c) message.obj);
                    break;
                case 5:
                    this.f25876a.u((com.squareup.picasso.c) message.obj);
                    break;
                case 6:
                    this.f25876a.q((com.squareup.picasso.c) message.obj, false);
                    break;
                case 7:
                    this.f25876a.n();
                    break;
                case 9:
                    this.f25876a.r((NetworkInfo) message.obj);
                    break;
                case 10:
                    this.f25876a.m(message.arg1 == 1);
                    break;
                case 11:
                    this.f25876a.s(message.obj);
                    break;
                case 12:
                    this.f25876a.t(message.obj);
                    break;
            }
        }
    }

    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    static class c extends BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        private final f f25879a;

        c(f fVar) {
            this.f25879a = fVar;
        }

        void a() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
            if (this.f25879a.f25874o) {
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.f25879a.f25861b.registerReceiver(this, intentFilter);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                if (intent.hasExtra("state")) {
                    this.f25879a.b(intent.getBooleanExtra("state", false));
                }
            } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                this.f25879a.f(((ConnectivityManager) w.n(context, "connectivity")).getActiveNetworkInfo());
            }
        }
    }

    f(Context context, ExecutorService executorService, Handler handler, u7.b bVar, u7.a aVar, v vVar) {
        b bVar2 = new b();
        this.f25860a = bVar2;
        bVar2.start();
        w.h(bVar2.getLooper());
        this.f25861b = context;
        this.f25862c = executorService;
        this.f25864e = new LinkedHashMap();
        this.f25865f = new WeakHashMap();
        this.f25866g = new WeakHashMap();
        this.f25867h = new LinkedHashSet();
        this.f25868i = new a(bVar2.getLooper(), this);
        this.f25863d = bVar;
        this.f25869j = handler;
        this.f25870k = aVar;
        this.f25871l = vVar;
        this.f25872m = new ArrayList(4);
        this.f25875p = w.p(context);
        this.f25874o = w.o(context, "android.permission.ACCESS_NETWORK_STATE");
        c cVar = new c(this);
        this.f25873n = cVar;
        cVar.a();
    }

    private void a(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        Bitmap bitmap = cVar.f25849m;
        if (bitmap != null) {
            bitmap.prepareToDraw();
        }
        this.f25872m.add(cVar);
        if (this.f25868i.hasMessages(7)) {
            return;
        }
        this.f25868i.sendEmptyMessageDelayed(7, 200L);
    }

    private void i() {
        if (this.f25865f.isEmpty()) {
            return;
        }
        Iterator it = this.f25865f.values().iterator();
        while (it.hasNext()) {
            com.squareup.picasso.a aVar = (com.squareup.picasso.a) it.next();
            it.remove();
            if (aVar.g().f25929m) {
                w.s("Dispatcher", "replaying", aVar.i().d());
            }
            w(aVar, false);
        }
    }

    private void j(List list) {
        if (list == null || list.isEmpty() || !((com.squareup.picasso.c) list.get(0)).q().f25929m) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            com.squareup.picasso.c cVar = (com.squareup.picasso.c) it.next();
            if (sb2.length() > 0) {
                sb2.append(", ");
            }
            sb2.append(w.j(cVar));
        }
        w.s("Dispatcher", "delivered", sb2.toString());
    }

    private void k(com.squareup.picasso.a aVar) {
        Object k10 = aVar.k();
        if (k10 != null) {
            aVar.f25826k = true;
            this.f25865f.put(k10, aVar);
        }
    }

    private void l(com.squareup.picasso.c cVar) {
        com.squareup.picasso.a h10 = cVar.h();
        if (h10 != null) {
            k(h10);
        }
        List i10 = cVar.i();
        if (i10 != null) {
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                k((com.squareup.picasso.a) i10.get(i11));
            }
        }
    }

    void b(boolean z10) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(10, z10 ? 1 : 0, 0));
    }

    void c(com.squareup.picasso.a aVar) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(2, aVar));
    }

    void d(com.squareup.picasso.c cVar) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(4, cVar));
    }

    void e(com.squareup.picasso.c cVar) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(6, cVar));
    }

    void f(NetworkInfo networkInfo) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(9, networkInfo));
    }

    void g(com.squareup.picasso.c cVar) {
        Handler handler = this.f25868i;
        handler.sendMessageDelayed(handler.obtainMessage(5, cVar), 500L);
    }

    void h(com.squareup.picasso.a aVar) {
        Handler handler = this.f25868i;
        handler.sendMessage(handler.obtainMessage(1, aVar));
    }

    void m(boolean z10) {
        this.f25875p = z10;
    }

    void n() {
        ArrayList arrayList = new ArrayList(this.f25872m);
        this.f25872m.clear();
        Handler handler = this.f25869j;
        handler.sendMessage(handler.obtainMessage(8, arrayList));
        j(arrayList);
    }

    void o(com.squareup.picasso.a aVar) {
        String d10 = aVar.d();
        com.squareup.picasso.c cVar = (com.squareup.picasso.c) this.f25864e.get(d10);
        if (cVar != null) {
            cVar.f(aVar);
            if (cVar.c()) {
                this.f25864e.remove(d10);
                if (aVar.g().f25929m) {
                    w.s("Dispatcher", "canceled", aVar.i().d());
                }
            }
        }
        if (this.f25867h.contains(aVar.j())) {
            this.f25866g.remove(aVar.k());
            if (aVar.g().f25929m) {
                w.t("Dispatcher", "canceled", aVar.i().d(), "because paused request got canceled");
            }
        }
        com.squareup.picasso.a aVar2 = (com.squareup.picasso.a) this.f25865f.remove(aVar.k());
        if (aVar2 == null || !aVar2.g().f25929m) {
            return;
        }
        w.t("Dispatcher", "canceled", aVar2.i().d(), "from replaying");
    }

    void p(com.squareup.picasso.c cVar) {
        if (l.b(cVar.p())) {
            this.f25870k.a(cVar.n(), cVar.s());
        }
        this.f25864e.remove(cVar.n());
        a(cVar);
        if (cVar.q().f25929m) {
            w.t("Dispatcher", "batched", w.j(cVar), "for completion");
        }
    }

    void q(com.squareup.picasso.c cVar, boolean z10) {
        if (cVar.q().f25929m) {
            String j10 = w.j(cVar);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("for error");
            sb2.append(z10 ? " (will replay)" : "");
            w.t("Dispatcher", "batched", j10, sb2.toString());
        }
        this.f25864e.remove(cVar.n());
        a(cVar);
    }

    void r(NetworkInfo networkInfo) {
        ExecutorService executorService = this.f25862c;
        if (executorService instanceof q) {
            ((q) executorService).a(networkInfo);
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            return;
        }
        i();
    }

    void s(Object obj) {
        if (this.f25867h.add(obj)) {
            Iterator it = this.f25864e.values().iterator();
            while (it.hasNext()) {
                com.squareup.picasso.c cVar = (com.squareup.picasso.c) it.next();
                boolean z10 = cVar.q().f25929m;
                com.squareup.picasso.a h10 = cVar.h();
                List i10 = cVar.i();
                boolean z11 = (i10 == null || i10.isEmpty()) ? false : true;
                if (h10 != null || z11) {
                    if (h10 != null && h10.j().equals(obj)) {
                        cVar.f(h10);
                        this.f25866g.put(h10.k(), h10);
                        if (z10) {
                            w.t("Dispatcher", "paused", h10.f25817b.d(), "because tag '" + obj + "' was paused");
                        }
                    }
                    if (z11) {
                        for (int size = i10.size() - 1; size >= 0; size--) {
                            com.squareup.picasso.a aVar = (com.squareup.picasso.a) i10.get(size);
                            if (aVar.j().equals(obj)) {
                                cVar.f(aVar);
                                this.f25866g.put(aVar.k(), aVar);
                                if (z10) {
                                    w.t("Dispatcher", "paused", aVar.f25817b.d(), "because tag '" + obj + "' was paused");
                                }
                            }
                        }
                    }
                    if (cVar.c()) {
                        it.remove();
                        if (z10) {
                            w.t("Dispatcher", "canceled", w.j(cVar), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    void t(Object obj) {
        if (this.f25867h.remove(obj)) {
            Iterator it = this.f25866g.values().iterator();
            ArrayList arrayList = null;
            while (it.hasNext()) {
                com.squareup.picasso.a aVar = (com.squareup.picasso.a) it.next();
                if (aVar.j().equals(obj)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(aVar);
                    it.remove();
                }
            }
            if (arrayList != null) {
                Handler handler = this.f25869j;
                handler.sendMessage(handler.obtainMessage(13, arrayList));
            }
        }
    }

    void u(com.squareup.picasso.c cVar) {
        if (cVar.u()) {
            return;
        }
        boolean z10 = false;
        if (this.f25862c.isShutdown()) {
            q(cVar, false);
            return;
        }
        if (cVar.w(this.f25875p, this.f25874o ? ((ConnectivityManager) w.n(this.f25861b, "connectivity")).getActiveNetworkInfo() : null)) {
            if (cVar.q().f25929m) {
                w.s("Dispatcher", "retrying", w.j(cVar));
            }
            if (cVar.k() instanceof n.a) {
                cVar.f25845i |= m.NO_CACHE.f25907a;
            }
            cVar.f25850n = this.f25862c.submit(cVar);
            return;
        }
        if (this.f25874o && cVar.x()) {
            z10 = true;
        }
        q(cVar, z10);
        if (z10) {
            l(cVar);
        }
    }

    void v(com.squareup.picasso.a aVar) {
        w(aVar, true);
    }

    void w(com.squareup.picasso.a aVar, boolean z10) {
        if (this.f25867h.contains(aVar.j())) {
            this.f25866g.put(aVar.k(), aVar);
            if (aVar.g().f25929m) {
                w.t("Dispatcher", "paused", aVar.f25817b.d(), "because tag '" + aVar.j() + "' is paused");
                return;
            }
            return;
        }
        com.squareup.picasso.c cVar = (com.squareup.picasso.c) this.f25864e.get(aVar.d());
        if (cVar != null) {
            cVar.b(aVar);
            return;
        }
        if (this.f25862c.isShutdown()) {
            if (aVar.g().f25929m) {
                w.t("Dispatcher", "ignored", aVar.f25817b.d(), "because shut down");
                return;
            }
            return;
        }
        com.squareup.picasso.c g10 = com.squareup.picasso.c.g(aVar.g(), this, this.f25870k, this.f25871l, aVar);
        g10.f25850n = this.f25862c.submit(g10);
        this.f25864e.put(aVar.d(), g10);
        if (z10) {
            this.f25865f.remove(aVar.k());
        }
        if (aVar.g().f25929m) {
            w.s("Dispatcher", "enqueued", aVar.f25817b.d());
        }
    }
}
