package androidx.work.impl.model;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements DependencyDao {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.room.f f5139a;

    /* renamed from: b, reason: collision with root package name */
    private final b0.a f5140b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends b0.a {
        a(androidx.room.f fVar) {
            super(fVar);
        }

        @Override // b0.f
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // b0.a
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(SupportSQLiteStatement supportSQLiteStatement, androidx.work.impl.model.a aVar) {
            String str = aVar.f5137a;
            if (str == null) {
                supportSQLiteStatement.V(1);
            } else {
                supportSQLiteStatement.l(1, str);
            }
            String str2 = aVar.f5138b;
            if (str2 == null) {
                supportSQLiteStatement.V(2);
            } else {
                supportSQLiteStatement.l(2, str2);
            }
        }
    }

    public b(androidx.room.f fVar) {
        this.f5139a = fVar;
        this.f5140b = new a(fVar);
    }

    @Override // androidx.work.impl.model.DependencyDao
    public void a(androidx.work.impl.model.a aVar) {
        this.f5139a.b();
        this.f5139a.c();
        try {
            this.f5140b.h(aVar);
            this.f5139a.r();
        } finally {
            this.f5139a.g();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    public List b(String str) {
        b0.e j6 = b0.e.j("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5139a.b();
        Cursor b7 = d0.c.b(this.f5139a, j6, false, null);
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

    @Override // androidx.work.impl.model.DependencyDao
    public boolean c(String str) {
        boolean z6 = true;
        b0.e j6 = b0.e.j("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5139a.b();
        boolean z7 = false;
        Cursor b7 = d0.c.b(this.f5139a, j6, false, null);
        try {
            if (b7.moveToFirst()) {
                if (b7.getInt(0) == 0) {
                    z6 = false;
                }
                z7 = z6;
            }
            return z7;
        } finally {
            b7.close();
            j6.B();
        }
    }

    @Override // androidx.work.impl.model.DependencyDao
    public boolean d(String str) {
        boolean z6 = true;
        b0.e j6 = b0.e.j("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            j6.V(1);
        } else {
            j6.l(1, str);
        }
        this.f5139a.b();
        boolean z7 = false;
        Cursor b7 = d0.c.b(this.f5139a, j6, false, null);
        try {
            if (b7.moveToFirst()) {
                if (b7.getInt(0) == 0) {
                    z6 = false;
                }
                z7 = z6;
            }
            return z7;
        } finally {
            b7.close();
            j6.B();
        }
    }
}
