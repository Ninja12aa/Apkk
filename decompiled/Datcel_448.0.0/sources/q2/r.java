package q2;

import J2.C0091s;
import J2.C0094v;
import J2.C0097y;
import J2.EnumC0090q;
import J2.InterfaceC0089p;
import J2.N;
import android.os.Message;
import android.util.Log;
import android.webkit.WebChromeClient;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import com.google.firebase.datatransport.TransportRegistrar;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.json.JSONArray;
import org.json.JSONException;
import r2.AbstractC1198l;
import r2.C1197k;
import s2.C1233a;
import u7.C1311a;
import w2.C1414b;
import x2.C1438a;
import y2.C1537b;
import z2.C1553b;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements InterfaceC0089p, Z4.c, o1.g, w4.d, a1.t, Z6.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15564a;

    public /* synthetic */ r(int i9) {
        this.f15564a = i9;
    }

    @Override // w4.d
    public Object apply(Object obj) {
        return (u1.p) obj;
    }

    @Override // o1.g
    public boolean b(int i9, int i10, int i11, int i12, int i13) {
        if (i10 == 67 && i11 == 79 && i12 == 77 && (i13 == 77 || i9 == 2)) {
            return true;
        }
        if (i10 == 77 && i11 == 76 && i12 == 76) {
            return i13 == 84 || i9 == 2;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // J2.InterfaceC0089p
    public void c(boolean z8) {
        HashSet hashSet;
        HashSet f9;
        boolean z9 = false;
        Object[] objArr = 0;
        switch (this.f15564a) {
            case 0:
                if (z8 && I.c()) {
                    C0091s.a(new D4.B(18), EnumC0090q.CrashReport);
                    C0091s.a(new D4.B(19), EnumC0090q.ErrorReport);
                    C0091s.a(new D4.B(20), EnumC0090q.AnrReport);
                    break;
                }
                break;
            case 1:
                if (z8 && !O2.a.b(AbstractC1198l.class)) {
                    try {
                        C0097y.f3659e.add(new C1197k());
                        C0097y.d();
                        break;
                    } catch (Throwable th) {
                        O2.a.a(th, AbstractC1198l.class);
                        return;
                    }
                }
                break;
            case 2:
                if (z8) {
                    s.l = true;
                    break;
                }
                break;
            case 3:
                if (z8) {
                    s.m = true;
                    break;
                }
                break;
            case 4:
                if (z8) {
                    s.f15576n = true;
                    break;
                }
                break;
            case 5:
                if (z8 && !O2.a.b(C1233a.class)) {
                    try {
                        try {
                            s.c().execute(new B2.c(17));
                            break;
                        } catch (Exception unused) {
                            s sVar = s.f15565a;
                            return;
                        }
                    } catch (Throwable th2) {
                        O2.a.a(th2, C1233a.class);
                        return;
                    }
                }
                break;
            case 6:
                if (z8) {
                    C2.a aVar = C2.a.f1051a;
                    if (!O2.a.b(C2.a.class)) {
                        try {
                            if (!C2.a.f1052b) {
                                C2.a aVar2 = C2.a.f1051a;
                                if (!O2.a.b(aVar2)) {
                                    try {
                                        C0094v k2 = C0097y.k(s.b(), false);
                                        if (k2 != null) {
                                            JSONArray jSONArray = k2.f3642s;
                                            HashSet hashSet2 = null;
                                            if (!O2.a.b(aVar2)) {
                                                try {
                                                    try {
                                                        hashSet = N.f(jSONArray);
                                                        if (hashSet == null) {
                                                            hashSet = new HashSet();
                                                        }
                                                    } catch (Exception unused2) {
                                                        hashSet = new HashSet();
                                                    }
                                                    hashSet2 = hashSet;
                                                } catch (Throwable th3) {
                                                    O2.a.a(th3, aVar2);
                                                }
                                            }
                                            C2.a.f1053c = hashSet2;
                                        }
                                    } catch (Throwable th4) {
                                        O2.a.a(th4, aVar2);
                                    }
                                }
                                C2.a.f1052b = !C2.a.f1053c.isEmpty();
                                break;
                            } else {
                                break;
                            }
                        } catch (Throwable th5) {
                            O2.a.a(th5, C2.a.class);
                            return;
                        }
                    }
                }
                break;
            case 7:
                if (z8) {
                    B2.t tVar = B2.t.f405a;
                    if (!O2.a.b(B2.t.class)) {
                        try {
                            if (D2.k.c()) {
                                B2.t.f409e.set(true);
                                B2.t.d();
                            } else {
                                B2.s.l();
                            }
                            break;
                        } catch (Throwable th6) {
                            O2.a.a(th6, B2.t.class);
                            return;
                        }
                    }
                }
                break;
            case 8:
                if (z8) {
                    C2.i iVar = C2.i.f1076a;
                    if (!O2.a.b(C2.i.class)) {
                        try {
                            if (C2.i.f1077b) {
                                break;
                            } else {
                                C2.i iVar2 = C2.i.f1076a;
                                if (!O2.a.b(iVar2)) {
                                    try {
                                        C0094v k8 = C0097y.k(s.b(), false);
                                        if (k8 != null) {
                                            iVar2.a(k8.f3641r);
                                        }
                                    } catch (Throwable th7) {
                                        O2.a.a(th7, iVar2);
                                    }
                                }
                                if (C2.i.f1078c.isEmpty()) {
                                    if (!C2.i.f1079d.isEmpty()) {
                                    }
                                    C2.i.f1077b = z9;
                                    break;
                                }
                                z9 = true;
                                C2.i.f1077b = z9;
                            }
                        } catch (Throwable th8) {
                            O2.a.a(th8, C2.i.class);
                            return;
                        }
                    }
                }
                break;
            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                if (z8) {
                    C2.f fVar = C2.f.f1065a;
                    if (!O2.a.b(C2.f.class)) {
                        try {
                            C2.f.f1066b = true;
                            C2.f.f1065a.a();
                            break;
                        } catch (Throwable th9) {
                            O2.a.a(th9, C2.f.class);
                            return;
                        }
                    }
                }
                break;
            case 10:
                if (z8 && !O2.a.b(C2.d.class)) {
                    try {
                        C2.d dVar = C2.d.f1060a;
                        if (!O2.a.b(dVar)) {
                            try {
                                C0094v k9 = C0097y.k(s.b(), false);
                                if (k9 != null) {
                                    C2.d.f1062c = k9.f3637n;
                                }
                            } catch (Throwable th10) {
                                O2.a.a(th10, dVar);
                            }
                        }
                        if (C2.d.f1062c != null) {
                            C2.d.f1061b = true;
                            break;
                        }
                    } catch (Throwable th11) {
                        O2.a.a(th11, C2.d.class);
                        return;
                    }
                }
                break;
            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                if (z8) {
                    C2.b bVar = C2.b.f1054a;
                    if (!O2.a.b(C2.b.class)) {
                        try {
                            C2.b bVar2 = C2.b.f1054a;
                            if (!O2.a.b(bVar2)) {
                                try {
                                    C0094v k10 = C0097y.k(s.b(), false);
                                    if (k10 != null && (f9 = N.f(k10.f3638o)) != null) {
                                        C2.b.f1056c = f9;
                                    }
                                } catch (Throwable th12) {
                                    O2.a.a(th12, bVar2);
                                }
                            }
                            HashSet hashSet3 = C2.b.f1056c;
                            if (hashSet3 != null && !hashSet3.isEmpty()) {
                                C2.b.f1055b = true;
                                break;
                            }
                        } catch (Throwable th13) {
                            O2.a.a(th13, C2.b.class);
                            return;
                        }
                    }
                }
                break;
            case 12:
                if (z8) {
                    C2.g gVar = C2.g.f1069a;
                    if (!O2.a.b(C2.g.class)) {
                        try {
                            C2.g.f1069a.a();
                            if (!C2.g.f1071c.isEmpty()) {
                                C2.g.f1070b = true;
                                break;
                            }
                        } catch (Throwable th14) {
                            O2.a.a(th14, C2.g.class);
                            return;
                        }
                    }
                }
                break;
            case 13:
                if (z8) {
                    C2.h hVar = C2.h.f1072a;
                    if (!O2.a.b(C2.h.class)) {
                        try {
                            C2.h.f1072a.a();
                            if (C2.h.f1074c.isEmpty() && C2.h.f1075d.isEmpty()) {
                                C2.h.f1073b = false;
                            } else {
                                C2.h.f1073b = true;
                            }
                            break;
                        } catch (Throwable th15) {
                            O2.a.a(th15, C2.h.class);
                            return;
                        }
                    }
                }
                break;
            case 14:
                if (z8) {
                    E e9 = E.f15452c;
                    try {
                        z zVar = new z(null, s.b().concat("/cloudbridge_settings"), null, D.f15447a, new t2.b(objArr == true ? 1 : 0));
                        i4.e eVar = J2.B.f3472c;
                        i4.e.m(e9, "t2.c", " \n\nCreating Graph Request: \n=============\n%s\n\n ", zVar);
                        zVar.d();
                        break;
                    } catch (JSONException e10) {
                        i4.e eVar2 = J2.B.f3472c;
                        i4.e.m(e9, "t2.c", " \n\nGraph Request Exception: \n=============\n%s\n\n ", android.support.v4.media.session.b.z(e10));
                        return;
                    }
                }
                break;
            case 15:
                if (z8) {
                    C1537b c1537b = C1537b.f17826a;
                    if (!O2.a.b(C1537b.class)) {
                        try {
                            C1537b.f17828c = true;
                            C1537b.f17829d = new C1438a(s.a());
                            C1537b.f17830e = "https://www." + s.f15579q + "/privacy_sandbox/mobile/register/trigger";
                            break;
                        } catch (Throwable th16) {
                            O2.a.a(th16, C1537b.class);
                            return;
                        }
                    }
                }
                break;
            case 16:
                if (z8) {
                    C1553b.a();
                    break;
                }
                break;
            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                if (z8) {
                    AtomicBoolean atomicBoolean = A2.b.f107a;
                    if (!O2.a.b(A2.b.class)) {
                        try {
                            A2.b.f107a.set(true);
                            break;
                        } catch (Throwable th17) {
                            O2.a.a(th17, A2.b.class);
                            return;
                        }
                    }
                }
                break;
            case 18:
                if (z8) {
                    G2.b bVar3 = G2.b.f2429a;
                    if (!O2.a.b(G2.b.class)) {
                        try {
                            G2.b.f2430b = true;
                            G2.b.f2429a.b();
                            break;
                        } catch (Throwable th18) {
                            O2.a.a(th18, G2.b.class);
                            return;
                        }
                    }
                }
                break;
            case 19:
                if (z8) {
                    E2.d dVar2 = E2.d.f2045a;
                    if (!O2.a.b(E2.d.class)) {
                        try {
                            N.L(new B2.c(4));
                            break;
                        } catch (Throwable th19) {
                            O2.a.a(th19, E2.d.class);
                            return;
                        }
                    }
                }
                break;
            default:
                if (z8) {
                    C1414b c1414b = C1414b.f17286a;
                    if (!O2.a.b(C1414b.class)) {
                        try {
                            C1414b.f17287b = true;
                            C1414b.f17286a.a();
                            break;
                        } catch (Throwable th20) {
                            O2.a.a(th20, C1414b.class);
                        }
                    }
                }
                break;
        }
    }

    @Override // a1.t
    public a1.q[] d() {
        return new a1.q[]{new u1.l(x1.j.f17462s, 16)};
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        V2.e lambda$getComponents$0;
        V2.e lambda$getComponents$1;
        V2.e lambda$getComponents$2;
        switch (this.f15564a) {
            case 21:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rVar);
                return lambda$getComponents$0;
            case 22:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rVar);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(rVar);
                return lambda$getComponents$2;
        }
    }

    @Override // Z6.b
    public void t(Object obj, R2.C c3) {
        List K8;
        List K9;
        List K10;
        switch (this.f15564a) {
            case 27:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj2 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj2, "null cannot be cast to non-null type android.os.Message");
                try {
                    ((Message) obj2).sendToTarget();
                    K8 = AbstractC1198l.m(null);
                } catch (Throwable th) {
                    if (th instanceof C1311a) {
                        C1311a c1311a = th;
                        K8 = y7.h.K(c1311a.f16648a, c1311a.f16649b, c1311a.f16650c);
                    } else {
                        K8 = y7.h.K(th.getClass().getSimpleName(), th.toString(), U4.e.i("Cause: ", th.getCause(), ", Stacktrace: ", Log.getStackTraceString(th)));
                    }
                }
                c3.h(K8);
                return;
            case 28:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj3 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj3, "null cannot be cast to non-null type java.security.cert.Certificate");
                try {
                    try {
                        K9 = AbstractC1198l.m(((Certificate) obj3).getEncoded());
                    } catch (CertificateEncodingException e9) {
                        throw new RuntimeException(e9);
                    }
                } catch (Throwable th2) {
                    if (th2 instanceof C1311a) {
                        C1311a c1311a2 = th2;
                        K9 = y7.h.K(c1311a2.f16648a, c1311a2.f16649b, c1311a2.f16650c);
                    } else {
                        K9 = y7.h.K(th2.getClass().getSimpleName(), th2.toString(), U4.e.i("Cause: ", th2.getCause(), ", Stacktrace: ", Log.getStackTraceString(th2)));
                    }
                }
                c3.h(K9);
                return;
            default:
                kotlin.jvm.internal.k.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                Object obj4 = ((List) obj).get(0);
                kotlin.jvm.internal.k.d(obj4, "null cannot be cast to non-null type android.webkit.WebChromeClient.CustomViewCallback");
                try {
                    ((WebChromeClient.CustomViewCallback) obj4).onCustomViewHidden();
                    K10 = AbstractC1198l.m(null);
                } catch (Throwable th3) {
                    if (th3 instanceof C1311a) {
                        C1311a c1311a3 = th3;
                        K10 = y7.h.K(c1311a3.f16648a, c1311a3.f16649b, c1311a3.f16650c);
                    } else {
                        K10 = y7.h.K(th3.getClass().getSimpleName(), th3.toString(), U4.e.i("Cause: ", th3.getCause(), ", Stacktrace: ", Log.getStackTraceString(th3)));
                    }
                }
                c3.h(K10);
                return;
        }
    }
}
