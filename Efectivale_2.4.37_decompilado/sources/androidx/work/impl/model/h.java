package androidx.work.impl.model;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class h implements WorkNameDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5156a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5157b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, g gVar) {
            String str = gVar.f5154a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            String str2 = gVar.f5155b;
            if (str2 == null) {
                supportSQLiteStatement.V(2);
            } else {
                supportSQLiteStatement.l(2, str2);
            }
        }
    }

    public h(androidx.room.f fVar) {
        this.f5156a = fVar;
        this.f5157b = new a(fVar);
    }

    @Override // androidx.work.impl.model.WorkNameDao
    public void a(g gVar) {
        this.f5156a.b();
        this.f5156a.c();
        try {
            this.f5157b.h(gVar);
            this.f5156a.r();
        } finally {
            this.f5156a.g();
        }
    }

    @Override // androidx.work.impl.model.WorkNameDao
    public List b(String str) {
        b0.e j6 = b0.e.j("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5156a.b();
        Cursor b7 = d0.c.b(this.f5156a, j6, false, null);
        try {
            ArrayList arrayList = new ArrayList(b7.getCount());
            while (b7.moveToNext()) {
                arrayList.add(b7.getString(0));
            }
            return arrayList;
        } finally {
            b7.close();
            j6.B();
        }
    }
}
