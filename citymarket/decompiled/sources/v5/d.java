package v5;

import aa.k;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.s;
import androidx.work.n;
import androidx.work.v;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import i2.w;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import u3.g0;
import u3.o;
import v5.f;
import y3.o1;

/* loaded from: classes.dex */
public abstract class d implements o {

    /* renamed from: i, reason: collision with root package name */
    public static final a f34644i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f34645a;

    /* renamed from: b, reason: collision with root package name */
    private f f34646b;

    /* renamed from: c, reason: collision with root package name */
    private h4.f f34647c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f34648d;

    /* renamed from: e, reason: collision with root package name */
    private h4.c f34649e;

    /* renamed from: f, reason: collision with root package name */
    private Location f34650f;

    /* renamed from: g, reason: collision with root package name */
    private final ExecutorService f34651g;

    /* renamed from: h, reason: collision with root package name */
    private final ServiceConnection f34652h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public static final class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            k.f(componentName, AppMeasurementSdk.ConditionalUserProperty.NAME);
            k.f(iBinder, "binder");
            d.this.f34646b = ((f.b) iBinder).a();
            d.this.f34648d = false;
            h4.f fVar = d.this.f34647c;
            if (fVar != null) {
                d dVar = d.this;
                dVar.C(null, fVar);
                dVar.f34647c = null;
            }
            f fVar2 = d.this.f34646b;
            if (fVar2 == null || !fVar2.d()) {
                return;
            }
            d.this.j().unbindService(this);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            k.f(componentName, AppMeasurementSdk.ConditionalUserProperty.NAME);
            d.this.f34646b = null;
        }
    }

    public d(Context context) {
        k.f(context, "context");
        this.f34645a = context;
        this.f34651g = Executors.newSingleThreadExecutor();
        this.f34652h = new b();
        if (Build.VERSION.SDK_INT >= 26) {
            v5.b.a();
            NotificationChannel a10 = o1.a("channel_locationUpdate", context.getString(w.f29203v0), 3);
            a10.setSound(null, null);
            g0.f34469n.i(a10);
        }
    }

    private final void i() {
        androidx.work.w b10 = ((n.a) new n.a(n()).a("one-time-location")).b();
        k.e(b10, "Builder(getWorkerClass()…Tag)\n            .build()");
        v.g(this.f34645a).c((n) b10);
    }

    private final Intent l() {
        return new Intent(this.f34645a, (Class<?>) m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(d dVar, Location location) {
        k.f(dVar, "this$0");
        h4.c cVar = dVar.f34649e;
        if (cVar != null) {
            cVar.onLocationChanged(location);
        }
    }

    @Override // u3.o
    public boolean A() {
        return this.f34646b != null || this.f34648d;
    }

    @Override // u3.o
    public boolean C(h4.c cVar, h4.f fVar) {
        k.f(fVar, "requestParameters");
        if (cVar != null) {
            this.f34649e = cVar;
        }
        f fVar2 = this.f34646b;
        if (fVar2 != null) {
            if (fVar2 != null) {
                fVar2.j(fVar);
            }
        } else if (this.f34648d) {
            this.f34647c = fVar;
        }
        return A();
    }

    @Override // u3.o
    public Location b() {
        if (this.f34650f == null) {
            i();
        }
        return this.f34650f;
    }

    @Override // u3.o
    public void f() {
        this.f34648d = this.f34645a.bindService(l(), this.f34652h, 1);
    }

    protected final Context j() {
        return this.f34645a;
    }

    @Override // u3.o
    public boolean k() {
        f fVar = this.f34646b;
        if (fVar == null) {
            return true;
        }
        fVar.h();
        try {
            this.f34645a.unbindService(this.f34652h);
        } catch (IllegalArgumentException unused) {
        }
        fVar.stopSelf();
        this.f34646b = null;
        return true;
    }

    protected abstract Class m();

    protected abstract Class n();

    @Override // h4.c
    public void onLocationChanged(final Location location) {
        if (location == null) {
            return;
        }
        g0.f34465j.v("LocationProvider", "New location: " + location);
        this.f34650f = location;
        Intent intent = new Intent("com.genexus.coreexternalobjects.geolocation.tracking.broadcast");
        intent.putExtra("com.genexus.coreexternalobjects.geolocation.tracking.location", location);
        k0.a.b(this.f34645a).d(intent);
        f fVar = this.f34646b;
        if (fVar != null && fVar.e(this.f34645a)) {
            g0.f34469n.b(164252, y());
        }
        this.f34651g.execute(new Runnable() { // from class: v5.c
            @Override // java.lang.Runnable
            public final void run() {
                d.o(d.this, location);
            }
        });
    }

    @Override // u3.o
    public Notification y() {
        l().putExtra("com.genexus.coreexternalobjects.geolocation.tracking.started_from_notification", true);
        s.e eVar = new s.e(this.f34645a, "channel_locationUpdate");
        String a10 = g.a(this.f34645a, this.f34650f);
        k.e(a10, "getLocationText(context, lastKnownLocation)");
        eVar.m(g.b(this.f34645a));
        eVar.l(a10);
        eVar.x(true);
        eVar.C(g0.f34471p.f("gx_notification_default", "drawable"));
        int f10 = g0.f34471p.f("gx_notification_icon", "drawable");
        if (x3.o.b(Integer.valueOf(f10))) {
            eVar.C(f10);
        }
        eVar.F(a10);
        eVar.z(1);
        eVar.J(System.currentTimeMillis());
        if (Build.VERSION.SDK_INT >= 26) {
            eVar.h("channel_locationUpdate");
        }
        Notification b10 = eVar.b();
        k.e(b10, "Builder(context, CHANNEL…NEL_ID)\n        }.build()");
        return b10;
    }
}
