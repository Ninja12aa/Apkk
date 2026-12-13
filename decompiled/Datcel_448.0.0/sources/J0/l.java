package J0;

import java.util.List;
import java.util.Map;
import v0.C1369l;
import x4.AbstractC1451L;
import x4.AbstractC1456Q;
import x4.AbstractC1484t;

/* loaded from: classes.dex */
public final class l extends p {

    /* renamed from: d, reason: collision with root package name */
    public final int f3355d;

    /* renamed from: e, reason: collision with root package name */
    public final long f3356e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3357f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f3358g;

    /* renamed from: h, reason: collision with root package name */
    public final long f3359h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3360i;

    /* renamed from: j, reason: collision with root package name */
    public final int f3361j;

    /* renamed from: k, reason: collision with root package name */
    public final long f3362k;
    public final int l;
    public final long m;

    /* renamed from: n, reason: collision with root package name */
    public final long f3363n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3364o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f3365p;

    /* renamed from: q, reason: collision with root package name */
    public final C1369l f3366q;

    /* renamed from: r, reason: collision with root package name */
    public final AbstractC1451L f3367r;

    /* renamed from: s, reason: collision with root package name */
    public final AbstractC1451L f3368s;

    /* renamed from: t, reason: collision with root package name */
    public final AbstractC1456Q f3369t;

    /* renamed from: u, reason: collision with root package name */
    public final long f3370u;

    /* renamed from: v, reason: collision with root package name */
    public final k f3371v;

    /* renamed from: w, reason: collision with root package name */
    public final AbstractC1451L f3372w;

    public l(int i9, String str, List list, long j9, boolean z8, long j10, boolean z9, int i10, long j11, int i11, long j12, long j13, boolean z10, boolean z11, boolean z12, C1369l c1369l, List list2, List list3, k kVar, Map map, List list4) {
        super(str, list, z10);
        this.f3355d = i9;
        this.f3359h = j10;
        this.f3358g = z8;
        this.f3360i = z9;
        this.f3361j = i10;
        this.f3362k = j11;
        this.l = i11;
        this.m = j12;
        this.f3363n = j13;
        this.f3364o = z11;
        this.f3365p = z12;
        this.f3366q = c1369l;
        this.f3367r = AbstractC1451L.D(list2);
        this.f3368s = AbstractC1451L.D(list3);
        this.f3369t = AbstractC1456Q.a(map);
        this.f3372w = AbstractC1451L.D(list4);
        if (!list3.isEmpty()) {
            g gVar = (g) AbstractC1484t.j(list3);
            this.f3370u = gVar.f3343e + gVar.f3341c;
        } else if (list2.isEmpty()) {
            this.f3370u = 0L;
        } else {
            i iVar = (i) AbstractC1484t.j(list2);
            this.f3370u = iVar.f3343e + iVar.f3341c;
        }
        this.f3356e = j9 != -9223372036854775807L ? j9 >= 0 ? Math.min(this.f3370u, j9) : Math.max(0L, this.f3370u + j9) : -9223372036854775807L;
        this.f3357f = j9 >= 0;
        this.f3371v = kVar;
    }

    @Override // N0.a
    public final Object a(List list) {
        return this;
    }
}
