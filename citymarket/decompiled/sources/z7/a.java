package z7;

import aa.k;
import aa.q;
import aa.v;
import android.content.Context;
import d8.a;
import fa.g;
import n9.h;
import n9.j;
import n9.u;
import z9.l;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private final l f36948a;

    /* renamed from: b, reason: collision with root package name */
    private final j8.a f36949b;

    /* renamed from: c, reason: collision with root package name */
    private final i8.c f36950c;

    /* renamed from: d, reason: collision with root package name */
    private final h f36951d;

    /* renamed from: e, reason: collision with root package name */
    private final d8.a f36952e;

    /* renamed from: f, reason: collision with root package name */
    private final l8.b f36953f;

    /* renamed from: g, reason: collision with root package name */
    static final /* synthetic */ g[] f36945g = {v.f(new q(v.b(a.class), "orientationSensor", "getOrientationSensor()Lio/fotoapparat/hardware/orientation/OrientationSensor;"))};

    /* renamed from: i, reason: collision with root package name */
    public static final b f36947i = new b(null);

    /* renamed from: h, reason: collision with root package name */
    private static final d8.a f36946h = new d8.a(null, 1, null);

    /* renamed from: z7.a$a, reason: collision with other inner class name */
    static final class C0335a extends aa.l implements l {

        /* renamed from: b, reason: collision with root package name */
        public static final C0335a f36954b = new C0335a();

        C0335a() {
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

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }

        public final z7.b a(Context context) {
            k.g(context, "context");
            return new z7.b(context);
        }
    }

    static final class c extends aa.l implements z9.a {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f36956c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.f36956c = context;
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final k8.d b() {
            return new k8.d(this.f36956c, a.this.f36950c);
        }
    }

    static final class d extends aa.l implements z9.a {
        d() {
            super(0);
        }

        public final void a() {
            t8.a.a(a.this.f36950c, a.this.d(), a.this.f36948a);
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    static final class e extends aa.l implements z9.a {
        e() {
            super(0);
        }

        public final void a() {
            t8.b.a(a.this.f36950c, a.this.d());
        }

        @Override // z9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return u.f31761a;
        }
    }

    public a(Context context, x8.a aVar, x8.d dVar, l lVar, m8.g gVar, e8.a aVar2, l lVar2, d8.a aVar3, l8.b bVar) {
        h a10;
        k.g(context, "context");
        k.g(aVar, "view");
        k.g(lVar, "lensPosition");
        k.g(gVar, "scaleType");
        k.g(aVar2, "cameraConfiguration");
        k.g(lVar2, "cameraErrorCallback");
        k.g(aVar3, "executor");
        k.g(bVar, "logger");
        this.f36952e = aVar3;
        this.f36953f = bVar;
        this.f36948a = g8.a.a(lVar2);
        j8.a aVar4 = new j8.a(context);
        this.f36949b = aVar4;
        this.f36950c = new i8.c(bVar, aVar4, gVar, aVar, dVar, aVar3, 0, aVar2, lVar, 64, null);
        a10 = j.a(new c(context));
        this.f36951d = a10;
        bVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k8.d d() {
        h hVar = this.f36951d;
        g gVar = f36945g[0];
        return (k8.d) hVar.getValue();
    }

    public final void e() {
        this.f36953f.a();
        this.f36952e.d(new a.C0189a(false, new d(), 1, null));
    }

    public final void f() {
        this.f36953f.a();
        this.f36952e.b();
        this.f36952e.d(new a.C0189a(false, new e(), 1, null));
    }

    public /* synthetic */ a(Context context, x8.a aVar, x8.d dVar, l lVar, m8.g gVar, e8.a aVar2, l lVar2, d8.a aVar3, l8.b bVar, int i10, aa.g gVar2) {
        this(context, aVar, (i10 & 4) != 0 ? null : dVar, (i10 & 8) != 0 ? v8.j.d(v8.g.a(), v8.g.c(), v8.g.b()) : lVar, (i10 & 16) != 0 ? m8.g.CenterCrop : gVar, (i10 & 32) != 0 ? e8.a.f27353k.a() : aVar2, (i10 & 64) != 0 ? C0335a.f36954b : lVar2, (i10 & 128) != 0 ? f36946h : aVar3, (i10 & 256) != 0 ? l8.c.a() : bVar);
    }
}
