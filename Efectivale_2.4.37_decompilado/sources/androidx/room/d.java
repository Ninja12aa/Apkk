package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.IMultiInstanceInvalidationCallback;
import androidx.room.IMultiInstanceInvalidationService;
import androidx.room.c;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    final Context f4366a;

    /* renamed from: b, reason: collision with root package name */
    final String f4367b;

    /* renamed from: c, reason: collision with root package name */
    int f4368c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.room.c f4369d;

    /* renamed from: e, reason: collision with root package name */
    final c.AbstractC0054c f4370e;

    /* renamed from: f, reason: collision with root package name */
    IMultiInstanceInvalidationService f4371f;

    /* renamed from: g, reason: collision with root package name */
    final Executor f4372g;

    /* renamed from: h, reason: collision with root package name */
    final IMultiInstanceInvalidationCallback f4373h = new a();

    /* renamed from: i, reason: collision with root package name */
    final AtomicBoolean f4374i = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    final ServiceConnection f4375j;

    /* renamed from: k, reason: collision with root package name */
    final Runnable f4376k;

    /* renamed from: l, reason: collision with root package name */
    final Runnable f4377l;

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f4378m;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends IMultiInstanceInvalidationCallback.a {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.room.d$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0055a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String[] f4380b;

            RunnableC0055a(String[] strArr) {
                this.f4380b = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f4369d.e(this.f4380b);
            }
        }

        a() {
        }

        @Override // androidx.room.IMultiInstanceInvalidationCallback
        public void q(String[] strArr) {
            d.this.f4372g.execute(new RunnableC0055a(strArr));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            d.this.f4371f = IMultiInstanceInvalidationService.a.O(iBinder);
            d dVar = d.this;
            dVar.f4372g.execute(dVar.f4376k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            d dVar = d.this;
            dVar.f4372g.execute(dVar.f4377l);
            d.this.f4371f = null;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d dVar = d.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = dVar.f4371f;
                if (iMultiInstanceInvalidationService != null) {
                    dVar.f4368c = iMultiInstanceInvalidationService.B(dVar.f4373h, dVar.f4367b);
                    d dVar2 = d.this;
                    dVar2.f4369d.a(dVar2.f4370e);
                }
            } catch (RemoteException e6) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e6);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.room.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0056d implements Runnable {
        RunnableC0056d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            dVar.f4369d.g(dVar.f4370e);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d dVar = d.this;
            dVar.f4369d.g(dVar.f4370e);
            try {
                d dVar2 = d.this;
                IMultiInstanceInvalidationService iMultiInstanceInvalidationService = dVar2.f4371f;
                if (iMultiInstanceInvalidationService != null) {
                    iMultiInstanceInvalidationService.A0(dVar2.f4373h, dVar2.f4368c);
                }
            } catch (RemoteException e6) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e6);
            }
            d dVar3 = d.this;
            dVar3.f4366a.unbindService(dVar3.f4375j);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f extends c.AbstractC0054c {
        f(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.c.AbstractC0054c
        boolean a() {
            return true;
        }

        @Override // androidx.room.c.AbstractC0054c
        public void b(Set set) {
            if (!d.this.f4374i.get()) {
                try {
                    d dVar = d.this;
                    IMultiInstanceInvalidationService iMultiInstanceInvalidationService = dVar.f4371f;
                    if (iMultiInstanceInvalidationService != null) {
                        iMultiInstanceInvalidationService.u0(dVar.f4368c, (String[]) set.toArray(new String[0]));
                    }
                } catch (RemoteException e6) {
                    Log.w("ROOM", "Cannot broadcast invalidation", e6);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, String str, androidx.room.c cVar, Executor executor) {
        b bVar = new b();
        this.f4375j = bVar;
        this.f4376k = new c();
        this.f4377l = new RunnableC0056d();
        this.f4378m = new e();
        Context applicationContext = context.getApplicationContext();
        this.f4366a = applicationContext;
        this.f4367b = str;
        this.f4369d = cVar;
        this.f4372g = executor;
        this.f4370e = new f((String[]) cVar.f4343a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), bVar, 1);
    }
}
