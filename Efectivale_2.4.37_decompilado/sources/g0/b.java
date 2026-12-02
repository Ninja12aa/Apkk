package g0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class b implements SupportSQLiteOpenHelper {

    /* renamed from: b, reason: collision with root package name */
    private final Context f11814b;

    /* renamed from: e, reason: collision with root package name */
    private final String f11815e;

    /* renamed from: f, reason: collision with root package name */
    private final SupportSQLiteOpenHelper.a f11816f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f11817g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f11818h = new Object();

    /* renamed from: i, reason: collision with root package name */
    private a f11819i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f11820j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends SQLiteOpenHelper {

        /* renamed from: b, reason: collision with root package name */
        final g0.a[] f11821b;

        /* renamed from: e, reason: collision with root package name */
        final SupportSQLiteOpenHelper.a f11822e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f11823f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: g0.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0135a implements DatabaseErrorHandler {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ SupportSQLiteOpenHelper.a f11824a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ g0.a[] f11825b;

            C0135a(SupportSQLiteOpenHelper.a aVar, g0.a[] aVarArr) {
                this.f11824a = aVar;
                this.f11825b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f11824a.c(a.c(this.f11825b, sQLiteDatabase));
            }
        }

        a(Context context, String str, g0.a[] aVarArr, SupportSQLiteOpenHelper.a aVar) {
            super(context, str, null, aVar.f4453a, new C0135a(aVar, aVarArr));
            this.f11822e = aVar;
            this.f11821b = aVarArr;
        }

        static g0.a c(g0.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            g0.a aVar = aVarArr[0];
            if (aVar == null || !aVar.b(sQLiteDatabase)) {
                aVarArr[0] = new g0.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        g0.a b(SQLiteDatabase sQLiteDatabase) {
            return c(this.f11821b, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f11821b[0] = null;
        }

        synchronized SupportSQLiteDatabase j() {
            this.f11823f = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (this.f11823f) {
                close();
                return j();
            }
            return b(writableDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f11822e.b(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f11822e.d(b(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f11823f = true;
            this.f11822e.e(b(sQLiteDatabase), i6, i7);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (!this.f11823f) {
                this.f11822e.f(b(sQLiteDatabase));
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i7) {
            this.f11823f = true;
            this.f11822e.g(b(sQLiteDatabase), i6, i7);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, String str, SupportSQLiteOpenHelper.a aVar, boolean z6) {
        this.f11814b = context;
        this.f11815e = str;
        this.f11816f = aVar;
        this.f11817g = z6;
    }

    private a b() {
        a aVar;
        synchronized (this.f11818h) {
            try {
                if (this.f11819i == null) {
                    g0.a[] aVarArr = new g0.a[1];
                    if (this.f11815e != null && this.f11817g) {
                        this.f11819i = new a(this.f11814b, new File(this.f11814b.getNoBackupFilesDir(), this.f11815e).getAbsolutePath(), aVarArr, this.f11816f);
                    } else {
                        this.f11819i = new a(this.f11814b, this.f11815e, aVarArr, this.f11816f);
                    }
                    this.f11819i.setWriteAheadLoggingEnabled(this.f11820j);
                }
                aVar = this.f11819i;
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
        return this.f11815e;
    }

    @Override // androidx.sqlite.db.SupportSQLiteOpenHelper
    public void setWriteAheadLoggingEnabled(boolean z6) {
        synchronized (this.f11818h) {
            try {
                a aVar = this.f11819i;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z6);
                }
                this.f11820j = z6;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
