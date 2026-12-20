package ed;

import wd.h;
import wd.i;
import wd.k;

/* loaded from: classes3.dex */
public class f extends d {

    /* renamed from: b, reason: collision with root package name */
    private int f27395b;

    /* renamed from: c, reason: collision with root package name */
    private int f27396c;

    /* renamed from: d, reason: collision with root package name */
    private wd.b f27397d;

    /* renamed from: e, reason: collision with root package name */
    private i f27398e;

    /* renamed from: f, reason: collision with root package name */
    private wd.a f27399f;

    /* renamed from: g, reason: collision with root package name */
    private h f27400g;

    /* renamed from: h, reason: collision with root package name */
    private h f27401h;

    /* renamed from: i, reason: collision with root package name */
    private wd.a f27402i;

    /* renamed from: j, reason: collision with root package name */
    private i[] f27403j;

    public f(int i10, int i11, wd.b bVar, i iVar, h hVar, h hVar2, wd.a aVar) {
        super(true, null);
        this.f27396c = i11;
        this.f27395b = i10;
        this.f27397d = bVar;
        this.f27398e = iVar;
        this.f27399f = aVar;
        this.f27400g = hVar;
        this.f27401h = hVar2;
        this.f27402i = wd.c.a(bVar, iVar);
        this.f27403j = new k(bVar, iVar).c();
    }

    public wd.b a() {
        return this.f27397d;
    }

    public i b() {
        return this.f27398e;
    }

    public int c() {
        return this.f27396c;
    }

    public int d() {
        return this.f27395b;
    }

    public h e() {
        return this.f27400g;
    }

    public h f() {
        return this.f27401h;
    }

    public wd.a g() {
        return this.f27399f;
    }
}
