package u0;

import android.database.sqlite.SQLiteProgram;

/* loaded from: classes.dex */
class d implements t0.d {

    /* renamed from: a, reason: collision with root package name */
    private final SQLiteProgram f34373a;

    d(SQLiteProgram sQLiteProgram) {
        this.f34373a = sQLiteProgram;
    }

    @Override // t0.d
    public void A(int i10, String str) {
        this.f34373a.bindString(i10, str);
    }

    @Override // t0.d
    public void H(int i10, double d10) {
        this.f34373a.bindDouble(i10, d10);
    }

    @Override // t0.d
    public void U(int i10, long j10) {
        this.f34373a.bindLong(i10, j10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34373a.close();
    }

    @Override // t0.d
    public void e0(int i10, byte[] bArr) {
        this.f34373a.bindBlob(i10, bArr);
    }

    @Override // t0.d
    public void w0(int i10) {
        this.f34373a.bindNull(i10);
    }
}
