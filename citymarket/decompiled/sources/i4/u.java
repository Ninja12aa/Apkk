package i4;

import j4.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u3.g0;

/* loaded from: classes.dex */
public abstract class u extends ArrayList {

    /* renamed from: a, reason: collision with root package name */
    private final x f29267a;

    /* renamed from: b, reason: collision with root package name */
    private m f29268b;

    /* renamed from: c, reason: collision with root package name */
    private Double f29269c;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f29270a;

        static {
            int[] iArr = new int[a.EnumC0238a.values().length];
            f29270a = iArr;
            try {
                iArr[a.EnumC0238a.Point.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29270a[a.EnumC0238a.Polyline.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29270a[a.EnumC0238a.Polygon.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected u(d4.o oVar, x xVar) {
        this.f29267a = xVar;
        h4.b i10 = xVar.i();
        Iterator<E> it = oVar.f().iterator();
        while (it.hasNext()) {
            r3.b bVar = (r3.b) it.next();
            v q10 = q(bVar);
            if (q10 != null) {
                add(q10);
            }
            if (i10.t() == 2) {
                this.f29268b = x(bVar, i10.n());
            }
            if (i10.u() == 2) {
                this.f29269c = g0.f34473r.p((String) n5.d.a(String.class, bVar.a(i10.M())));
            }
        }
    }

    private m s(d dVar) {
        if (dVar != null) {
            return this.f29267a.n(dVar.b(), dVar.a());
        }
        return null;
    }

    private m t(String str) {
        d w10 = x3.c.w(str);
        if (w10 == null) {
            w10 = x3.c.v(str);
        }
        if (w10 != null) {
            return this.f29267a.n(w10.b(), w10.a());
        }
        return null;
    }

    private m x(r3.b bVar, String str) {
        List y10;
        if (!x3.v.d(str)) {
            return null;
        }
        String str2 = (String) n5.d.a(String.class, bVar.a(str));
        if (x3.v.d(str2) && (y10 = x3.c.y(str2)) != null && y10.size() == 1) {
            return this.f29267a.n(((d) y10.get(0)).b(), ((d) y10.get(0)).a());
        }
        return null;
    }

    private List y(a.EnumC0238a enumC0238a, String str) {
        return this.f29267a.p(enumC0238a == a.EnumC0238a.Polyline ? x3.c.u(str) : enumC0238a == a.EnumC0238a.Polygon ? x3.c.t(str) : null);
    }

    public n l(d dVar) {
        return this.f29267a.a(s(dVar), m(), this.f29268b, this.f29269c);
    }

    public List m() {
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            arrayList.addAll(((v) it.next()).d());
        }
        return arrayList;
    }

    protected abstract v o(List list, r3.b bVar, a.EnumC0238a enumC0238a, String str, String str2);

    public v q(r3.b bVar) {
        List arrayList;
        h4.b i10 = this.f29267a.i();
        String q10 = i10.q();
        if (!x3.v.d(q10)) {
            return null;
        }
        String str = (String) n5.d.a(String.class, bVar.a(q10));
        if (!x3.v.d(str)) {
            return null;
        }
        String s10 = i10.s();
        String str2 = x3.v.d(s10) ? (String) n5.d.a(String.class, bVar.a(s10)) : "";
        String e10 = com.genexus.android.layout.g.j(bVar).e(q10, "Class");
        a.EnumC0238a r10 = x3.c.r(str);
        if (r10 == null) {
            return null;
        }
        int i11 = a.f29270a[r10.ordinal()];
        if (i11 == 1) {
            m t10 = t(str);
            if (t10 == null) {
                return null;
            }
            arrayList = new ArrayList();
            arrayList.add(t10);
        } else if ((i11 != 2 && i11 != 3) || (arrayList = y(r10, str)) == null) {
            return null;
        }
        return o(arrayList, bVar, r10, str2, e10);
    }
}
