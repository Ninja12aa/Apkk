package u0;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import java.util.List;
import t0.f;

/* loaded from: classes.dex */
class a implements t0.b {

    /* renamed from: b, reason: collision with root package name */
    private static final String[] f34354b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f34355c = new String[0];

    /* renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f34356a;

    /* renamed from: u0.a$a, reason: collision with other inner class name */
    class C0292a implements SQLiteDatabase.CursorFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ t0.e f34357a;

        C0292a(t0.e eVar) {
            this.f34357a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f34357a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    class b implements SQLiteDatabase.CursorFactory {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ t0.e f34359a;

        b(t0.e eVar) {
            this.f34359a = eVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f34359a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    a(SQLiteDatabase sQLiteDatabase) {
        this.f34356a = sQLiteDatabase;
    }

    @Override // t0.b
    public boolean D0() {
        return this.f34356a.inTransaction();
    }

    @Override // t0.b
    public f E(String str) {
        return new e(this.f34356a.compileStatement(str));
    }

    @Override // t0.b
    public Cursor T(t0.e eVar, CancellationSignal cancellationSignal) {
        return this.f34356a.rawQueryWithFactory(new b(eVar), eVar.b(), f34355c, null, cancellationSignal);
    }

    @Override // t0.b
    public void W() {
        this.f34356a.setTransactionSuccessful();
    }

    @Override // t0.b
    public void Z(String str, Object[] objArr) {
        this.f34356a.execSQL(str, objArr);
    }

    boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.f34356a == sQLiteDatabase;
    }

    @Override // t0.b
    public Cursor c0(t0.e eVar) {
        return this.f34356a.rawQueryWithFactory(new C0292a(eVar), eVar.b(), f34355c, null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34356a.close();
    }

    @Override // t0.b
    public String getPath() {
        return this.f34356a.getPath();
    }

    @Override // t0.b
    public boolean isOpen() {
        return this.f34356a.isOpen();
    }

    @Override // t0.b
    public Cursor j0(String str) {
        return c0(new t0.a(str));
    }

    @Override // t0.b
    public void m0() {
        this.f34356a.endTransaction();
    }

    @Override // t0.b
    public void q() {
        this.f34356a.beginTransaction();
    }

    @Override // t0.b
    public List s() {
        return this.f34356a.getAttachedDbs();
    }

    @Override // t0.b
    public void z(String str) {
        this.f34356a.execSQL(str);
    }
}
