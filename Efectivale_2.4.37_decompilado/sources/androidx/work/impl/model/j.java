package androidx.work.impl.model;

import androidx.sqlite.db.SupportSQLiteStatement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j implements WorkProgressDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5161a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5162b;

    /* renamed from: c, reason: collision with root package name */
    private final b0.f f5163c;

    /* renamed from: d, reason: collision with root package name */
    private final b0.f f5164d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, i iVar) {
            String str = iVar.f5159a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            byte[] n6 = androidx.work.d.n(iVar.f5160b);
            if (n6 == null) {
                supportSQLiteStatement.V(2);
            } else {
                supportSQLiteStatement.G(2, n6);
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b extends b0.f {
        b(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class c extends b0.f {
        c(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public j(androidx.room.f fVar) {
        this.f5161a = fVar;
        this.f5162b = new a(fVar);
        this.f5163c = new b(fVar);
        this.f5164d = new c(fVar);
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public void a(String str) {
        this.f5161a.b();
        SupportSQLiteStatement a7 = this.f5163c.a();
        if (str == null) {
            a7.V(1);
        } else {
            a7.l(1, str);
        }
        this.f5161a.c();
        try {
            a7.o();
            this.f5161a.r();
        } finally {
            this.f5161a.g();
            this.f5163c.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public void b() {
        this.f5161a.b();
        SupportSQLiteStatement a7 = this.f5164d.a();
        this.f5161a.c();
        try {
            a7.o();
            this.f5161a.r();
        } finally {
            this.f5161a.g();
            this.f5164d.f(a7);
        }
    }

    @Override // androidx.work.impl.model.WorkProgressDao
    public void c(i iVar) {
        this.f5161a.b();
        this.f5161a.c();
        try {
            this.f5162b.h(iVar);
            this.f5161a.r();
        } finally {
            this.f5161a.g();
        }
    }
}
