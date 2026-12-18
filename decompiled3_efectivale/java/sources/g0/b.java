package g0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class b implements SupportSQLiteOpenHelper {

    /* renamed from: b, reason: collision with root package name */
    private final Context f11811b;

    /* renamed from: e, reason: collision with root package name */
    private final String f11812e;

    /* renamed from: f, reason: collision with root package name */
    private final SupportSQLiteOpenHelper.a f11813f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f11814g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f11815h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private a f11816i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f11817j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {

        /* renamed from: b, reason: collision with root package name */
        final g0.a[] f11818b;

        /* renamed from: e, reason: collision with root package name */
        final SupportSQLiteOpenHelper.a f11819e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f11820f;

        /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
        /* renamed from: g0.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0135a implements DatabaseErrorHandler {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ SupportSQLiteOpenHelper.a f11821a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ g0.a[] f11822b;

            C0135a(SupportSQLiteOpenHelper.a aVar, g0.a[] aVarArr) {
                this.f11821a = aVar;
                this.f11822b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f11821a.c(a.c(this.f11822b, sQLiteDatabase));
            }
        }

        a(Context context, String str, g0.a[] aVarArr, SupportSQLiteOpenHelper.a aVar) {
            super(context, str, null, aVar.f4453a, new C0135a(aVar, aVarArr));
            this.f11819e = aVar;
            this.f11818b = aVarArr;
        }

        static g0.a c(g0.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            g0.a aVar = aVarArr[0];
            if (aVar == null || !aVar.b(sQLiteDatabase)) {
                aVarArr[0] = new g0.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        g0.a b(SQLiteDatabase sQLiteDatabase) {
            return c(this.f11818b, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f11818b[0] = null;
        }

        synchronized SupportSQLiteDatabase j() {
            this.f11820f = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f11820f) {
                close();
                return j();
            }
            return b(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f11819e.b(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f11819e.d(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f11820f = true;
            this.f11819e.e(b(sQLiteDatabase), i6, i7);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f11820f) {
                this.f11819e.f(b(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f11820f = true;
            this.f11819e.g(b(sQLiteDatabase), i6, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, String str, SupportSQLiteOpenHelper.a aVar, boolean z6) {
        this.f11811b = context;
        this.f11812e = str;
        this.f11813f = aVar;
        this.f11814g = z6;
    }

    private a b() {
        a aVar;
        synchronized (this.f11815h) {
            try {
                if (this.f11816i == null) {
                    g0.a[] aVarArr = new g0.a[1];
                    if (this.f11812e != null && this.f11814g) {
                        this.f11816i = new a(this.f11811b, new File(this.f11811b.getNoBackupFilesDir(), this.f11812e).getAbsolutePath(), aVarArr, this.f11813f);
                    } else {
                        this.f11816i = new a(this.f11811b, this.f11812e, aVarArr, this.f11813f);
                    }
                    this.f11816i.setWriteAheadLoggingEnabled(this.f11817j);
                }
                aVar = this.f11816i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public SupportSQLiteDatabase I() {
        return b().j();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        b().close();
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public String getDatabaseName() {
        return this.f11812e;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z6) {
        synchronized (this.f11815h) {
            try {
                a aVar = this.f11816i;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z6);
                }
                this.f11817j = z6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
