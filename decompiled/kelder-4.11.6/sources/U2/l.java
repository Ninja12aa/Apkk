package U2;

import F2.AbstractC0133i;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import h0.C1439j;
import k3.C1498k;
import u.o0;

/* loaded from: classes.dex */
public final class l extends AbstractC0133i {

    /* renamed from: A, reason: collision with root package name */
    public final C1439j f3154A;

    /* renamed from: B, reason: collision with root package name */
    public final C1439j f3155B;

    /* renamed from: C, reason: collision with root package name */
    public final C1439j f3156C;

    public l(Context context, Looper looper, o0 o0Var, E2.n nVar, E2.n nVar2) {
        super(context, looper, 23, o0Var, nVar, nVar2);
        this.f3154A = new C1439j(0);
        this.f3155B = new C1439j(0);
        this.f3156C = new C1439j(0);
    }

    @Override // F2.AbstractC0129e, D2.c
    public final int a() {
        return 11717000;
    }

    @Override // F2.AbstractC0129e
    public final IInterface d(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return queryLocalInterface instanceof D ? (D) queryLocalInterface : new D(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 2);
    }

    @Override // F2.AbstractC0129e
    public final C2.d[] h() {
        return b3.m.f6384a;
    }

    @Override // F2.AbstractC0129e
    public final String o() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // F2.AbstractC0129e
    public final String p() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // F2.AbstractC0129e
    public final void t() {
        System.currentTimeMillis();
        synchronized (this.f3154A) {
            this.f3154A.clear();
        }
        synchronized (this.f3155B) {
            this.f3155B.clear();
        }
        synchronized (this.f3156C) {
            this.f3156C.clear();
        }
    }

    @Override // F2.AbstractC0129e
    public final boolean u() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:19:0x003d, B:23:0x004a, B:25:0x0061, B:28:0x0072, B:29:0x00cb, B:34:0x0094, B:35:0x0052), top: B:18:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0094 A[Catch: all -> 0x0092, TryCatch #0 {all -> 0x0092, blocks: (B:19:0x003d, B:23:0x004a, B:25:0x0061, B:28:0x0072, B:29:0x00cb, B:34:0x0094, B:35:0x0052), top: B:18:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(U2.j r19, com.google.android.gms.location.LocationRequest r20, k3.C1498k r21) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.l.x(U2.j, com.google.android.gms.location.LocationRequest, k3.k):void");
    }

    public final void y(E2.g gVar, boolean z2, C1498k c1498k) {
        synchronized (this.f3155B) {
            try {
                k kVar = (k) this.f3155B.remove(gVar);
                if (kVar == null) {
                    c1498k.b(Boolean.FALSE);
                    return;
                }
                C2.d dVar = null;
                kVar.f3153d.zza().f831b = null;
                if (z2) {
                    C2.d[] i5 = i();
                    if (i5 != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5.length) {
                                break;
                            }
                            C2.d dVar2 = i5[i6];
                            if ("location_updates_with_callback".equals(dVar2.f814S)) {
                                dVar = dVar2;
                                break;
                            }
                            i6++;
                        }
                        if (dVar != null && dVar.a() >= 1) {
                            D d4 = (D) n();
                            int identityHashCode = System.identityHashCode(kVar);
                            StringBuilder sb = new StringBuilder(String.valueOf(identityHashCode).length() + 18);
                            sb.append("ILocationCallback@");
                            sb.append(identityHashCode);
                            o oVar = new o(2, null, kVar, null, sb.toString());
                            h hVar = new h(Boolean.TRUE, c1498k);
                            Parcel K5 = d4.K();
                            AbstractC0183c.b(K5, oVar);
                            K5.writeStrongBinder(hVar);
                            d4.M(K5, 89);
                        }
                    }
                    D d6 = (D) n();
                    q qVar = new q(2, null, null, kVar, null, new i(c1498k), null);
                    Parcel K6 = d6.K();
                    AbstractC0183c.b(K6, qVar);
                    d6.M(K6, 59);
                } else {
                    c1498k.b(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
