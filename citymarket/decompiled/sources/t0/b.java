package t0;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;
import java.util.List;

/* loaded from: classes.dex */
public interface b extends Closeable {
    boolean D0();

    f E(String str);

    Cursor T(e eVar, CancellationSignal cancellationSignal);

    void W();

    void Z(String str, Object[] objArr);

    Cursor c0(e eVar);

    String getPath();

    boolean isOpen();

    Cursor j0(String str);

    void m0();

    void q();

    List s();

    void z(String str);
}
