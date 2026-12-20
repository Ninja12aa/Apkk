package androidx.room;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.room.b;
import androidx.room.c;
import androidx.room.e;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
class f {

    /* renamed from: a, reason: collision with root package name */
    final Context f4499a;

    /* renamed from: b, reason: collision with root package name */
    final String f4500b;

    /* renamed from: c, reason: collision with root package name */
    int f4501c;

    /* renamed from: d, reason: collision with root package name */
    final androidx.room.e f4502d;

    /* renamed from: e, reason: collision with root package name */
    final e.c f4503e;

    /* renamed from: f, reason: collision with root package name */
    androidx.room.c f4504f;

    /* renamed from: g, reason: collision with root package name */
    final Executor f4505g;

    /* renamed from: h, reason: collision with root package name */
    final androidx.room.b f4506h = new a();

    /* renamed from: i, reason: collision with root package name */
    final AtomicBoolean f4507i = new AtomicBoolean(false);

    /* renamed from: j, reason: collision with root package name */
    final ServiceConnection f4508j;

    /* renamed from: k, reason: collision with root package name */
    final Runnable f4509k;

    /* renamed from: l, reason: collision with root package name */
    final Runnable f4510l;

    /* renamed from: m, reason: collision with root package name */
    private final Runnable f4511m;

    class a extends b.a {

        /* renamed from: androidx.room.f$a$a, reason: collision with other inner class name */
        class RunnableC0074a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String[] f4513a;

            RunnableC0074a(String[] strArr) {
                this.f4513a = strArr;
            }

            @Override // java.lang.Runnable
            public void run() {
                f.this.f4502d.e(this.f4513a);
            }
        }

        a() {
        }

        @Override // androidx.room.b
        public void a(String[] strArr) {
            f.this.f4505g.execute(new RunnableC0074a(strArr));
        }
    }

    class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            f.this.f4504f = c.a.p(iBinder);
            f fVar = f.this;
            fVar.f4505g.execute(fVar.f4509k);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            f fVar = f.this;
            fVar.f4505g.execute(fVar.f4510l);
            f.this.f4504f = null;
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f4504f;
                if (cVar != null) {
                    fVar.f4501c = cVar.b(fVar.f4506h, fVar.f4500b);
                    f fVar2 = f.this;
                    fVar2.f4502d.a(fVar2.f4503e);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
            }
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f4502d.g(fVar.f4503e);
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            f fVar = f.this;
            fVar.f4502d.g(fVar.f4503e);
            try {
                f fVar2 = f.this;
                androidx.room.c cVar = fVar2.f4504f;
                if (cVar != null) {
                    cVar.n(fVar2.f4506h, fVar2.f4501c);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot unregister multi-instance invalidation callback", e10);
            }
            f fVar3 = f.this;
            fVar3.f4499a.unbindService(fVar3.f4508j);
        }
    }

    /* renamed from: androidx.room.f$f, reason: collision with other inner class name */
    class C0075f extends e.c {
        C0075f(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.e.c
        boolean a() {
            return true;
        }

        @Override // androidx.room.e.c
        public void b(Set set) {
            if (f.this.f4507i.get()) {
                return;
            }
            try {
                f fVar = f.this;
                androidx.room.c cVar = fVar.f4504f;
                if (cVar != null) {
                    cVar.j(fVar.f4501c, (String[]) set.toArray(new String[0]));
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    f(Context context, String str, androidx.room.e eVar, Executor executor) {
        b bVar = new b();
        this.f4508j = bVar;
        this.f4509k = new c();
        this.f4510l = new d();
        this.f4511m = new e();
        Context applicationContext = context.getApplicationContext();
        this.f4499a = applicationContext;
        this.f4500b = str;
        this.f4502d = eVar;
        this.f4505g = executor;
        this.f4503e = new C0075f((String[]) eVar.f4476a.keySet().toArray(new String[0]));
        applicationContext.bindService(new Intent(applicationContext, (Class<?>) MultiInstanceInvalidationService.class), bVar, 1);
    }
}
