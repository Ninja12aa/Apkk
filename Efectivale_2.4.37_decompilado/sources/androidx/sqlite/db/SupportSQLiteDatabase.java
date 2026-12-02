package androidx.sqlite.db;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
