package h1;

import android.database.Cursor;

/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.h f28333a;

    /* renamed from: b, reason: collision with root package name */
    private final p0.a f28334b;

    class a extends p0.a {
        a(androidx.room.h hVar) {
            super(hVar);
        }

        @Override // p0.d
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // p0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(t0.f fVar, d dVar) {
            String str = dVar.f28331a;
            if (str == null) {
                fVar.w0(1);
            } else {
                fVar.A(1, str);
            }
            Long l10 = dVar.f28332b;
            if (l10 == null) {
                fVar.w0(2);
            } else {
                fVar.U(2, l10.longValue());
            }
        }
    }

    public f(androidx.room.h hVar) {
        this.f28333a = hVar;
        this.f28334b = new a(hVar);
    }

    @Override // h1.e
    public void a(d dVar) {
        this.f28333a.b();
        this.f28333a.c();
        try {
            this.f28334b.h(dVar);
            this.f28333a.r();
        } finally {
            this.f28333a.g();
        }
    }

    @Override // h1.e
    public Long b(String str) {
        p0.c c10 = p0.c.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            c10.w0(1);
        } else {
            c10.A(1, str);
        }
        this.f28333a.b();
        Long l10 = null;
        Cursor b10 = r0.c.b(this.f28333a, c10, false, null);
        try {
            if (b10.moveToFirst() && !b10.isNull(0)) {
                l10 = Long.valueOf(b10.getLong(0));
            }
            return l10;
        } finally {
            b10.close();
            c10.release();
        }
    }
}
