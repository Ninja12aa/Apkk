package bb;

import com.google.android.gms.common.internal.ImagesContract;
import com.google.api.client.http.HttpMethods;
import com.google.common.net.HttpHeaders;
import fb.m;
import ha.q;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kb.i;
import o9.f0;
import va.d0;
import va.n;
import va.u;
import va.v;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private static final kb.i f5278a;

    /* renamed from: b, reason: collision with root package name */
    private static final kb.i f5279b;

    static {
        i.a aVar = kb.i.f30244e;
        f5278a = aVar.d("\"\\");
        f5279b = aVar.d("\t ,=");
    }

    public static final List a(u uVar, String str) {
        aa.k.f(uVar, "$this$parseChallenges");
        aa.k.f(str, "headerName");
        ArrayList arrayList = new ArrayList();
        int size = uVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (q.n(str, uVar.m(i10), true)) {
                try {
                    c(new kb.f().g0(uVar.q(i10)), arrayList);
                } catch (EOFException e10) {
                    m.f27882c.g().k("Unable to parse challenge", 5, e10);
                }
            }
        }
        return arrayList;
    }

    public static final boolean b(d0 d0Var) {
        aa.k.f(d0Var, "$this$promisesBody");
        if (aa.k.a(d0Var.C().h(), HttpMethods.HEAD)) {
            return false;
        }
        int e10 = d0Var.e();
        return (((e10 >= 100 && e10 < 200) || e10 == 204 || e10 == 304) && wa.c.s(d0Var) == -1 && !q.n("chunked", d0.j(d0Var, HttpHeaders.TRANSFER_ENCODING, null, 2, null), true)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0085, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0085, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void c(kb.f fVar, List list) {
        String e10;
        Map d10;
        int H;
        String t10;
        while (true) {
            String str = null;
            while (true) {
                if (str == null) {
                    g(fVar);
                    str = e(fVar);
                    if (str == null) {
                        return;
                    }
                }
                boolean g10 = g(fVar);
                e10 = e(fVar);
                if (e10 == null) {
                    if (fVar.K()) {
                        d10 = f0.d();
                        list.add(new va.h(str, d10));
                        return;
                    }
                    return;
                }
                byte b10 = (byte) 61;
                H = wa.c.H(fVar, b10);
                boolean g11 = g(fVar);
                if (g10 || (!g11 && !fVar.K())) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int H2 = H + wa.c.H(fVar, b10);
                    while (true) {
                        if (e10 == null) {
                            e10 = e(fVar);
                            if (g(fVar)) {
                                break;
                            } else {
                                H2 = wa.c.H(fVar, b10);
                            }
                        }
                        if (H2 == 0) {
                            break;
                        }
                        if (H2 > 1 || g(fVar)) {
                            return;
                        }
                        String d11 = h(fVar, (byte) 34) ? d(fVar) : e(fVar);
                        if (d11 == null || ((String) linkedHashMap.put(e10, d11)) != null) {
                            return;
                        }
                        if (!g(fVar) && !fVar.K()) {
                            return;
                        } else {
                            e10 = null;
                        }
                    }
                    list.add(new va.h(str, linkedHashMap));
                    str = e10;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e10);
            t10 = q.t("=", H);
            sb2.append(t10);
            Map singletonMap = Collections.singletonMap(null, sb2.toString());
            aa.k.e(singletonMap, "Collections.singletonMap…ek + \"=\".repeat(eqCount))");
            list.add(new va.h(str, singletonMap));
        }
    }

    private static final String d(kb.f fVar) {
        byte b10 = (byte) 34;
        if (!(fVar.readByte() == b10)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        kb.f fVar2 = new kb.f();
        while (true) {
            long H0 = fVar.H0(f5278a);
            if (H0 == -1) {
                return null;
            }
            if (fVar.h(H0) == b10) {
                fVar2.s0(fVar, H0);
                fVar.readByte();
                return fVar2.F();
            }
            if (fVar.N() == H0 + 1) {
                return null;
            }
            fVar2.s0(fVar, H0);
            fVar.readByte();
            fVar2.s0(fVar, 1L);
        }
    }

    private static final String e(kb.f fVar) {
        long H0 = fVar.H0(f5279b);
        if (H0 == -1) {
            H0 = fVar.N();
        }
        if (H0 != 0) {
            return fVar.G(H0);
        }
        return null;
    }

    public static final void f(n nVar, v vVar, u uVar) {
        aa.k.f(nVar, "$this$receiveHeaders");
        aa.k.f(vVar, ImagesContract.URL);
        aa.k.f(uVar, "headers");
        if (nVar == n.f35089a) {
            return;
        }
        List e10 = va.m.f35070n.e(vVar, uVar);
        if (e10.isEmpty()) {
            return;
        }
        nVar.b(vVar, e10);
    }

    private static final boolean g(kb.f fVar) {
        boolean z10 = false;
        while (!fVar.K()) {
            byte h10 = fVar.h(0L);
            if (h10 == 9 || h10 == 32) {
                fVar.readByte();
            } else {
                if (h10 != 44) {
                    break;
                }
                fVar.readByte();
                z10 = true;
            }
        }
        return z10;
    }

    private static final boolean h(kb.f fVar, byte b10) {
        return !fVar.K() && fVar.h(0L) == b10;
    }
}
