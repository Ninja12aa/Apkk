package com.onesignal;

import com.onesignal.f0;
import com.onesignal.j4;
import com.onesignal.j5;
import com.onesignal.w3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class m4 {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f25384a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static HashMap f25385b = new HashMap();

    interface a {
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f25386a;

        /* renamed from: b, reason: collision with root package name */
        public String f25387b;

        b(int i10, String str) {
            this.f25386a = i10;
            this.f25387b = str;
        }
    }

    enum c {
        PUSH,
        EMAIL,
        SMS
    }

    static void a() {
        d().o();
        b().o();
        f().o();
    }

    static d5 b() {
        HashMap hashMap = f25385b;
        c cVar = c.EMAIL;
        if (!hashMap.containsKey(cVar) || f25385b.get(cVar) == null) {
            synchronized (f25384a) {
                try {
                    if (f25385b.get(cVar) == null) {
                        f25385b.put(cVar, new d5());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (d5) f25385b.get(cVar);
    }

    static String c() {
        return d().f0();
    }

    static f5 d() {
        HashMap hashMap = f25385b;
        c cVar = c.PUSH;
        if (!hashMap.containsKey(cVar) || f25385b.get(cVar) == null) {
            synchronized (f25384a) {
                try {
                    if (f25385b.get(cVar) == null) {
                        f25385b.put(cVar, new f5());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (f5) f25385b.get(cVar);
    }

    static String e() {
        return d().D();
    }

    static h5 f() {
        HashMap hashMap = f25385b;
        c cVar = c.SMS;
        if (!hashMap.containsKey(cVar) || f25385b.get(cVar) == null) {
            synchronized (f25384a) {
                try {
                    if (f25385b.get(cVar) == null) {
                        f25385b.put(cVar, new h5());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (h5) f25385b.get(cVar);
    }

    static boolean g() {
        return d().E() || b().E() || f().E();
    }

    static j5.e h(boolean z10) {
        return d().g0(z10);
    }

    static List i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(d());
        if (w3.K0()) {
            arrayList.add(b());
        }
        if (w3.L0()) {
            arrayList.add(f());
        }
        return arrayList;
    }

    static boolean j() {
        return d().h0();
    }

    static void k() {
        d().J();
        b().J();
        f().J();
    }

    static boolean l() {
        boolean P = d().P();
        boolean P2 = b().P();
        boolean P3 = f().P();
        if (P2) {
            P2 = b().D() != null;
        }
        if (P3) {
            P3 = f().D() != null;
        }
        return P || P2 || P3;
    }

    static void m(boolean z10) {
        d().Q(z10);
        b().Q(z10);
        f().Q(z10);
    }

    static void n() {
        b().j0();
        f().j0();
    }

    static void o() {
        d().R();
        b().R();
        f().R();
        d().i0(null);
        b().k0(null);
        f().k0(null);
        w3.G1(-3660L);
    }

    static void p(JSONObject jSONObject, j4.g gVar) {
        Iterator it = i().iterator();
        while (it.hasNext()) {
            ((j5) it.next()).U(jSONObject, gVar);
        }
    }

    static void q(JSONObject jSONObject, w3.t tVar) {
        try {
            JSONObject put = new JSONObject().put("tags", jSONObject);
            d().V(put, tVar);
            b().V(put, tVar);
            f().V(put, tVar);
        } catch (JSONException e10) {
            if (tVar != null) {
                tVar.a(new w3.e0(-1, "Encountered an error attempting to serialize your tags into JSON: " + e10.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + e10.getStackTrace()));
            }
            e10.printStackTrace();
        }
    }

    static void r() {
        d().Y();
        b().Y();
        f().Y();
    }

    static void s() {
        b().Y();
    }

    static void t(boolean z10) {
        d().j0(z10);
    }

    static void u(boolean z10) {
        d().a0(z10);
        b().a0(z10);
        f().a0(z10);
    }

    static void v(JSONObject jSONObject, a aVar) {
        d().b0(jSONObject, aVar);
        b().b0(jSONObject, aVar);
        f().b0(jSONObject, aVar);
    }

    static void w(f0.d dVar) {
        d().d0(dVar);
        b().d0(dVar);
        f().d0(dVar);
    }

    static void x(JSONObject jSONObject) {
        d().k0(jSONObject);
    }
}
