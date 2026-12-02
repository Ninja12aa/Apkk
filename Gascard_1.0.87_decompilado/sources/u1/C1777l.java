package u1;

import M1.A;
import M1.D;
import M1.H;
import M1.InterfaceC0145q;
import M1.T;
import O2.H7;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import o4.C1501b;
import org.json.JSONException;
import q.InterfaceC1555a;
import t1.C1693A;
import t1.E;
import t1.F;
import z1.C1940b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1777l implements InterfaceC0145q, w3.d, w3.c, InterfaceC1555a {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f13462H;

    public /* synthetic */ C1777l(int i6) {
        this.f13462H = i6;
    }

    @Override // w3.d
    public List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // q.InterfaceC1555a
    public Object apply(Object obj) {
        return null;
    }

    @Override // M1.InterfaceC0145q
    public void d(boolean z3) {
        HashSet f2;
        int i6 = 0;
        switch (this.f13462H) {
            case 0:
                if (z3 && !R1.a.b(F1.d.class)) {
                    try {
                        F1.d dVar = F1.d.f952a;
                        if (!R1.a.b(dVar)) {
                            try {
                                A k6 = D.k(t1.s.b(), false);
                                if (k6 != null) {
                                    F1.d.f954c = k6.f1977n;
                                }
                            } catch (Throwable th) {
                                R1.a.a(th, dVar);
                            }
                        }
                        if (F1.d.f954c != null) {
                            F1.d.f953b = true;
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        R1.a.a(th2, F1.d.class);
                        return;
                    }
                }
                return;
            case 1:
                if (z3) {
                    F1.b bVar = F1.b.f946a;
                    if (!R1.a.b(F1.b.class)) {
                        try {
                            F1.b bVar2 = F1.b.f946a;
                            if (!R1.a.b(bVar2)) {
                                try {
                                    A k7 = D.k(t1.s.b(), false);
                                    if (k7 != null && (f2 = T.f(k7.f1978o)) != null) {
                                        F1.b.f948c = f2;
                                    }
                                } catch (Throwable th3) {
                                    R1.a.a(th3, bVar2);
                                }
                            }
                            HashSet hashSet = F1.b.f948c;
                            if (hashSet != null && !hashSet.isEmpty()) {
                                F1.b.f947b = true;
                                return;
                            }
                            return;
                        } catch (Throwable th4) {
                            R1.a.a(th4, F1.b.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 2:
                if (z3) {
                    F1.g gVar = F1.g.f961a;
                    if (!R1.a.b(F1.g.class)) {
                        try {
                            F1.g.f961a.a();
                            if (!F1.g.f963c.isEmpty()) {
                                F1.g.f962b = true;
                                return;
                            }
                            return;
                        } catch (Throwable th5) {
                            R1.a.a(th5, F1.g.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 3:
                if (z3) {
                    F1.h hVar = F1.h.f964a;
                    if (!R1.a.b(F1.h.class)) {
                        try {
                            F1.h.f964a.a();
                            if (F1.h.f966c.isEmpty() && F1.h.f967d.isEmpty()) {
                                F1.h.f965b = false;
                            } else {
                                F1.h.f965b = true;
                            }
                            return;
                        } catch (Throwable th6) {
                            R1.a.a(th6, F1.h.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                if (z3) {
                    try {
                        C1693A c1693a = new C1693A(null, t1.s.b().concat("/cloudbridge_settings"), null, E.GET, new w1.e(i6));
                        C1501b c1501b = H.f1999d;
                        C1501b.t(F.APP_EVENTS, "w1.f", " \n\nCreating Graph Request: \n=============\n%s\n\n ", c1693a);
                        c1693a.d();
                        return;
                    } catch (JSONException e5) {
                        C1501b c1501b2 = H.f1999d;
                        C1501b.t(F.APP_EVENTS, "w1.f", " \n\nGraph Request Exception: \n=============\n%s\n\n ", H7.b(e5));
                        return;
                    }
                }
                return;
            case 5:
                if (z3) {
                    B1.e eVar = B1.e.f655a;
                    if (!R1.a.b(B1.e.class)) {
                        try {
                            B1.e.f657c = true;
                            B1.e.f658d = new A1.a(t1.s.a());
                            B1.e.f659e = "https://www." + t1.s.f13011q + "/privacy_sandbox/mobile/register/trigger";
                            return;
                        } catch (Throwable th7) {
                            R1.a.a(th7, B1.e.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                if (z3) {
                    C1.a.a();
                    return;
                }
                return;
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                if (z3) {
                    AtomicBoolean atomicBoolean = D1.b.f740a;
                    if (!R1.a.b(D1.b.class)) {
                        try {
                            D1.b.f740a.set(true);
                            return;
                        } catch (Throwable th8) {
                            R1.a.a(th8, D1.b.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 8:
                if (z3) {
                    J1.b bVar3 = J1.b.f1563a;
                    if (!R1.a.b(J1.b.class)) {
                        try {
                            J1.b.f1564b = true;
                            J1.b.f1563a.b();
                            return;
                        } catch (Throwable th9) {
                            R1.a.a(th9, J1.b.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                if (z3) {
                    H1.g gVar2 = H1.g.f1409a;
                    if (!R1.a.b(H1.g.class)) {
                        try {
                            try {
                                t1.s.c().execute(new E1.c(4));
                                return;
                            } catch (Exception unused) {
                                return;
                            }
                        } catch (Throwable th10) {
                            R1.a.a(th10, H1.g.class);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (z3) {
                    C1940b c1940b = C1940b.f14209a;
                    if (!R1.a.b(C1940b.class)) {
                        try {
                            C1940b.f14210b = true;
                            C1940b.f14209a.a();
                            return;
                        } catch (Throwable th11) {
                            R1.a.a(th11, C1940b.class);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override // w3.c
    public Object j(l3.q qVar) {
        switch (this.f13462H) {
            case 22:
                return (ScheduledExecutorService) ExecutorsRegistrar.f7079a.get();
            case 23:
                return (ScheduledExecutorService) ExecutorsRegistrar.f7081c.get();
            case 24:
                return (ScheduledExecutorService) ExecutorsRegistrar.f7080b.get();
            case 25:
                w3.m mVar = ExecutorsRegistrar.f7079a;
                return x3.k.INSTANCE;
            case 26:
            default:
                return TransportRegistrar.a(qVar);
            case 27:
                return TransportRegistrar.c(qVar);
            case 28:
                return TransportRegistrar.b(qVar);
        }
    }
}
