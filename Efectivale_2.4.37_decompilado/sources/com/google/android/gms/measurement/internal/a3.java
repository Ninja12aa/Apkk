package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class a3 {

    /* renamed from: h, reason: collision with root package name */
    private static final Object f8028h = new Object();

    /* renamed from: a, reason: collision with root package name */
    private final String f8029a;

    /* renamed from: b, reason: collision with root package name */
    private final zzdx f8030b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f8031c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f8032d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f8033e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private volatile Object f8034f = null;

    /* renamed from: g, reason: collision with root package name */
    private volatile Object f8035g = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ a3(String str, Object obj, Object obj2, zzdx zzdxVar, y2 y2Var) {
        this.f8029a = str;
        this.f8031c = obj;
        this.f8032d = obj2;
        this.f8030b = zzdxVar;
    }

    public final Object a(Object obj) {
        Object obj2;
        synchronized (this.f8033e) {
        }
        if (obj != null) {
            return obj;
        }
        if (x2.f8820a == null) {
            return this.f8031c;
        }
        synchronized (f8028h) {
            try {
                if (c.a()) {
                    if (this.f8035g == null) {
                        obj2 = this.f8031c;
                    } else {
                        obj2 = this.f8035g;
                    }
                    return obj2;
                }
                try {
                    for (a3 a3Var : b3.b()) {
                        if (!c.a()) {
                            Object obj3 = null;
                            try {
                                zzdx zzdxVar = a3Var.f8030b;
                                if (zzdxVar != null) {
                                    obj3 = zzdxVar.zza();
                                }
                            } catch (IllegalStateException unused) {
                            }
                            synchronized (f8028h) {
                                a3Var.f8035g = obj3;
                            }
                        } else {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                    }
                } catch (SecurityException unused2) {
                }
                zzdx zzdxVar2 = this.f8030b;
                if (zzdxVar2 == null) {
                    return this.f8031c;
                }
                try {
                    return zzdxVar2.zza();
                } catch (IllegalStateException unused3) {
                    return this.f8031c;
                } catch (SecurityException unused4) {
                    return this.f8031c;
                }
            } finally {
            }
        }
    }

    public final String b() {
        return this.f8029a;
    }
}
