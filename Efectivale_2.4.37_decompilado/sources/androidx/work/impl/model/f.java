package androidx.work.impl.model;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class f implements SystemIdInfoDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5149a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5150b;

    /* renamed from: c, reason: collision with root package name */
    private final b0.f f5151c;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, e eVar) {
            String str = eVar.f5147a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            supportSQLiteStatement.D(2, eVar.f5148b);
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
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public f(androidx.room.f fVar) {
        this.f5149a = fVar;
        this.f5150b = new a(fVar);
        this.f5151c = new b(fVar);
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public List a() {
        b0.e j6 = b0.e.j("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f5149a.b();
        Cursor b7 = d0.c.b(this.f5149a, j6, false, null);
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

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public void b(e eVar) {
        this.f5149a.b();
        this.f5149a.c();
        try {
            this.f5150b.h(eVar);
            this.f5149a.r();
        } finally {
            this.f5149a.g();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public e c(String str) {
        b0.e j6 = b0.e.j("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5149a.b();
        e eVar = null;
        Cursor b7 = d0.c.b(this.f5149a, j6, false, null);
        try {
            int b8 = d0.b.b(b7, "work_spec_id");
            int b9 = d0.b.b(b7, "system_id");
            if (b7.moveToFirst()) {
                eVar = new e(b7.getString(b8), b7.getInt(b9));
            }
            return eVar;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.SystemIdInfoDao
    public void d(String str) {
        this.f5149a.b();
        SupportSQLiteStatement a7 = this.f5151c.a();
        if (str == null) {
            a7.V(1);
        } else {
            a7.l(1, str);
        }
        this.f5149a.c();
        try {
            a7.o();
            this.f5149a.r();
        } finally {
            this.f5149a.g();
            this.f5151c.f(a7);
        }
    }
}
