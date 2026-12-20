package ja;

import android.os.Looper;
import ia.t1;
import java.util.List;
import kotlinx.coroutines.internal.o;

/* loaded from: classes3.dex */
public final class a implements o {
    @Override // kotlinx.coroutines.internal.o
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // kotlinx.coroutines.internal.o
    public t1 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new c(e.a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // kotlinx.coroutines.internal.o
    public int c() {
        return 1073741823;
    }
}
