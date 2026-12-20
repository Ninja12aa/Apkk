package h1;

/* loaded from: classes.dex */
public final class o implements n {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28350a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28351b;

    /* renamed from: c, reason: collision with root package name */
    private final p0.d f28352c;

    /* renamed from: d, reason: collision with root package name */
    private final p0.d f28353d;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, m mVar) {
            String str = mVar.f28348a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            byte[] n10 = androidx.work.e.n(mVar.f28349b);
            if (n10 == null) {
                fVar.w0(2);
            } else {
                fVar.e0(2, n10);
            }
        }
    }

    class b extends p0.d {
        b(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends p0.d {
        c(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(androidx.room.h hVar) {
        this.f28350a = hVar;
        this.f28351b = new a(hVar);
        this.f28352c = new b(hVar);
        this.f28353d = new c(hVar);
    }

    @Override // h1.n
    public void a(m mVar) {
        this.f28350a.b();
        this.f28350a.c();
        try {
            this.f28351b.h(mVar);
            this.f28350a.r();
        } finally {
            this.f28350a.g();
        }
    }

    @Override // h1.n
    public void b() {
        this.f28350a.b();
        t0.f a10 = this.f28353d.a();
        this.f28350a.c();
        try {
            a10.D();
            this.f28350a.r();
        } finally {
            this.f28350a.g();
            this.f28353d.f(a10);
        }
    }

    @Override // h1.n
    public void delete(String str) {
        this.f28350a.b();
        t0.f a10 = this.f28352c.a();
        if (str == null) {
            a10.w0(1);
        } else {
            a10.A(1, str);
        }
        this.f28350a.c();
        try {
            a10.D();
            this.f28350a.r();
        } finally {
            this.f28350a.g();
            this.f28352c.f(a10);
        }
    }
}
