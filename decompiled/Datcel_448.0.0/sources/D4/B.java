package D4;

import H1.C0043a;
import H1.C0045c;
import H1.C0046d;
import H1.C0048f;
import J2.AbstractC0082i;
import J2.C0091s;
import J2.EnumC0090q;
import J2.InterfaceC0089p;
import J2.L;
import J2.N;
import N4.C0166b;
import N4.F;
import N4.Q;
import N4.r0;
import N4.u0;
import S0.H;
import S0.f0;
import S0.t0;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.crypto.tink.shaded.protobuf.AbstractC0593i;
import com.google.crypto.tink.shaded.protobuf.C0600p;
import com.google.crypto.tink.shaded.protobuf.D;
import java.io.File;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import q.C1124m;
import q2.AsyncTaskC1155A;
import q2.I;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1448I;
import x4.i0;
import y0.C1526u;
import z5.C1563d;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements com.google.crypto.tink.internal.d, w4.d, a1.t, Continuation, InterfaceC0089p, Z4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1435a;

    public /* synthetic */ B(int i9) {
        this.f1435a = i9;
    }

    @Override // com.google.crypto.tink.internal.d
    public C4.b a(com.google.crypto.tink.internal.r rVar) {
        j jVar;
        switch (this.f1435a) {
            case 0:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    u0 B8 = u0.B((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (B8.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    r0 r0Var = (r0) rVar.f10780e;
                    int ordinal = r0Var.ordinal();
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal == 3) {
                                jVar = j.f1470y;
                            } else if (ordinal != 4) {
                                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var.b());
                            }
                        }
                        jVar = j.f1469x;
                    } else {
                        jVar = j.f1468w;
                    }
                    return z.b(jVar, new D0.n(P4.a.a(B8.y().y()), 13), (Integer) rVar.f10781f);
                } catch (D unused) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                }
            case 7:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
                }
                try {
                    F B9 = F.B((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (B9.z() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    int size = B9.y().size();
                    if (size != 32 && size != 48 && size != 64) {
                        throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 32-byte, 48-byte and 64-byte AES-SIV keys are supported", Integer.valueOf(size)));
                    }
                    r0 r0Var2 = (r0) rVar.f10780e;
                    Map map = H4.d.f2852e;
                    if (!map.containsKey(r0Var2)) {
                        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + r0Var2.b());
                    }
                    H4.b bVar = (H4.b) map.get(r0Var2);
                    if (bVar == null) {
                        throw new GeneralSecurityException("Variant is not set");
                    }
                    H4.c cVar = new H4.c(size, bVar);
                    p2.b bVar2 = new p2.b(9, false);
                    bVar2.f14913c = null;
                    bVar2.f14914d = null;
                    bVar2.f14912b = cVar;
                    bVar2.f14913c = new D0.n(P4.a.a(B9.y().y()), 13);
                    bVar2.f14914d = (Integer) rVar.f10781f;
                    return bVar2.g();
                } catch (D unused2) {
                    throw new GeneralSecurityException("Parsing AesSivKey failed");
                }
            case 12:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
                }
                try {
                    C0166b D8 = C0166b.D((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (D8.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    s3.k kVar = new s3.k(10);
                    kVar.f16021b = null;
                    kVar.f16022c = null;
                    kVar.f16023d = J4.d.f3791f;
                    kVar.U(D8.z().size());
                    int y8 = D8.A().y();
                    if (y8 < 10 || 16 < y8) {
                        throw new GeneralSecurityException(h.e.i(y8, "Invalid tag size for AesCmacParameters: "));
                    }
                    kVar.f16022c = Integer.valueOf(y8);
                    kVar.f16023d = J4.f.a((r0) rVar.f10780e);
                    J4.e p9 = kVar.p();
                    p2.b bVar3 = new p2.b(10, false);
                    bVar3.f14913c = null;
                    bVar3.f14914d = null;
                    bVar3.f14912b = p9;
                    bVar3.f14913c = new D0.n(P4.a.a(D8.z().y()), 13);
                    bVar3.f14914d = (Integer) rVar.f10781f;
                    return bVar3.h();
                } catch (D | IllegalArgumentException unused3) {
                    throw new GeneralSecurityException("Parsing AesCmacKey failed");
                }
            default:
                if (!((String) rVar.f10776a).equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    Q E8 = Q.E((AbstractC0593i) rVar.f10778c, C0600p.a());
                    if (E8.C() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    J5.B b9 = new J5.B(8, false);
                    b9.f3830b = null;
                    b9.f3831c = null;
                    b9.f3832d = null;
                    b9.f3833e = J4.d.f3798o;
                    b9.f3830b = Integer.valueOf(E8.A().size());
                    b9.f3831c = Integer.valueOf(E8.B().A());
                    b9.f3832d = J4.l.a(E8.B().z());
                    b9.f3833e = J4.l.b((r0) rVar.f10780e);
                    J4.k h9 = b9.h();
                    p2.b bVar4 = new p2.b(11, false);
                    bVar4.f14913c = null;
                    bVar4.f14914d = null;
                    bVar4.f14912b = h9;
                    bVar4.f14913c = new D0.n(P4.a.a(E8.A().y()), 13);
                    bVar4.f14914d = (Integer) rVar.f10781f;
                    return bVar4.i();
                } catch (D | IllegalArgumentException unused4) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
                }
        }
    }

    @Override // w4.d
    public Object apply(Object obj) {
        switch (this.f1435a) {
            case 1:
                return AbstractC1451L.H(Integer.valueOf(((T0.g) obj).f6402a));
            case 8:
                I0.r rVar = (I0.r) obj;
                rVar.f();
                t0 t0Var = rVar.f3155V;
                return AbstractC1451L.D(AbstractC1484t.u(t0Var.f6167b, new f0(1)));
            case 23:
                return AbstractC1451L.H(Integer.valueOf(((T0.g) obj).f6402a));
            case 28:
                a1.q qVar = (a1.q) obj;
                qVar.getClass();
                return qVar.getClass().getSimpleName();
            default:
                t0 n2 = ((H) obj).n();
                return AbstractC1451L.D(AbstractC1484t.u(n2.f6167b, new f0(1)));
        }
    }

    @Override // J2.InterfaceC0089p
    public void c(boolean z8) {
        File[] listFiles;
        File[] listFiles2;
        int i9 = 0;
        int i10 = 1;
        switch (this.f1435a) {
            case 18:
                if (z8) {
                    synchronized (N2.a.f4699b) {
                        q2.s sVar = q2.s.f15565a;
                        if (I.c()) {
                            C1563d.s();
                        }
                        if (N2.a.f4700c != null) {
                            Log.w("N2.a", "Already enabled!");
                        } else {
                            N2.a aVar = new N2.a(Thread.getDefaultUncaughtExceptionHandler());
                            N2.a.f4700c = aVar;
                            Thread.setDefaultUncaughtExceptionHandler(aVar);
                        }
                    }
                    if (C0091s.b(EnumC0090q.CrashShield)) {
                        D2.e.f1397a = true;
                        if (I.c() && !N.A()) {
                            File p9 = E2.e.p();
                            if (p9 == null) {
                                listFiles = new File[0];
                            } else {
                                listFiles = p9.listFiles(new L(3));
                                if (listFiles == null) {
                                    listFiles = new File[0];
                                }
                            }
                            ArrayList arrayList = new ArrayList();
                            for (File file : listFiles) {
                                L2.d P = D3.c.P(file);
                                if (P.a()) {
                                    JSONObject jSONObject = new JSONObject();
                                    try {
                                        jSONObject.put("crash_shield", P.toString());
                                        String str = q2.z.f15587j;
                                        arrayList.add(C1073K.v(null, String.format("%s/instruments", Arrays.copyOf(new Object[]{q2.s.b()}, 1)), jSONObject, new L2.a(P, i9)));
                                    } catch (JSONException unused) {
                                    }
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                q2.B b9 = new q2.B(arrayList);
                                String str2 = q2.z.f15587j;
                                AbstractC0082i.i(b9);
                                new AsyncTaskC1155A(b9).executeOnExecutor(q2.s.c(), new Void[0]);
                            }
                        }
                        O2.a.f4984b = true;
                    }
                    C0091s.b(EnumC0090q.ThreadCheck);
                    return;
                }
                return;
            case 19:
                if (z8) {
                    q2.s sVar2 = q2.s.f15565a;
                    if (!I.c() || N.A()) {
                        return;
                    }
                    File p10 = E2.e.p();
                    if (p10 == null) {
                        listFiles2 = new File[0];
                    } else {
                        listFiles2 = p10.listFiles(new L(4));
                        kotlin.jvm.internal.k.e(listFiles2, "reportDir.listFiles { di…OR_REPORT_PREFIX)))\n    }");
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (File file2 : listFiles2) {
                        kotlin.jvm.internal.k.f(file2, "file");
                        P2.a aVar2 = new P2.a();
                        String name = file2.getName();
                        kotlin.jvm.internal.k.e(name, "file.name");
                        aVar2.f5302a = name;
                        JSONObject D8 = E2.e.D(name);
                        if (D8 != null) {
                            aVar2.f5304c = Long.valueOf(D8.optLong("timestamp", 0L));
                            aVar2.f5303b = D8.optString("error_message", null);
                        }
                        if (aVar2.f5303b != null && aVar2.f5304c != null) {
                            arrayList2.add(aVar2);
                        }
                    }
                    F0.a aVar3 = new F0.a(7);
                    if (arrayList2.size() > 1) {
                        Collections.sort(arrayList2, aVar3);
                    }
                    JSONArray jSONArray = new JSONArray();
                    while (i9 < arrayList2.size() && i9 < 1000) {
                        jSONArray.put(arrayList2.get(i9));
                        i9++;
                    }
                    E2.e.I("error_reports", jSONArray, new L2.a(arrayList2, i10));
                    return;
                }
                return;
            default:
                if (z8) {
                    AtomicBoolean atomicBoolean = M2.c.f4366a;
                    synchronized (M2.c.class) {
                        if (O2.a.b(M2.c.class)) {
                            return;
                        }
                        try {
                        } catch (Throwable th) {
                            O2.a.a(th, M2.c.class);
                        }
                        if (M2.c.f4366a.getAndSet(true)) {
                            return;
                        }
                        q2.s sVar3 = q2.s.f15565a;
                        if (I.c()) {
                            M2.c.a();
                        }
                        int i11 = M2.a.f4360a;
                        if (!O2.a.b(M2.a.class)) {
                            try {
                                M2.a.f4361b.scheduleWithFixedDelay(M2.a.f4363d, 0L, 500L, TimeUnit.MILLISECONDS);
                            } catch (Throwable th2) {
                                O2.a.a(th2, M2.a.class);
                            }
                        }
                        return;
                    }
                }
                return;
        }
    }

    @Override // a1.t
    public a1.q[] d() {
        switch (this.f1435a) {
            case 2:
                return new a1.q[]{new C0043a()};
            case 3:
                return new a1.q[]{new C0045c()};
            case 4:
                return new a1.q[]{new C0046d(0)};
            case 5:
                return new a1.q[]{new H1.B()};
            case 6:
                C1124m c1124m = x1.j.f17462s;
                C1526u c1526u = new C1526u(0L);
                C1448I c1448i = AbstractC1451L.f17499b;
                return new a1.q[]{new H1.F(1, 1, c1124m, c1526u, new C0048f(0, i0.f17552e))};
            default:
                return new a1.q[]{new I1.d()};
        }
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        Set g2 = rVar.g(Z4.p.a(L5.a.class));
        L5.c cVar = L5.c.f4339b;
        if (cVar == null) {
            synchronized (L5.c.class) {
                try {
                    cVar = L5.c.f4339b;
                    if (cVar == null) {
                        cVar = new L5.c();
                        cVar.f4340a = new HashSet();
                        L5.c.f4339b = cVar;
                    }
                } finally {
                }
            }
        }
        return new L5.b(g2, cVar);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        switch (this.f1435a) {
            case 15:
                return 403;
            default:
                return -1;
        }
    }
}
