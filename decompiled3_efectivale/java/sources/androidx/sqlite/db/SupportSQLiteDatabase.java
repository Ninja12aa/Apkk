package androidx.sqlite.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public interface SupportSQLiteDatabase extends Closeable {
    void E();

    void F(String str, Object[] objArr);

    Cursor J(String str);

    void L();

    Cursor U(SupportSQLiteQuery supportSQLiteQuery);

    String Z();

    boolean a0();

    void d();

    List h();

    boolean isOpen();

    void k(String str);

    SupportSQLiteStatement p(String str);

    Cursor v(SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal);
}
