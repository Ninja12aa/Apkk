package o0;

import E1.r;
import E1.t;
import M1.A;
import M1.C0150w;
import M1.D;
import M1.EnumC0147t;
import M1.InterfaceC0145q;
import M1.T;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.view.View;
import java.util.HashSet;
import org.json.JSONArray;
import q5.InterfaceC1627c;
import t1.J;
import t1.s;
import u1.AbstractC1779n;
import v1.C1828a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o0.b */
/* loaded from: classes.dex */
public final /* synthetic */ class C1492b implements InterfaceC1627c, InterfaceC0145q {

    /* renamed from: H */
    public final /* synthetic */ int f12171H;

    public /* synthetic */ C1492b(int i6) {
        this.f12171H = i6;
    }

    public static /* bridge */ /* synthetic */ DynamicRangeProfiles f(Object obj) {
        return (DynamicRangeProfiles) obj;
    }

    @Override // M1.InterfaceC0145q
    public void d(boolean z3) {
        HashSet hashSet;
        boolean z4 = false;
        switch (this.f12171H) {
            case 11:
                if (z3 && J.c()) {
                    C0150w.a(new B1.a(8), EnumC0147t.CrashReport);
                    C0150w.a(new B1.a(9), EnumC0147t.ErrorReport);
                    C0150w.a(new B1.a(10), EnumC0147t.AnrReport);
                    return;
                }
                return;
            case 12:
                if (z3 && !R1.a.b(AbstractC1779n.class)) {
                    try {
                        D.f1994e.add(new Object());
                        D.d();
                        return;
                    } catch (Throwable th) {
                        R1.a.a(th, AbstractC1779n.class);
                        return;
                    }
                }
                return;
            case 13:
                if (z3) {
                    s.f13006l = true;
                    return;
                }
                return;
            case 14:
                if (z3) {
                    s.f13007m = true;
                    return;
                }
                return;
            case 15:
                if (z3) {
                    s.f13008n = true;
                    return;
                }
                return;
            case 25:
                if (z3 && !R1.a.b(C1828a.class)) {
                    try {
                        try {
                            s.c().execute(new E1.c(18));
                            return;
                        } catch (Exception unused) {
                            s sVar = s.f12996a;
                            return;
                        }
                    } catch (Throwable th2) {
                        R1.a.a(th2, C1828a.class);
                        return;
                    }
                }
                return;
            case 26:
                if (z3) {
                    F1.a aVar = F1.a.f943a;
                    if (!R1.a.b(F1.a.class)) {
                        try {
                            if (!F1.a.f944b) {
                                F1.a aVar2 = F1.a.f943a;
                                if (!R1.a.b(aVar2)) {
                                    try {
                                        A k6 = D.k(s.b(), false);
                                        if (k6 != null) {
                                            JSONArray jSONArray = k6.f1982s;
                                            HashSet hashSet2 = null;
                                            if (!R1.a.b(aVar2)) {
                                                try {
                                                    try {
                                                        hashSet = T.f(jSONArray);
                                                        if (hashSet == null) {
                                                            hashSet = new HashSet();
                                                        }
                                                    } catch (Exception unused2) {
                                                        hashSet = new HashSet();
                                                    }
                                                    hashSet2 = hashSet;
                                                } catch (Throwable th3) {
                                                    R1.a.a(th3, aVar2);
                                                }
                                            }
                                            F1.a.f945c = hashSet2;
                                        }
                                    } catch (Throwable th4) {
                                        R1.a.a(th4, aVar2);
                                    }
                                }
                                F1.a.f944b = !F1.a.f945c.isEmpty();
                                return;
                            }
                            return;
                        } catch (Throwable th5) {
                            R1.a.a(th5, F1.a.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 27:
                if (z3) {
                    t tVar = t.f882a;
                    if (!R1.a.b(t.class)) {
                        try {
                            if (!G1.k.c()) {
                                r.l();
                            } else {
                                t.f886e.set(true);
                                t.d();
                            }
                            return;
                        } catch (Throwable th6) {
                            R1.a.a(th6, t.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 28:
                if (z3) {
                    F1.i iVar = F1.i.f968a;
                    if (!R1.a.b(F1.i.class)) {
                        try {
                            if (!F1.i.f969b) {
                                F1.i iVar2 = F1.i.f968a;
                                if (!R1.a.b(iVar2)) {
                                    try {
                                        A k7 = D.k(s.b(), false);
                                        if (k7 != null) {
                                            iVar2.a(k7.f1981r);
                                        }
                                    } catch (Throwable th7) {
                                        R1.a.a(th7, iVar2);
                                    }
                                }
                                if (F1.i.f970c.isEmpty()) {
                                    if (!F1.i.f971d.isEmpty()) {
                                    }
                                    F1.i.f969b = z4;
                                    return;
                                }
                                z4 = true;
                                F1.i.f969b = z4;
                                return;
                            }
                            return;
                        } catch (Throwable th8) {
                            R1.a.a(th8, F1.i.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (z3) {
                    F1.f fVar = F1.f.f957a;
                    if (!R1.a.b(F1.f.class)) {
                        try {
                            F1.f.f958b = true;
                            F1.f.f957a.a();
                            return;
                        } catch (Throwable th9) {
                            R1.a.a(th9, F1.f.class);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override // q5.InterfaceC1627c
    public boolean e(View view) {
        return view.hasFocus();
    }
}
