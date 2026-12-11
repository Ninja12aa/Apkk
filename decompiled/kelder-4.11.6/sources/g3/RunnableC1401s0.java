package g3;

import com.google.android.gms.internal.measurement.C0797c4;
import java.util.Objects;

/* renamed from: g3.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1401s0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f9757S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ V1 f9758T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ BinderC1413w0 f9759U;

    public RunnableC1401s0(BinderC1413w0 binderC1413w0, V1 v1, int i5) {
        this.f9757S = i5;
        switch (i5) {
            case 1:
                this.f9758T = v1;
                Objects.requireNonNull(binderC1413w0);
                this.f9759U = binderC1413w0;
                break;
            case 2:
                this.f9758T = v1;
                Objects.requireNonNull(binderC1413w0);
                this.f9759U = binderC1413w0;
                break;
            case 3:
                this.f9759U = binderC1413w0;
                this.f9758T = v1;
                break;
            default:
                this.f9758T = v1;
                Objects.requireNonNull(binderC1413w0);
                this.f9759U = binderC1413w0;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9757S) {
            case 0:
                BinderC1413w0 binderC1413w0 = this.f9759U;
                binderC1413w0.f9794c.V();
                N1 n12 = binderC1413w0.f9794c;
                n12.k().C();
                n12.l0();
                V1 v1 = this.f9758T;
                F2.C.h(v1);
                String str = v1.f9349S;
                F2.C.e(str);
                int i5 = 0;
                if (n12.e0().N(null, G.f9165y0)) {
                    ((L2.c) n12.o()).getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    int L5 = n12.e0().L(null, G.f9132h0);
                    n12.e0();
                    long longValue = currentTimeMillis - ((Long) G.f9122e.a(null)).longValue();
                    while (i5 < L5 && n12.I(longValue, null)) {
                        i5++;
                    }
                } else {
                    n12.e0();
                    long intValue = ((Integer) G.f9141l.a(null)).intValue();
                    while (i5 < intValue && n12.I(0L, str)) {
                        i5++;
                    }
                }
                if (n12.e0().N(null, G.f9167z0)) {
                    n12.k().C();
                    n12.H();
                }
                int c6 = android.support.v4.media.session.a.c(v1.f9376w0);
                I1 i12 = n12.f9227b0;
                i12.C();
                if (c6 == 2 && !I1.F(str)) {
                    C1378k0 c1378k0 = i12.f9019T.f9218S;
                    N1.T(c1378k0);
                    C0797c4 O5 = c1378k0.O(str);
                    if (O5 != null && O5.H() && !O5.I().u().isEmpty()) {
                        n12.f().f9403f0.b(str, "[sgtm] Going background, trigger client side upload. appId");
                        ((L2.c) n12.o()).getClass();
                        n12.r(System.currentTimeMillis(), str);
                        break;
                    }
                }
                break;
            case 1:
                BinderC1413w0 binderC1413w02 = this.f9759U;
                binderC1413w02.f9794c.V();
                N1 n13 = binderC1413w02.f9794c;
                n13.k().C();
                n13.l0();
                V1 v12 = this.f9758T;
                F2.C.e(v12.f9349S);
                n13.c0(v12);
                break;
            case 2:
                BinderC1413w0 binderC1413w03 = this.f9759U;
                binderC1413w03.f9794c.V();
                N1 n14 = binderC1413w03.f9794c;
                n14.k().C();
                n14.l0();
                V1 v13 = this.f9758T;
                F2.C.e(v13.f9349S);
                n14.m0(v13);
                n14.n0(v13);
                break;
            default:
                N1 n15 = this.f9759U.f9794c;
                n15.V();
                n15.m0(this.f9758T);
                break;
        }
    }
}
