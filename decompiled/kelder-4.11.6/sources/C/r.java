package C;

import X2.K3;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final f f462a;

    /* renamed from: b, reason: collision with root package name */
    public final t f463b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.concurrent.futures.n f464c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.concurrent.futures.n f465d;

    /* renamed from: e, reason: collision with root package name */
    public androidx.concurrent.futures.k f466e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.k f467f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f468g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f469h = false;

    /* renamed from: i, reason: collision with root package name */
    public H.b f470i;

    public r(f fVar, t tVar) {
        this.f462a = fVar;
        this.f463b = tVar;
        final int i5 = 0;
        this.f464c = K3.a(new androidx.concurrent.futures.l(this) { // from class: C.q

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ r f461T;

            {
                this.f461T = this;
            }

            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i5) {
                    case 0:
                        this.f461T.f466e = kVar;
                        return "CaptureCompleteFuture";
                    default:
                        this.f461T.f467f = kVar;
                        return "RequestCompleteFuture";
                }
            }
        });
        final int i6 = 1;
        this.f465d = K3.a(new androidx.concurrent.futures.l(this) { // from class: C.q

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ r f461T;

            {
                this.f461T = this;
            }

            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i6) {
                    case 0:
                        this.f461T.f466e = kVar;
                        return "CaptureCompleteFuture";
                    default:
                        this.f461T.f467f = kVar;
                        return "RequestCompleteFuture";
                }
            }
        });
    }

    public final void a() {
        v0.e.g(!this.f465d.f5597T.isDone(), "The callback can only complete once.");
        this.f467f.b(null);
    }
}
