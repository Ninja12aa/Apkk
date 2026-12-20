package com.google.android.gms.internal.identity;

import N5.x;
import W5.C1246k;
import p243p5.a;
import p259q5.C3201k;
import p259q5.InterfaceC3213q;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1537m implements InterfaceC3213q, K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1536l f17244a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3201k f17245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17246c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1538n f17247d;

    public C1537m(C1538n c1538n, C3201k c3201k, InterfaceC1536l interfaceC1536l) {
        this.f17247d = c1538n;
        this.f17245b = c3201k;
        this.f17244a = interfaceC1536l;
    }

    @Override // com.google.android.gms.internal.identity.K
    public final synchronized void a(C3201k c3201k) {
        C3201k c3201k2 = this.f17245b;
        if (c3201k2 != c3201k) {
            c3201k2.f35130b = null;
            this.f17245b = c3201k;
        }
    }

    @Override // p259q5.InterfaceC3213q
    public final void b(a.b bVar, C1246k c1246k) {
        C3201k.a aVar;
        boolean z10;
        T t10 = (T) bVar;
        synchronized (this) {
            aVar = this.f17245b.f35130b;
            z10 = this.f17246c;
            this.f17245b.f35130b = null;
        }
        if (aVar == null) {
            c1246k.b(Boolean.FALSE);
            return;
        }
        ((C1543t) this.f17244a).getClass();
        synchronized (t10.f17192H) {
            try {
                O o10 = (O) t10.f17192H.remove(aVar);
                if (o10 == null) {
                    c1246k.b(Boolean.FALSE);
                    return;
                }
                o10.f17187f.zza().f35130b = null;
                if (!z10) {
                    c1246k.b(Boolean.TRUE);
                } else if (t10.G(x.f5055b)) {
                    w0 w0Var = (w0) t10.y();
                    int iIdentityHashCode = System.identityHashCode(o10);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 18);
                    sb2.append("ILocationCallback@");
                    sb2.append(iIdentityHashCode);
                    w0Var.A(new V(2, null, o10, null, sb2.toString()), new G(Boolean.TRUE, c1246k));
                } else {
                    ((w0) t10.y()).a2(new Z(2, null, null, o10, null, new I(Boolean.TRUE, c1246k), null));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.identity.K
    public final synchronized C3201k zza() {
        return this.f17245b;
    }

    @Override // com.google.android.gms.internal.identity.K
    public final void zzc() {
        C3201k.a aVar;
        synchronized (this) {
            this.f17246c = false;
            aVar = this.f17245b.f35130b;
        }
        if (aVar != null) {
            this.f17247d.g(aVar, 2441);
        }
    }
}
