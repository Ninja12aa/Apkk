package b0;

import androidx.sqlite.db.SupportSQLiteStatement;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
