package l5;

import g5.C0764g;
import java.util.HashMap;
import o5.l;
import o5.n;
import o5.t;
import o5.u;
import o5.x;
import org.apache.tika.metadata.TikaCoreProperties;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final C0764g f14189a;

    /* renamed from: b, reason: collision with root package name */
    public final h f14190b;

    public i(C0764g c0764g, h hVar) {
        this.f14189a = c0764g;
        this.f14190b = hVar;
    }

    public static i a(C0764g c0764g) {
        return new i(c0764g, h.f14180i);
    }

    public static i b(C0764g c0764g, HashMap hashMap) {
        l tVar;
        h hVar = new h();
        hVar.f14181a = (Integer) hashMap.get("l");
        if (hashMap.containsKey("sp")) {
            hVar.f14183c = h.i(AbstractC1195i.a(hashMap.get("sp"), o5.k.f14683e));
            String str = (String) hashMap.get("sn");
            if (str != null) {
                hVar.f14184d = o5.c.b(str);
            }
        }
        if (hashMap.containsKey("ep")) {
            hVar.f14185e = h.i(AbstractC1195i.a(hashMap.get("ep"), o5.k.f14683e));
            String str2 = (String) hashMap.get("en");
            if (str2 != null) {
                hVar.f14186f = o5.c.b(str2);
            }
        }
        String str3 = (String) hashMap.get("vf");
        if (str3 != null) {
            hVar.f14182b = str3.equals("l") ? 1 : 2;
        }
        String str4 = (String) hashMap.get("i");
        if (str4 != null) {
            if (str4.equals(".value")) {
                tVar = x.f14703a;
            } else if (str4.equals(".key")) {
                tVar = n.f14688a;
            } else {
                if (str4.equals(".priority")) {
                    throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
                }
                tVar = new t(new C0764g(str4));
            }
            hVar.f14187g = tVar;
        }
        return new i(c0764g, hVar);
    }

    public final boolean c() {
        h hVar = this.f14190b;
        return hVar.h() && hVar.f14187g.equals(u.f14698a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        return this.f14189a.equals(iVar.f14189a) && this.f14190b.equals(iVar.f14190b);
    }

    public final int hashCode() {
        return this.f14190b.hashCode() + (this.f14189a.hashCode() * 31);
    }

    public final String toString() {
        return this.f14189a + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER + this.f14190b;
    }
}
