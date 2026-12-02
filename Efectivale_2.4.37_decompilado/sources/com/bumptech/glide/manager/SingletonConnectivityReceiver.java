package com.bumptech.glide.manager;

import a1.k;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.util.GlideSuppliers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class SingletonConnectivityReceiver {

    /* renamed from: d, reason: collision with root package name */
    private static volatile SingletonConnectivityReceiver f6644d;

    /* renamed from: a, reason: collision with root package name */
    private final FrameworkConnectivityMonitor f6645a;

    /* renamed from: b, reason: collision with root package name */
    final Set f6646b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private boolean f6647c;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface FrameworkConnectivityMonitor {
        boolean a();

        void b();
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements GlideSuppliers.GlideSupplier {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6648a;

        a(Context context) {
            this.f6648a = context;
        }

        @Override // com.bumptech.glide.util.GlideSuppliers.GlideSupplier
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConnectivityManager get() {
            return (ConnectivityManager) this.f6648a.getSystemService("connectivity");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements ConnectivityMonitor.ConnectivityListener {
        b() {
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        public void a(boolean z6) {
            ArrayList arrayList;
            k.a();
            synchronized (SingletonConnectivityReceiver.this) {
                arrayList = new ArrayList(SingletonConnectivityReceiver.this.f6646b);
            }
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((ConnectivityMonitor.ConnectivityListener) obj).a(z6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements FrameworkConnectivityMonitor {

        /* renamed from: a, reason: collision with root package name */
        boolean f6651a;

        /* renamed from: b, reason: collision with root package name */
        final ConnectivityMonitor.ConnectivityListener f6652b;

        /* renamed from: c, reason: collision with root package name */
        private final GlideSuppliers.GlideSupplier f6653c;

        /* renamed from: d, reason: collision with root package name */
        private final ConnectivityManager.NetworkCallback f6654d = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends ConnectivityManager.NetworkCallback {

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
            /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$c$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class RunnableC0082a implements Runnable {

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ boolean f6656b;

                RunnableC0082a(boolean z6) {
                    this.f6656b = z6;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a.this.a(this.f6656b);
                }
            }

            a() {
            }

            private void b(boolean z6) {
                k.v(new RunnableC0082a(z6));
            }

            void a(boolean z6) {
                k.a();
                c cVar = c.this;
                boolean z7 = cVar.f6651a;
                cVar.f6651a = z6;
                if (z7 != z6) {
                    cVar.f6652b.a(z6);
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                b(true);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLost(Network network) {
                b(false);
            }
        }

        c(GlideSuppliers.GlideSupplier glideSupplier, ConnectivityMonitor.ConnectivityListener connectivityListener) {
            this.f6653c = glideSupplier;
            this.f6652b = connectivityListener;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public boolean a() {
            boolean z6;
            if (((ConnectivityManager) this.f6653c.get()).getActiveNetwork() != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f6651a = z6;
            try {
                ((ConnectivityManager) this.f6653c.get()).registerDefaultNetworkCallback(this.f6654d);
                return true;
            } catch (RuntimeException e6) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register callback", e6);
                }
                return false;
            }
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public void b() {
            ((ConnectivityManager) this.f6653c.get()).unregisterNetworkCallback(this.f6654d);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class d implements FrameworkConnectivityMonitor {

        /* renamed from: g, reason: collision with root package name */
        static final Executor f6658g = AsyncTask.SERIAL_EXECUTOR;

        /* renamed from: a, reason: collision with root package name */
        final Context f6659a;

        /* renamed from: b, reason: collision with root package name */
        final ConnectivityMonitor.ConnectivityListener f6660b;

        /* renamed from: c, reason: collision with root package name */
        private final GlideSuppliers.GlideSupplier f6661c;

        /* renamed from: d, reason: collision with root package name */
        volatile boolean f6662d;

        /* renamed from: e, reason: collision with root package name */
        volatile boolean f6663e;

        /* renamed from: f, reason: collision with root package name */
        final BroadcastReceiver f6664f = new a();

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                d.this.e();
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class b implements Runnable {
            b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.f6662d = dVar.c();
                try {
                    d dVar2 = d.this;
                    dVar2.f6659a.registerReceiver(dVar2.f6664f, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    d.this.f6663e = true;
                } catch (SecurityException e6) {
                    if (Log.isLoggable("ConnectivityMonitor", 5)) {
                        Log.w("ConnectivityMonitor", "Failed to register", e6);
                    }
                    d.this.f6663e = false;
                }
            }
        }

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class c implements Runnable {
            c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!d.this.f6663e) {
                    return;
                }
                d.this.f6663e = false;
                d dVar = d.this;
                dVar.f6659a.unregisterReceiver(dVar.f6664f);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.bumptech.glide.manager.SingletonConnectivityReceiver$d$d, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class RunnableC0083d implements Runnable {
            RunnableC0083d() {
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean z6 = d.this.f6662d;
                d dVar = d.this;
                dVar.f6662d = dVar.c();
                if (z6 != d.this.f6662d) {
                    if (Log.isLoggable("ConnectivityMonitor", 3)) {
                        boolean z7 = d.this.f6662d;
                    }
                    d dVar2 = d.this;
                    dVar2.d(dVar2.f6662d);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        public class e implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ boolean f6669b;

            e(boolean z6) {
                this.f6669b = z6;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f6660b.a(this.f6669b);
            }
        }

        d(Context context, GlideSuppliers.GlideSupplier glideSupplier, ConnectivityMonitor.ConnectivityListener connectivityListener) {
            this.f6659a = context.getApplicationContext();
            this.f6661c = glideSupplier;
            this.f6660b = connectivityListener;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public boolean a() {
            f6658g.execute(new b());
            return true;
        }

        @Override // com.bumptech.glide.manager.SingletonConnectivityReceiver.FrameworkConnectivityMonitor
        public void b() {
            f6658g.execute(new c());
        }

        boolean c() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f6661c.get()).getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    return true;
                }
                return false;
            } catch (RuntimeException e6) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e6);
                }
                return true;
            }
        }

        void d(boolean z6) {
            k.v(new e(z6));
        }

        void e() {
            f6658g.execute(new RunnableC0083d());
        }
    }

    private SingletonConnectivityReceiver(Context context) {
        FrameworkConnectivityMonitor dVar;
        GlideSuppliers.GlideSupplier a7 = GlideSuppliers.a(new a(context));
        b bVar = new b();
        if (Build.VERSION.SDK_INT >= 24) {
            dVar = new c(a7, bVar);
        } else {
            dVar = new d(context, a7, bVar);
        }
        this.f6645a = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SingletonConnectivityReceiver a(Context context) {
        if (f6644d == null) {
            synchronized (SingletonConnectivityReceiver.class) {
                try {
                    if (f6644d == null) {
                        f6644d = new SingletonConnectivityReceiver(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f6644d;
    }

    private void b() {
        if (!this.f6647c && !this.f6646b.isEmpty()) {
            this.f6647c = this.f6645a.a();
        }
    }

    private void c() {
        if (this.f6647c && this.f6646b.isEmpty()) {
            this.f6645a.b();
            this.f6647c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void d(ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.f6646b.add(connectivityListener);
        b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void e(ConnectivityMonitor.ConnectivityListener connectivityListener) {
        this.f6646b.remove(connectivityListener);
        c();
    }
}
