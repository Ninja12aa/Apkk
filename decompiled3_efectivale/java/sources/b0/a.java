package b0;

import androidx.sqlite.db.SupportSQLiteStatement;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a extends f {
    public a(androidx.room.f fVar) {
        super(fVar);
    }

    protected abstract void g(SupportSQLiteStatement supportSQLiteStatement, Object obj);

    public final void h(Object obj) {
        SupportSQLiteStatement a7 = a();
        try {
            g(a7, obj);
            a7.p0();
        } finally {
            f(a7);
        }
    }
}
