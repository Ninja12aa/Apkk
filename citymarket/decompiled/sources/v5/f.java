package v5;

import aa.k;
import android.app.ActivityManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.location.Location;
import android.os.Binder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import com.google.android.gms.common.api.Api;
import u3.g0;
import u3.q;

/* loaded from: classes.dex */
public abstract class f extends Service {

    /* renamed from: e, reason: collision with root package name */
    public static final a f34654e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final String f34655f;

    /* renamed from: a, reason: collision with root package name */
    private boolean f34656a;

    /* renamed from: b, reason: collision with root package name */
    private Handler f34657b;

    /* renamed from: c, reason: collision with root package name */
    private final IBinder f34658c = new b();

    /* renamed from: d, reason: collision with root package name */
    private boolean f34659d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public final class b extends Binder {

        /* renamed from: a, reason: collision with root package name */
        private final f f34660a;

        public b() {
            this.f34660a = f.this;
        }

        public final f a() {
            return this.f34660a;
        }
    }

    static {
        String simpleName = f.class.getSimpleName();
        k.e(simpleName, "LocationUpdatesService::class.java.simpleName");
        f34655f = simpleName;
    }

    private final h4.f c() {
        g0.f34465j.h(f34655f, "LocationRequest is null");
        return h4.f.f28671j.a();
    }

    private final void m() {
        if (this.f34659d) {
            new y3.k(this).a(true);
        }
    }

    protected abstract void a();

    public final boolean d() {
        return this.f34659d;
    }

    public final boolean e(Context context) {
        Object systemService = context != null ? context.getSystemService("activity") : null;
        k.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        for (ActivityManager.RunningServiceInfo runningServiceInfo : ((ActivityManager) systemService).getRunningServices(Api.BaseClientBuilder.API_PRIORITY_OTHER)) {
            if (k.a(getClass().getName(), runningServiceInfo.service.getClassName()) && runningServiceInfo.foreground) {
                return true;
            }
        }
        return false;
    }

    protected final void g(Location location) {
        g0.f34464i.a().onLocationChanged(location);
    }

    public void h() {
        g0.f34465j.v(f34655f, "Removing location updates");
        g.d(false);
        try {
            i();
        } catch (SecurityException e10) {
            g.d(true);
            g0.f34465j.i(f34655f, "Lost location permission. Could not remove updates. " + e10);
        }
    }

    protected abstract void i();

    public void j(h4.f fVar) {
        if (fVar == null) {
            fVar = c();
        }
        g0.f34465j.v(f34655f, "Requesting location updates");
        this.f34659d = fVar.i();
        g.d(true);
        startService(new Intent(getApplicationContext(), getClass()));
        try {
            l(fVar);
        } catch (SecurityException e10) {
            g.d(false);
            g0.f34465j.j(f34655f, "Lost location permission. Could not request updates.", e10);
        }
    }

    protected abstract void l(h4.f fVar);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        g0.f34465j.v(f34655f, "in onBind()");
        m();
        this.f34656a = false;
        return this.f34658c;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        k.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.f34656a = true;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        HandlerThread handlerThread = new HandlerThread(f34655f);
        handlerThread.start();
        this.f34657b = new Handler(handlerThread.getLooper());
        if (g0.f34478w.b()) {
            a();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Handler handler = this.f34657b;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        g0.f34465j.v(f34655f, "in onRebind()");
        m();
        this.f34656a = false;
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        g0.f34465j.v(f34655f, "Service started");
        if (!k.a(intent != null ? Boolean.valueOf(intent.getBooleanExtra("com.genexus.coreexternalobjects.geolocation.tracking.started_from_notification", false)) : null, Boolean.TRUE)) {
            return 2;
        }
        h();
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        q qVar = g0.f34465j;
        String str = f34655f;
        qVar.v(str, "Last client unbound from service");
        if (this.f34656a || !g.c() || !this.f34659d) {
            return true;
        }
        g0.f34465j.v(str, "Starting foreground service");
        startForeground(164252, g0.f34464i.a().y());
        return true;
    }
}
