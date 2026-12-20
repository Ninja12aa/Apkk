package p7;

import aa.k;
import aa.l;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n9.u;
import p7.b;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private final Context f32662a;

    /* renamed from: b, reason: collision with root package name */
    private final List f32663b;

    /* renamed from: c, reason: collision with root package name */
    private p7.a f32664c;

    /* renamed from: d, reason: collision with root package name */
    private ConnectivityManager.NetworkCallback f32665d;

    public interface a {
        void a();

        void b();
    }

    /* renamed from: p7.b$b, reason: collision with other inner class name */
    public static final class C0274b extends ConnectivityManager.NetworkCallback {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f32666a = new Handler(Looper.getMainLooper());

        C0274b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void c(b bVar) {
            k.f(bVar, "this$0");
            Iterator it = bVar.d().iterator();
            while (it.hasNext()) {
                ((a) it.next()).a();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void d(b bVar) {
            k.f(bVar, "this$0");
            Iterator it = bVar.d().iterator();
            while (it.hasNext()) {
                ((a) it.next()).b();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            k.f(network, "network");
            Handler handler = this.f32666a;
            final b bVar = b.this;
            handler.post(new Runnable() { // from class: p7.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0274b.c(b.this);
                }
            });
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            k.f(network, "network");
            Handler handler = this.f32666a;
            final b bVar = b.this;
            handler.post(new Runnable() { // from class: p7.d
                @Override // java.lang.Runnable
                public final void run() {
                    b.C0274b.d(b.this);
                }
            });
        }
    }

    static final class c extends l implements z9.a {
        c() {
            super(0);
        }

        public final void a() {
            Iterator it = b.this.d().iterator();
            while (it.hasNext()) {
                ((a) it.next()).a();
            }
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    static final class d extends l implements z9.a {
        d() {
            super(0);
        }

        public final void a() {
            Iterator it = b.this.d().iterator();
            while (it.hasNext()) {
                ((a) it.next()).b();
            }
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    public b(Context context) {
        k.f(context, "context");
        this.f32662a = context;
        this.f32663b = new ArrayList();
    }

    private final void b(Context context) {
        C0274b c0274b = new C0274b();
        this.f32665d = c0274b;
        Object systemService = context.getSystemService("connectivity");
        k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).registerDefaultNetworkCallback(c0274b);
    }

    private final void c(Context context) {
        p7.a aVar = new p7.a(new c(), new d());
        this.f32664c = aVar;
        context.registerReceiver(aVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public final void a() {
        ConnectivityManager.NetworkCallback networkCallback = this.f32665d;
        if (networkCallback == null) {
            return;
        }
        Object systemService = this.f32662a.getSystemService("connectivity");
        k.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ((ConnectivityManager) systemService).unregisterNetworkCallback(networkCallback);
        this.f32663b.clear();
        this.f32665d = null;
        this.f32664c = null;
    }

    public final List d() {
        return this.f32663b;
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 24) {
            b(this.f32662a);
        } else {
            c(this.f32662a);
        }
    }
}
