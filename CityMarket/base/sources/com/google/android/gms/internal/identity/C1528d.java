package com.google.android.gms.internal.identity;

import N5.h;
import N5.x;
import W5.C1246k;
import p243p5.a;
import p259q5.C3201k;
import p259q5.C3203l;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1528d extends AbstractC1531g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ h f17226m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1528d(C1532h c1532h, p243p5.h hVar, h hVar2) {
        super(hVar);
        this.f17226m = hVar2;
    }

    @Override // com.google.android.gms.common.api.internal.a
    public final void j(a.b bVar) {
        T t10 = (T) bVar;
        C3201k.a aVarB = C3203l.b(this.f17226m, h.class.getSimpleName());
        C1246k c1246k = new C1246k();
        c1246k.f8920a.addOnCompleteListener(new C1533i(this));
        synchronized (t10.f17191G) {
            try {
                S s10 = (S) t10.f17191G.remove(aVarB);
                if (s10 == null) {
                    c1246k.b(Boolean.FALSE);
                    return;
                }
                s10.f17190f.zza().f35130b = null;
                if (t10.G(x.f5055b)) {
                    w0 w0Var = (w0) t10.y();
                    int iIdentityHashCode = System.identityHashCode(s10);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationListener@");
                    sb2.append(iIdentityHashCode);
                    w0Var.A(new V(1, null, s10, null, sb2.toString()), new G(Boolean.TRUE, c1246k));
                } else {
                    ((w0) t10.y()).a2(new Z(2, null, s10, null, null, new I(Boolean.TRUE, c1246k), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
