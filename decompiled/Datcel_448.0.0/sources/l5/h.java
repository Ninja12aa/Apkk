package l5;

import java.util.HashMap;
import o5.l;
import o5.p;
import o5.s;
import o5.u;
import o5.w;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: i, reason: collision with root package name */
    public static final h f14180i = new h();

    /* renamed from: a, reason: collision with root package name */
    public Integer f14181a;

    /* renamed from: b, reason: collision with root package name */
    public int f14182b;

    /* renamed from: c, reason: collision with root package name */
    public s f14183c = null;

    /* renamed from: d, reason: collision with root package name */
    public o5.c f14184d = null;

    /* renamed from: e, reason: collision with root package name */
    public s f14185e = null;

    /* renamed from: f, reason: collision with root package name */
    public o5.c f14186f = null;

    /* renamed from: g, reason: collision with root package name */
    public l f14187g = u.f14698a;

    /* renamed from: h, reason: collision with root package name */
    public String f14188h = null;

    public static s i(s sVar) {
        if ((sVar instanceof w) || (sVar instanceof o5.a) || (sVar instanceof o5.j)) {
            return sVar;
        }
        if (sVar instanceof o5.k) {
            return sVar;
        }
        if (sVar instanceof p) {
            return new o5.j(Double.valueOf(Long.valueOf(((p) sVar).f14691c).doubleValue()), o5.k.f14683e);
        }
        throw new IllegalStateException("Unexpected value passed to normalizeValue: " + sVar.getValue());
    }

    public final h a() {
        h hVar = new h();
        hVar.f14181a = this.f14181a;
        hVar.f14183c = this.f14183c;
        hVar.f14184d = this.f14184d;
        hVar.f14185e = this.f14185e;
        hVar.f14186f = this.f14186f;
        hVar.f14182b = this.f14182b;
        hVar.f14187g = this.f14187g;
        return hVar;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        if (e()) {
            hashMap.put("sp", this.f14183c.getValue());
            o5.c cVar = this.f14184d;
            if (cVar != null) {
                hashMap.put("sn", cVar.f14664a);
            }
        }
        if (c()) {
            hashMap.put("ep", this.f14185e.getValue());
            o5.c cVar2 = this.f14186f;
            if (cVar2 != null) {
                hashMap.put("en", cVar2.f14664a);
            }
        }
        Integer num = this.f14181a;
        if (num != null) {
            hashMap.put("l", num);
            int i9 = this.f14182b;
            if (i9 == 0) {
                i9 = e() ? 1 : 2;
            }
            int d4 = B.j.d(i9);
            if (d4 == 0) {
                hashMap.put("vf", "l");
            } else if (d4 == 1) {
                hashMap.put("vf", "r");
            }
        }
        if (!this.f14187g.equals(u.f14698a)) {
            hashMap.put("i", this.f14187g.a());
        }
        return hashMap;
    }

    public final boolean c() {
        return this.f14185e != null;
    }

    public final boolean d() {
        return this.f14181a != null;
    }

    public final boolean e() {
        return this.f14183c != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        Integer num = this.f14181a;
        if (num == null ? hVar.f14181a != null : !num.equals(hVar.f14181a)) {
            return false;
        }
        l lVar = this.f14187g;
        if (lVar == null ? hVar.f14187g != null : !lVar.equals(hVar.f14187g)) {
            return false;
        }
        o5.c cVar = this.f14186f;
        if (cVar == null ? hVar.f14186f != null : !cVar.equals(hVar.f14186f)) {
            return false;
        }
        s sVar = this.f14185e;
        if (sVar == null ? hVar.f14185e != null : !sVar.equals(hVar.f14185e)) {
            return false;
        }
        o5.c cVar2 = this.f14184d;
        if (cVar2 == null ? hVar.f14184d != null : !cVar2.equals(hVar.f14184d)) {
            return false;
        }
        s sVar2 = this.f14183c;
        if (sVar2 == null ? hVar.f14183c == null : sVar2.equals(hVar.f14183c)) {
            return g() == hVar.g();
        }
        return false;
    }

    public final boolean f() {
        if (e() && c() && d()) {
            return d() && this.f14182b != 0;
        }
        return true;
    }

    public final boolean g() {
        int i9 = this.f14182b;
        return i9 != 0 ? i9 == 1 : e();
    }

    public final boolean h() {
        return (e() || c() || d()) ? false : true;
    }

    public final int hashCode() {
        Integer num = this.f14181a;
        int intValue = (((num != null ? num.intValue() : 0) * 31) + (g() ? 1231 : 1237)) * 31;
        s sVar = this.f14183c;
        int hashCode = (intValue + (sVar != null ? sVar.hashCode() : 0)) * 31;
        o5.c cVar = this.f14184d;
        int hashCode2 = (hashCode + (cVar != null ? cVar.f14664a.hashCode() : 0)) * 31;
        s sVar2 = this.f14185e;
        int hashCode3 = (hashCode2 + (sVar2 != null ? sVar2.hashCode() : 0)) * 31;
        o5.c cVar2 = this.f14186f;
        int hashCode4 = (hashCode3 + (cVar2 != null ? cVar2.f14664a.hashCode() : 0)) * 31;
        l lVar = this.f14187g;
        return hashCode4 + (lVar != null ? lVar.hashCode() : 0);
    }

    public final String toString() {
        return b().toString();
    }
}
