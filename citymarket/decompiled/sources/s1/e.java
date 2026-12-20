package s1;

import java.util.List;
import java.util.Locale;
import org.apache.commons.io.IOUtils;
import q1.j;
import q1.k;
import q1.l;

/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f33645a;

    /* renamed from: b, reason: collision with root package name */
    private final k1.i f33646b;

    /* renamed from: c, reason: collision with root package name */
    private final String f33647c;

    /* renamed from: d, reason: collision with root package name */
    private final long f33648d;

    /* renamed from: e, reason: collision with root package name */
    private final a f33649e;

    /* renamed from: f, reason: collision with root package name */
    private final long f33650f;

    /* renamed from: g, reason: collision with root package name */
    private final String f33651g;

    /* renamed from: h, reason: collision with root package name */
    private final List f33652h;

    /* renamed from: i, reason: collision with root package name */
    private final l f33653i;

    /* renamed from: j, reason: collision with root package name */
    private final int f33654j;

    /* renamed from: k, reason: collision with root package name */
    private final int f33655k;

    /* renamed from: l, reason: collision with root package name */
    private final int f33656l;

    /* renamed from: m, reason: collision with root package name */
    private final float f33657m;

    /* renamed from: n, reason: collision with root package name */
    private final float f33658n;

    /* renamed from: o, reason: collision with root package name */
    private final float f33659o;

    /* renamed from: p, reason: collision with root package name */
    private final float f33660p;

    /* renamed from: q, reason: collision with root package name */
    private final j f33661q;

    /* renamed from: r, reason: collision with root package name */
    private final k f33662r;

    /* renamed from: s, reason: collision with root package name */
    private final q1.b f33663s;

    /* renamed from: t, reason: collision with root package name */
    private final List f33664t;

    /* renamed from: u, reason: collision with root package name */
    private final b f33665u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f33666v;

    /* renamed from: w, reason: collision with root package name */
    private final r1.a f33667w;

    /* renamed from: x, reason: collision with root package name */
    private final u1.j f33668x;

    public enum a {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum b {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public e(List list, k1.i iVar, String str, long j10, a aVar, long j11, String str2, List list2, l lVar, int i10, int i11, int i12, float f10, float f11, float f12, float f13, j jVar, k kVar, List list3, b bVar, q1.b bVar2, boolean z10, r1.a aVar2, u1.j jVar2) {
        this.f33645a = list;
        this.f33646b = iVar;
        this.f33647c = str;
        this.f33648d = j10;
        this.f33649e = aVar;
        this.f33650f = j11;
        this.f33651g = str2;
        this.f33652h = list2;
        this.f33653i = lVar;
        this.f33654j = i10;
        this.f33655k = i11;
        this.f33656l = i12;
        this.f33657m = f10;
        this.f33658n = f11;
        this.f33659o = f12;
        this.f33660p = f13;
        this.f33661q = jVar;
        this.f33662r = kVar;
        this.f33664t = list3;
        this.f33665u = bVar;
        this.f33663s = bVar2;
        this.f33666v = z10;
        this.f33667w = aVar2;
        this.f33668x = jVar2;
    }

    public r1.a a() {
        return this.f33667w;
    }

    k1.i b() {
        return this.f33646b;
    }

    public u1.j c() {
        return this.f33668x;
    }

    public long d() {
        return this.f33648d;
    }

    List e() {
        return this.f33664t;
    }

    public a f() {
        return this.f33649e;
    }

    List g() {
        return this.f33652h;
    }

    b h() {
        return this.f33665u;
    }

    public String i() {
        return this.f33647c;
    }

    long j() {
        return this.f33650f;
    }

    float k() {
        return this.f33660p;
    }

    float l() {
        return this.f33659o;
    }

    public String m() {
        return this.f33651g;
    }

    List n() {
        return this.f33645a;
    }

    int o() {
        return this.f33656l;
    }

    int p() {
        return this.f33655k;
    }

    int q() {
        return this.f33654j;
    }

    float r() {
        return this.f33658n / this.f33646b.e();
    }

    j s() {
        return this.f33661q;
    }

    k t() {
        return this.f33662r;
    }

    public String toString() {
        return y("");
    }

    q1.b u() {
        return this.f33663s;
    }

    float v() {
        return this.f33657m;
    }

    l w() {
        return this.f33653i;
    }

    public boolean x() {
        return this.f33666v;
    }

    public String y(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(i());
        sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        e t10 = this.f33646b.t(j());
        if (t10 != null) {
            String str2 = "\t\tParents: ";
            while (true) {
                sb2.append(str2);
                sb2.append(t10.i());
                t10 = this.f33646b.t(t10.j());
                if (t10 == null) {
                    break;
                }
                str2 = "->";
            }
            sb2.append(str);
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (!g().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(g().size());
            sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        if (q() != 0 && p() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(q()), Integer.valueOf(p()), Integer.valueOf(o())));
        }
        if (!this.f33645a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (Object obj : this.f33645a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(obj);
                sb2.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
        }
        return sb2.toString();
    }
}
