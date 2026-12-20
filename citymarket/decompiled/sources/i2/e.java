package i2;

import android.content.Context;
import com.medallia.digital.mobilesdk.o2;
import e3.j0;
import e3.s0;
import e3.t0;
import g3.q;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import y3.n2;

/* loaded from: classes.dex */
public class e implements b2.c {

    /* renamed from: b, reason: collision with root package name */
    private static transient HashMap f28996b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private static c f28997c = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Context f28998a;

    public e(Context context) {
        this.f28998a = context;
    }

    private static boolean A() {
        return !u3.g0.f34456a.get().U();
    }

    private r3.b y(String str, String str2) {
        String[] strArr = (String[]) f28996b.get(str2);
        if (strArr == null) {
            strArr = u3.g0.f34473r.I(str2, ".");
            f28996b.put(str2, strArr);
        }
        String str3 = strArr[0];
        if (x3.v.d(str)) {
            str3 = str + "." + str3;
        }
        t0 z10 = z(str3);
        if (z10 != null) {
            if (strArr.length <= 1) {
                return r3.d.f(z10);
            }
            int length = strArr.length - 1;
            String[] strArr2 = new String[length];
            System.arraycopy(strArr, 1, strArr2, 0, strArr.length - 1);
            j0 j0Var = z10.f27214c;
            for (int i10 = 0; j0Var != null && i10 < length; i10++) {
                j0Var = j0Var.p1(strArr2[i10]);
            }
            if (j0Var != null) {
                return r3.d.g(z10, j0Var);
            }
        }
        u3.g0.f34465j.c(String.format("Name '%s' not found as a structure in module '%s'. Returning generic entity.", str2, str));
        return r3.d.e();
    }

    private t0 z(String str) {
        e3.b0 i10 = u3.g0.f34456a.getDefinition().i(str);
        if (i10 != null) {
            return i10.i();
        }
        t0 f10 = u3.g0.f34456a.getDefinition().f(str);
        if (f10 != null) {
            return f10;
        }
        s0 v10 = u3.g0.f34456a.getDefinition().v(str);
        if (v10 != null) {
            return v10.i();
        }
        return null;
    }

    @Override // b2.c
    public int a(String str) {
        return u3.g0.f34471p.a(str);
    }

    @Override // b2.c
    public b2.d b(String str, String str2, b2.d dVar, b2.e eVar) {
        r3.b y10 = y(str, str2);
        y10.F(r3.g.a((r3.b) dVar, str2, (r3.f) eVar));
        return y10;
    }

    @Override // b2.c
    public b2.h c(String str, b2.h hVar) {
        return x2.r.W(str, (r3.k) hVar);
    }

    @Override // b2.c
    public String d() {
        return n2.h("db", A()).getAbsolutePath() + o2.f23978c + u3.g0.f34456a.get().e().toLowerCase(Locale.US) + "_sync.data";
    }

    @Override // b2.c
    public String e() {
        j3.a e10 = u3.g0.f34463h.e();
        if (e10 == null) {
            return null;
        }
        return e10.getName();
    }

    @Override // b2.c
    public b2.e f() {
        r3.f fVar = new r3.f();
        fVar.H(q.a.SDT);
        return fVar;
    }

    @Override // b2.c
    public String g(String str) {
        return n2.h(str, A()).getAbsolutePath();
    }

    @Override // b2.c
    public long h(String str, long j10) {
        return u3.g0.f34470o.b(str).c("MinorVersion", j10);
    }

    @Override // b2.c
    public d2.a i() {
        return u3.g0.f34474s;
    }

    @Override // b2.c
    public b2.d j(String str, String str2, b2.d dVar) {
        r3.b y10 = y(str, str2);
        if (dVar != null) {
            y10.F(r3.g.f((r3.b) dVar, str2));
        }
        return y10;
    }

    @Override // b2.c
    public b2.b k() {
        return f28997c;
    }

    @Override // b2.c
    public String l() {
        return n2.h("db", A()).getAbsolutePath() + o2.f23978c + u3.g0.f34456a.get().e().toLowerCase(Locale.US) + "_hashes.json";
    }

    @Override // b2.c
    public b2.h m() {
        return new r3.k();
    }

    @Override // b2.c
    public String n() {
        File h10 = n2.h("db", A());
        String str = h10.getAbsolutePath() + o2.f23978c + u3.g0.f34456a.get().getName() + ".sqlite";
        if (new File(str).exists()) {
            return str;
        }
        return h10.getAbsolutePath() + o2.f23978c + u3.g0.f34456a.get().e().toLowerCase(Locale.US) + ".sqlite";
    }

    @Override // b2.c
    public InputStream o(int i10) {
        return this.f28998a.getResources().openRawResource(i10);
    }

    @Override // b2.c
    public int p(String str, String str2) {
        return this.f28998a.getResources().getIdentifier(str, str2, this.f28998a.getPackageName());
    }

    @Override // b2.c
    public boolean q() {
        u3.d dVar = u3.g0.f34456a;
        if (dVar == null || dVar.getDefinition().t() == null) {
            return true;
        }
        return u3.g0.f34456a.getDefinition().t().h();
    }

    @Override // b2.c
    public InputStream r(String str, String str2) {
        int p10 = p(str, str2);
        if (p10 != 0) {
            return o(p10);
        }
        return null;
    }

    @Override // b2.c
    public String s() {
        return n2.e();
    }

    @Override // b2.c
    public String t() {
        return n2.h("blobs", A()).getAbsolutePath();
    }

    @Override // b2.c
    public boolean u() {
        return u3.g0.f34456a.get().P();
    }

    @Override // b2.c
    public void v(String str, long j10) {
        u3.g0.f34470o.b(str).setLong("MinorVersion", j10);
    }

    @Override // b2.c
    public int w() {
        return u3.g0.f34456a.m().x();
    }

    @Override // b2.c
    public String x() {
        return u3.g0.f34456a.get().f27247h.s();
    }
}
