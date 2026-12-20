package z7;

import aa.k;
import android.content.Context;
import l8.c;
import m8.g;
import n9.u;
import v8.j;
import z9.l;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private l f36959a;

    /* renamed from: b, reason: collision with root package name */
    private l f36960b;

    /* renamed from: c, reason: collision with root package name */
    private x8.a f36961c;

    /* renamed from: d, reason: collision with root package name */
    private g f36962d;

    /* renamed from: e, reason: collision with root package name */
    private l8.b f36963e;

    /* renamed from: f, reason: collision with root package name */
    private e8.a f36964f;

    /* renamed from: g, reason: collision with root package name */
    private Context f36965g;

    static final class a extends aa.l implements l {

        /* renamed from: b, reason: collision with root package name */
        public static final a f36966b = new a();

        a() {
            super(1);
        }

        public final void a(h8.a aVar) {
            k.g(aVar, "it");
        }

        @Override // z9.l
        public /* bridge */ /* synthetic */ Object j(Object obj) {
            a((h8.a) obj);
            return u.f31761a;
        }
    }

    public b(Context context) {
        k.g(context, "context");
        this.f36965g = context;
        this.f36959a = j.d(v8.g.a(), v8.g.c(), v8.g.b());
        this.f36960b = a.f36966b;
        this.f36962d = g.CenterCrop;
        this.f36963e = c.a();
        this.f36964f = e8.a.f27353k.a();
    }

    private final z7.a b(x8.a aVar) {
        if (aVar == null) {
            throw new IllegalStateException("CameraRenderer is mandatory.");
        }
        return new z7.a(this.f36965g, aVar, null, this.f36959a, this.f36962d, this.f36964f, this.f36960b, null, this.f36963e, 128, null);
    }

    public final z7.a a() {
        return b(this.f36961c);
    }

    public final b c(l lVar) {
        e8.a a10;
        k.g(lVar, "frameProcessor");
        a10 = r1.a((r21 & 1) != 0 ? r1.e() : null, (r21 & 2) != 0 ? r1.f() : null, (r21 & 4) != 0 ? r1.h() : null, (r21 & 8) != 0 ? r1.d() : null, (r21 & 16) != 0 ? r1.g() : lVar, (r21 & 32) != 0 ? r1.j() : null, (r21 & 64) != 0 ? r1.c() : null, (r21 & 128) != 0 ? r1.l() : null, (r21 & 256) != 0 ? r1.i() : null, (r21 & 512) != 0 ? this.f36964f.k() : null);
        this.f36964f = a10;
        return this;
    }

    public final b d(x8.a aVar) {
        k.g(aVar, "renderer");
        this.f36961c = aVar;
        return this;
    }

    public final b e(l lVar) {
        k.g(lVar, "selector");
        this.f36959a = lVar;
        return this;
    }

    public final b f(g gVar) {
        k.g(gVar, "scaleType");
        this.f36962d = gVar;
        return this;
    }
}
