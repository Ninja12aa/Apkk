package ed;

import wd.h;
import wd.i;
import wd.k;

/* loaded from: classes3.dex */
public class b extends a {

    /* renamed from: c, reason: collision with root package name */
    private int f27385c;

    /* renamed from: d, reason: collision with root package name */
    private int f27386d;

    /* renamed from: e, reason: collision with root package name */
    private wd.b f27387e;

    /* renamed from: f, reason: collision with root package name */
    private i f27388f;

    /* renamed from: g, reason: collision with root package name */
    private h f27389g;

    /* renamed from: h, reason: collision with root package name */
    private wd.a f27390h;

    /* renamed from: i, reason: collision with root package name */
    private i[] f27391i;

    public b(int i10, int i11, wd.b bVar, i iVar, wd.a aVar, h hVar, String str) {
        super(true, str);
        this.f27385c = i10;
        this.f27386d = i11;
        this.f27387e = bVar;
        this.f27388f = iVar;
        this.f27390h = aVar;
        this.f27389g = hVar;
        this.f27391i = new k(bVar, iVar).c();
    }

    public wd.b b() {
        return this.f27387e;
    }

    public i c() {
        return this.f27388f;
    }

    public wd.a d() {
        return this.f27390h;
    }

    public int e() {
        return this.f27386d;
    }

    public int f() {
        return this.f27385c;
    }

    public h g() {
        return this.f27389g;
    }

    public b(int i10, int i11, wd.b bVar, i iVar, h hVar, String str) {
        this(i10, i11, bVar, iVar, wd.c.a(bVar, iVar), hVar, str);
    }
}
