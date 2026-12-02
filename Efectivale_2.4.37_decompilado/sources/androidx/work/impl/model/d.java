package androidx.work.impl.model;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteStatement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d implements PreferenceDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5144a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5145b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, c cVar) {
            String str = cVar.f5142a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            Long l6 = cVar.f5143b;
            if (l6 == null) {
                supportSQLiteStatement.V(2);
            } else {
                supportSQLiteStatement.D(2, l6.longValue());
            }
        }
    }

    public d(androidx.room.f fVar) {
        this.f5144a = fVar;
        this.f5145b = new a(fVar);
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public Long a(String str) {
        b0.e j6 = b0.e.j("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5144a.b();
        Long l6 = null;
        Cursor b7 = d0.c.b(this.f5144a, j6, false, null);
        try {
            if (b7.moveToFirst() && !b7.isNull(0)) {
                l6 = Long.valueOf(b7.getLong(0));
            }
            return l6;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.PreferenceDao
    public void b(c cVar) {
        this.f5144a.b();
        this.f5144a.c();
        try {
            this.f5145b.h(cVar);
            this.f5144a.r();
        } finally {
            this.f5144a.g();
        }
    }
}
