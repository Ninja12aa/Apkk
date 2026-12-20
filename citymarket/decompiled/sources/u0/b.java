package u0;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.io.File;
import t0.c;

/* loaded from: classes.dex */
class b implements t0.c {

    /* renamed from: a, reason: collision with root package name */
    private final Context f34361a;

    /* renamed from: b, reason: collision with root package name */
    private final String f34362b;

    /* renamed from: c, reason: collision with root package name */
    private final c.a f34363c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f34364d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f34365e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private a f34366f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f34367g;

    static class a extends SQLiteOpenHelper {

        /* renamed from: a, reason: collision with root package name */
        final u0.a[] f34368a;

        /* renamed from: b, reason: collision with root package name */
        final c.a f34369b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f34370c;

        /* renamed from: u0.b$a$a, reason: collision with other inner class name */
        class C0293a implements DatabaseErrorHandler {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ c.a f34371a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ u0.a[] f34372b;

            C0293a(c.a aVar, u0.a[] aVarArr) {
                this.f34371a = aVar;
                this.f34372b = aVarArr;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase sQLiteDatabase) {
                this.f34371a.c(a.b(this.f34372b, sQLiteDatabase));
            }
        }

        a(Context context, String str, u0.a[] aVarArr, c.a aVar) {
            super(context, str, null, aVar.f34209a, new C0293a(aVar, aVarArr));
            this.f34369b = aVar;
            this.f34368a = aVarArr;
        }

        static u0.a b(u0.a[] aVarArr, SQLiteDatabase sQLiteDatabase) {
            u0.a aVar = aVarArr[0];
            if (aVar == null || !aVar.a(sQLiteDatabase)) {
                aVarArr[0] = new u0.a(sQLiteDatabase);
            }
            return aVarArr[0];
        }

        u0.a a(SQLiteDatabase sQLiteDatabase) {
            return b(this.f34368a, sQLiteDatabase);
        }

        synchronized t0.b c() {
            this.f34370c = false;
            SQLiteDatabase writableDatabase = super.getWritableDatabase();
            if (!this.f34370c) {
                return a(writableDatabase);
            }
            close();
            return c();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            super.close();
            this.f34368a[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.f34369b.b(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f34369b.d(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f34370c = true;
            this.f34369b.e(a(sQLiteDatabase), i10, i11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f34370c) {
                return;
            }
            this.f34369b.f(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f34370c = true;
            this.f34369b.g(a(sQLiteDatabase), i10, i11);
        }
    }

    b(Context context, String str, c.a aVar, boolean z10) {
        this.f34361a = context;
        this.f34362b = str;
        this.f34363c = aVar;
        this.f34364d = z10;
    }

    private a a() {
        a aVar;
        synchronized (this.f34365e) {
            try {
                if (this.f34366f == null) {
                    u0.a[] aVarArr = new u0.a[1];
                    if (Build.VERSION.SDK_INT < 23 || this.f34362b == null || !this.f34364d) {
                        this.f34366f = new a(this.f34361a, this.f34362b, aVarArr, this.f34363c);
                    } else {
                        this.f34366f = new a(this.f34361a, new File(this.f34361a.getNoBackupFilesDir(), this.f34362b).getAbsolutePath(), aVarArr, this.f34363c);
                    }
                    this.f34366f.setWriteAheadLoggingEnabled(this.f34367g);
                }
                aVar = this.f34366f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    @Override // t0.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // t0.c
    public String getDatabaseName() {
        return this.f34362b;
    }

    @Override // t0.c
    public t0.b h0() {
        return a().c();
    }

    @Override // t0.c
    public void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this.f34365e) {
            try {
                a aVar = this.f34366f;
                if (aVar != null) {
                    aVar.setWriteAheadLoggingEnabled(z10);
                }
                this.f34367g = z10;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
