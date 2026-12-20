package u0;

import android.database.sqlite.SQLiteStatement;
import t0.f;

/* loaded from: classes.dex */
class e extends d implements f {

    /* renamed from: b, reason: collision with root package name */
    private final SQLiteStatement f34374b;

    e(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f34374b = sQLiteStatement;
    }

    @Override // t0.f
    public int D() {
        return this.f34374b.executeUpdateDelete();
    }

    @Override // t0.f
    public long P0() {
        return this.f34374b.executeInsert();
    }
}
