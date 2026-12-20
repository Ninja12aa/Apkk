package s5;

import android.location.Location;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import u3.g0;
import u3.q;

/* loaded from: classes.dex */
public final class a implements h4.c {

    /* renamed from: j, reason: collision with root package name */
    public static final C0286a f33825j = new C0286a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f33826a;

    /* renamed from: b, reason: collision with root package name */
    private int f33827b;

    /* renamed from: c, reason: collision with root package name */
    private final l f33828c;

    /* renamed from: d, reason: collision with root package name */
    private long f33829d;

    /* renamed from: e, reason: collision with root package name */
    private final Date f33830e;

    /* renamed from: f, reason: collision with root package name */
    private Location f33831f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f33832g;

    /* renamed from: h, reason: collision with root package name */
    private final TimerTask f33833h;

    /* renamed from: i, reason: collision with root package name */
    private Timer f33834i;

    /* renamed from: s5.a$a, reason: collision with other inner class name */
    public static final class C0286a {
        private C0286a() {
        }

        public /* synthetic */ C0286a(aa.g gVar) {
            this();
        }
    }

    public static final class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - " + a.this.f33827b + " seconds timeout");
            a.this.f33828c.a();
        }
    }

    public a(int i10, int i11, l lVar) {
        aa.k.f(lVar, "callback");
        this.f33826a = i10;
        this.f33827b = i11;
        this.f33828c = lVar;
        this.f33830e = new Date();
        this.f33831f = g0.f34464i.b();
        this.f33832g = true;
        b bVar = new b();
        this.f33833h = bVar;
        Timer timer = new Timer();
        timer.schedule(bVar, (this.f33827b <= 0 ? 30 : r8) * 1000);
        this.f33834i = timer;
        if (this.f33827b <= 0) {
            this.f33827b = 30;
        }
    }

    private final long e(long j10, long j11) {
        return (j11 - j10) / 1000;
    }

    public final void d() {
        this.f33834i.cancel();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    @Override // h4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLocationChanged(Location location) {
        q qVar;
        String str;
        Location location2 = this.f33831f;
        if (location2 != null) {
            this.f33829d = e(location2.getTime(), this.f33830e.getTime());
            g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - getLastKnownLocation 11 " + location2);
        }
        if (location2 == null || ((this.f33826a != 0 && (!location2.hasAccuracy() || location2.getAccuracy() > this.f33826a)) || this.f33829d > 20 || !this.f33832g)) {
            g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - wait one sec to new location to arrive 2");
            if (location != null) {
                if (location2 != null) {
                    if (location2.getTime() == location.getTime()) {
                        this.f33832g = false;
                        qVar = g0.f34465j;
                        str = "getLocationGeoLocationInfo - obtain new location 3a same time ";
                    } else {
                        this.f33832g = true;
                        qVar = g0.f34465j;
                        str = "getLocationGeoLocationInfo - obtain new location 3b different time ";
                    }
                    qVar.h("LocationServices", str);
                } else {
                    location2 = null;
                }
                g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - obtain new location 3 " + location);
                this.f33829d = e(location.getTime(), location2 != null ? location2.getTime() : this.f33830e.getTime());
                if (location != null) {
                    g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - Location: " + location);
                    if (this.f33832g) {
                        this.f33828c.b(location);
                        return;
                    }
                }
                if (e(this.f33830e.getTime(), new Date().getTime()) <= this.f33827b) {
                    g0.f34465j.h("LocationServices", "getLocationGeoLocationInfo - break for timeout location 4 ");
                    this.f33828c.a();
                    return;
                }
                return;
            }
        }
        location = location2;
        if (location != null) {
        }
        if (e(this.f33830e.getTime(), new Date().getTime()) <= this.f33827b) {
        }
    }
}
