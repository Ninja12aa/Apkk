package com.google.android.gms.internal.identity;

import N5.x;
import W5.C1246k;
import com.google.android.gms.location.LocationRequest;
import java.util.Objects;
import p243p5.a;
import p243p5.h;
import p259q5.C3201k;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1527c extends AbstractC1531g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C3201k f17224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ LocationRequest f17225n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1527c(C1532h c1532h, h hVar, C3201k c3201k, LocationRequest locationRequest) {
        super(hVar);
        this.f17224m = c3201k;
        this.f17225n = locationRequest;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final void j(a.b bVar) {
        S s10;
        T t10 = (T) bVar;
        C1529e c1529e = new C1529e(this.f17224m);
        LocationRequest locationRequest = this.f17225n;
        C1246k c1246k = new C1246k();
        c1246k.f8920a.addOnCompleteListener(new C1533i(this));
        t10.getClass();
        C3201k c3201kZza = c1529e.zza();
        C3201k.a aVar = c3201kZza.f35130b;
        Objects.requireNonNull(aVar);
        boolean zG = t10.G(x.f5055b);
        synchronized (t10.f17191G) {
            try {
                S s11 = (S) t10.f17191G.get(aVar);
                if (s11 == null || zG) {
                    S s12 = new S(c1529e);
                    t10.f17191G.put(aVar, s12);
                    s10 = s12;
                } else {
                    s11.f17190f.a(c3201kZza);
                    s10 = s11;
                    s11 = null;
                }
                if (zG) {
                    ((w0) t10.y()).i1(new V(1, s11 == null ? null : s11, s10, null, aVar.a()), locationRequest, new G(null, c1246k));
                } else {
                    ((w0) t10.y()).a2(new Z(1, new X(locationRequest, null, false, false, false, false, null, Long.MAX_VALUE), s10, null, null, new J(c1246k, s10), aVar.a()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
