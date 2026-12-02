package androidx.room;

import android.database.Cursor;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends SupportSQLiteOpenHelper.a {

    /* renamed from: b, reason: collision with root package name */
    private androidx.room.a f4420b;

    /* renamed from: c, reason: collision with root package name */
    private final a f4421c;

    /* renamed from: d, reason: collision with root package name */
    private final String f4422d;

    /* renamed from: e, reason: collision with root package name */
    private final String f4423e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f4424a;

        public a(int i6) {
            this.f4424a = i6;
        }

        protected abstract void a(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void b(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void c(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void d(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void e(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract void f(SupportSQLiteDatabase supportSQLiteDatabase);

        protected abstract b g(SupportSQLiteDatabase supportSQLiteDatabase);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f4425a;

        /* renamed from: b, reason: collision with root package name */
        public final String f4426b;

        public b(boolean z6, String str) {
            this.f4425a = z6;
            this.f4426b = str;
        }
    }

    public g(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f4424a);
        this.f4420b = aVar;
        this.f4421c = aVar2;
        this.f4422d = str;
        this.f4423e = str2;
    }

    private void h(SupportSQLiteDatabase supportSQLiteDatabase) {
        String str;
        if (k(supportSQLiteDatabase)) {
            Cursor U = supportSQLiteDatabase.U(new f0.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
            try {
                if (U.moveToFirst()) {
                    str = U.getString(0);
                } else {
                    str = null;
                }
                U.close();
                if (!this.f4422d.equals(str) && !this.f4423e.equals(str)) {
                    throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                }
                return;
            } catch (Throwable th) {
                U.close();
                throw th;
            }
        }
        b g6 = this.f4421c.g(supportSQLiteDatabase);
        if (g6.f4425a) {
            this.f4421c.e(supportSQLiteDatabase);
            l(supportSQLiteDatabase);
        } else {
            throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g6.f4426b);
        }
    }

    private void i(SupportSQLiteDatabase supportSQLiteDatabase) {
        supportSQLiteDatabase.k("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor J = supportSQLiteDatabase.J("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z6 = false;
            if (J.moveToFirst()) {
                if (J.getInt(0) == 0) {
                    z6 = true;
                }
            }
            return z6;
        } finally {
            J.close();
        }
    }

    private static boolean k(SupportSQLiteDatabase supportSQLiteDatabase) {
        Cursor J = supportSQLiteDatabase.J("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z6 = false;
            if (J.moveToFirst()) {
                if (J.getInt(0) != 0) {
                    z6 = true;
                }
            }
            return z6;
        } finally {
            J.close();
        }
    }

    private void l(SupportSQLiteDatabase supportSQLiteDatabase) {
        i(supportSQLiteDatabase);
        supportSQLiteDatabase.k(b0.d.a(this.f4422d));
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.a
    public void b(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.b(supportSQLiteDatabase);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.a
    public void d(SupportSQLiteDatabase supportSQLiteDatabase) {
        boolean j6 = j(supportSQLiteDatabase);
        this.f4421c.a(supportSQLiteDatabase);
        if (!j6) {
            b g6 = this.f4421c.g(supportSQLiteDatabase);
            if (!g6.f4425a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + g6.f4426b);
            }
        }
        l(supportSQLiteDatabase);
        this.f4421c.c(supportSQLiteDatabase);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.a
    public void e(SupportSQLiteDatabase supportSQLiteDatabase, int i6, int i7) {
        g(supportSQLiteDatabase, i6, i7);
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.a
    public void f(SupportSQLiteDatabase supportSQLiteDatabase) {
        super.f(supportSQLiteDatabase);
        h(supportSQLiteDatabase);
        this.f4421c.d(supportSQLiteDatabase);
        this.f4420b = null;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.a
    public void g(SupportSQLiteDatabase supportSQLiteDatabase, int i6, int i7) {
        List c7;
        androidx.room.a aVar = this.f4420b;
        if (aVar != null && (c7 = aVar.f4328d.c(i6, i7)) != null) {
            this.f4421c.f(supportSQLiteDatabase);
            Iterator it = c7.iterator();
            while (it.hasNext()) {
                ((c0.a) it.next()).a(supportSQLiteDatabase);
            }
            b g6 = this.f4421c.g(supportSQLiteDatabase);
            if (g6.f4425a) {
                this.f4421c.e(supportSQLiteDatabase);
                l(supportSQLiteDatabase);
                return;
            } else {
                throw new IllegalStateException("Migration didn't properly handle: " + g6.f4426b);
            }
        }
        androidx.room.a aVar2 = this.f4420b;
        if (aVar2 != null && !aVar2.a(i6, i7)) {
            this.f4421c.b(supportSQLiteDatabase);
            this.f4421c.a(supportSQLiteDatabase);
            return;
        }
        throw new IllegalStateException("A migration from " + i6 + " to " + i7 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }
}
