package com.usdk.android;

import android.content.Context;
import android.location.Location;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.Settings;
import com.google.android.gms.internal.identity.C1527c;
import com.google.android.gms.internal.identity.C1528d;
import com.google.android.gms.internal.identity.C1532h;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import p227o5.C3128e;
import p227o5.C3129f;
import p259q5.C3203l;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.usdk.android.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2662i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C2662i f26206e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2663j f26207a = new C2663j(C2662i.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f26208b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Location f26209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f26210d;

    /* JADX INFO: renamed from: com.usdk.android.i$a */
    public class a implements N5.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p243p5.h f26211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f26212b;

        public a(p243p5.h hVar, Object obj) {
            this.f26211a = hVar;
            this.f26212b = obj;
        }

        @Override // N5.h
        public final void onLocationChanged(Location location) {
            C2662i.this.f26207a.a("Successfully get location");
            C2662i c2662i = C2662i.this;
            c2662i.f26209c = location;
            c2662i.f26210d = System.currentTimeMillis();
            C1532h c1532h = N5.i.f5035b;
            p243p5.h hVar = this.f26211a;
            c1532h.getClass();
            hVar.d(new C1528d(c1532h, hVar, this));
            this.f26211a.disconnect();
            synchronized (this.f26212b) {
                this.f26212b.notifyAll();
            }
        }
    }

    private C2662i() {
    }

    public static C2662i a() {
        if (f26206e == null) {
            f26206e = new C2662i();
        }
        return f26206e;
    }

    public final void b(Context context) {
        int i10;
        try {
            i10 = Settings.Secure.getInt(context.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i10 = 0;
        }
        if (!(i10 != 0)) {
            this.f26209c = null;
            this.f26210d = 0L;
            return;
        }
        if (TimeUnit.MINUTES.toMillis(2L) < System.currentTimeMillis() - this.f26210d && C3128e.f33900e.c(context, C3129f.f33902a) == 0 && context.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 && this.f26208b.compareAndSet(false, true)) {
            try {
                this.f26209c = null;
                p5.h.a aVar = new p5.h.a(context);
                aVar.a(N5.i.f5034a);
                p259q5.T tB = aVar.b();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                if (tB.h(timeUnit).v()) {
                    LocationRequest locationRequestT = LocationRequest.t();
                    locationRequestT.y(100L);
                    locationRequestT.x(100L);
                    K6.C.f(100);
                    locationRequestT.f19387a = 100;
                    Object obj = new Object();
                    HandlerThread handlerThread = new HandlerThread("Thread for updating location");
                    handlerThread.start();
                    C1532h c1532h = N5.i.f5035b;
                    a aVar2 = new a(tB, obj);
                    Looper looper = handlerThread.getLooper();
                    c1532h.getClass();
                    if (looper == null) {
                        looper = Looper.myLooper();
                        C3247p.i(looper, "invalid null looper");
                    }
                    tB.d(new C1527c(c1532h, tB, C3203l.a(looper, aVar2, N5.h.class.getSimpleName()), locationRequestT));
                    try {
                        synchronized (obj) {
                            try {
                                obj.wait(timeUnit.toMillis(10L));
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (InterruptedException e10) {
                        this.f26207a.b("Can not get location", e10);
                    }
                } else {
                    this.f26207a.a("GoogleApiClient can not connect");
                }
            } finally {
                this.f26208b.set(false);
            }
        }
    }
}
