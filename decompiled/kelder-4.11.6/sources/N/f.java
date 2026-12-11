package N;

import C.l;
import D.C0091l;
import D.F;
import D.Q0;
import D.a1;
import M.n;
import java.util.List;
import java.util.Map;
import u.C1785z;

/* loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2502S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f2503T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Object f2504U;

    /* renamed from: V, reason: collision with root package name */
    public final /* synthetic */ Object f2505V;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Object f2506W;

    /* renamed from: X, reason: collision with root package name */
    public final /* synthetic */ Object f2507X;

    /* renamed from: Y, reason: collision with root package name */
    public final /* synthetic */ Object f2508Y;

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i5) {
        this.f2502S = i5;
        this.f2503T = obj;
        this.f2504U = obj2;
        this.f2505V = obj3;
        this.f2506W = obj4;
        this.f2507X = obj5;
        this.f2508Y = obj6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2502S) {
            case 0:
                ((l) this.f2503T).f((F) this.f2504U, (F) this.f2505V, (n) this.f2506W, (n) this.f2507X, (Map.Entry) this.f2508Y);
                break;
            default:
                C1785z c1785z = (C1785z) this.f2503T;
                String str = (String) this.f2504U;
                Q0 q0 = (Q0) this.f2505V;
                a1 a1Var = (a1) this.f2506W;
                C0091l c0091l = (C0091l) this.f2507X;
                List list = (List) this.f2508Y;
                c1785z.getClass();
                c1785z.t("Use case " + str + " RESET", null);
                c1785z.f12164S.y(str, q0, a1Var, c0091l, list);
                c1785z.p();
                c1785z.D();
                c1785z.K();
                if (c1785z.f12194z0 == 9) {
                    c1785z.B();
                    break;
                }
                break;
        }
    }
}
