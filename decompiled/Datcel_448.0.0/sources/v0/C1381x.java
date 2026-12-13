package v0;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import u7.AbstractC1330t;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1527v;

/* renamed from: v0.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1381x {

    /* renamed from: a, reason: collision with root package name */
    public final String f17009a;

    /* renamed from: b, reason: collision with root package name */
    public final C1378u f17010b;

    /* renamed from: c, reason: collision with root package name */
    public final C1377t f17011c;

    /* renamed from: d, reason: collision with root package name */
    public final C1338A f17012d;

    /* renamed from: e, reason: collision with root package name */
    public final C1376s f17013e;

    /* renamed from: f, reason: collision with root package name */
    public final C1379v f17014f;

    static {
        a1.u uVar = new a1.u();
        C1448I c1448i = AbstractC1451L.f17499b;
        i0 i0Var = i0.f17552e;
        List list = Collections.EMPTY_LIST;
        i0 i0Var2 = i0.f17552e;
        G0.t tVar = new G0.t();
        C1379v c1379v = C1379v.f17008a;
        uVar.a();
        tVar.a();
        C1338A c1338a = C1338A.f16729B;
        AbstractC1330t.g(0, 1, 2, 3, 4);
        AbstractC1527v.F(5);
    }

    public C1381x(String str, C1376s c1376s, C1378u c1378u, C1377t c1377t, C1338A c1338a, C1379v c1379v) {
        this.f17009a = str;
        this.f17010b = c1378u;
        this.f17011c = c1377t;
        this.f17012d = c1338a;
        this.f17013e = c1376s;
        this.f17014f = c1379v;
    }

    public final C1374q a() {
        C1374q c1374q = new C1374q();
        c1374q.f16988d = new a1.u();
        c1374q.f16989e = new X();
        c1374q.f16990f = Collections.EMPTY_LIST;
        c1374q.f16991g = i0.f17552e;
        c1374q.f16995k = new G0.t();
        c1374q.l = C1379v.f17008a;
        c1374q.f16993i = -9223372036854775807L;
        C1376s c1376s = this.f17013e;
        a1.u uVar = new a1.u();
        uVar.f8384a = c1376s.f16996a;
        c1374q.f16988d = uVar;
        c1374q.f16985a = this.f17009a;
        c1374q.f16994j = this.f17012d;
        c1374q.f16995k = this.f17011c.a();
        c1374q.l = this.f17014f;
        C1378u c1378u = this.f17010b;
        if (c1378u != null) {
            c1374q.f16987c = c1378u.f17003b;
            c1374q.f16986b = c1378u.f17002a;
            c1374q.f16990f = c1378u.f17004c;
            c1374q.f16991g = c1378u.f17005d;
            c1374q.f16992h = c1378u.f17006e;
            c1374q.f16989e = new X();
            c1374q.f16993i = c1378u.f17007f;
        }
        return c1374q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1381x)) {
            return false;
        }
        C1381x c1381x = (C1381x) obj;
        return Objects.equals(this.f17009a, c1381x.f17009a) && this.f17013e.equals(c1381x.f17013e) && Objects.equals(this.f17010b, c1381x.f17010b) && this.f17011c.equals(c1381x.f17011c) && Objects.equals(this.f17012d, c1381x.f17012d) && Objects.equals(this.f17014f, c1381x.f17014f);
    }

    public final int hashCode() {
        int hashCode = this.f17009a.hashCode() * 31;
        C1378u c1378u = this.f17010b;
        int hashCode2 = (this.f17012d.hashCode() + ((this.f17013e.hashCode() + ((this.f17011c.hashCode() + ((hashCode + (c1378u != null ? c1378u.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
        this.f17014f.getClass();
        return hashCode2;
    }
}
