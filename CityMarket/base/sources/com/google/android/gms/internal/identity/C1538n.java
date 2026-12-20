package com.google.android.gms.internal.identity;

import N5.InterfaceC0920a;
import N5.f;
import N5.x;
import W5.C1246k;
import W5.K;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.location.LocationRequest;
import p183l7.h;
import p243p5.a;
import p243p5.g;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1538n extends g implements InterfaceC0920a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a.g f17248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f17249l;

    static {
        a.g gVar = new a.g();
        f17248k = gVar;
        f17249l = new a("LocationServices.API", new C1535k(), gVar);
    }

    public C1538n(Activity activity) {
        super(activity, (a<a.d.c>) f17249l, a.d.f34407a, g.a.f34431c);
    }

    public C1538n(Context context) {
        super(context, (a<a.d.c>) f17249l, a.d.f34407a, g.a.f34431c);
    }

    @Override // N5.InterfaceC0920a
    public final K b() {
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.location.s
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                f.a aVar = new f.a();
                ((T) bVar).H(new f(aVar.f5030a, aVar.f5031b, aVar.f5032c, aVar.f5033d), c1246k);
            }
        };
        aVarA.f35178d = 2414;
        return h(0, aVarA.a());
    }

    @Override // N5.InterfaceC0920a
    public final K c(final PendingIntent pendingIntent) {
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.location.r
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                T t10 = (T) bVar;
                a.g gVar = C1538n.f17248k;
                t10.getClass();
                boolean zG = t10.G(x.f5055b);
                PendingIntent pendingIntent2 = pendingIntent;
                if (zG) {
                    ((w0) t10.y()).A(new V(3, null, null, pendingIntent2, null), new G(null, c1246k));
                } else {
                    ((w0) t10.y()).a2(new Z(2, null, null, null, pendingIntent2, new I(null, c1246k), null));
                }
            }
        };
        aVarA.f35178d = 2418;
        return h(1, aVarA.a());
    }

    @Override // N5.InterfaceC0920a
    public final K d(final PendingIntent pendingIntent, final LocationRequest locationRequest) {
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: com.google.android.gms.internal.location.o
            @Override // p259q5.InterfaceC3213q
            public final void b(a.b bVar, C1246k c1246k) {
                T t10 = (T) bVar;
                a.g gVar = C1538n.f17248k;
                t10.getClass();
                boolean zG = t10.G(x.f5055b);
                PendingIntent pendingIntent2 = pendingIntent;
                LocationRequest locationRequest2 = locationRequest;
                if (zG) {
                    ((w0) t10.y()).i1(new V(3, null, null, pendingIntent2, null), locationRequest2, new G(null, c1246k));
                    return;
                }
                w0 w0Var = (w0) t10.y();
                X x10 = new X(locationRequest2, null, false, false, false, false, null, Long.MAX_VALUE);
                I i10 = new I(null, c1246k);
                int iHashCode = pendingIntent2.hashCode();
                w0Var.a2(new Z(1, x10, null, null, pendingIntent2, i10, h.i(new StringBuilder(String.valueOf(iHashCode).length() + 14), "PendingIntent@", iHashCode)));
            }
        };
        aVarA.f35178d = 2417;
        return h(1, aVarA.a());
    }
}
