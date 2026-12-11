package D;

import android.graphics.Rect;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface C {

    /* renamed from: a, reason: collision with root package name */
    public static final B f895a = new B();

    default ListenableFuture a(int i5, int i6) {
        return H.l.e(new A());
    }

    S b();

    ListenableFuture d(float f6);

    ListenableFuture e(int i5);

    void f(S s6);

    void g();

    ListenableFuture h(B.G g2);

    void i(M0 m0);

    Rect j();

    void k(int i5);

    ListenableFuture n(ArrayList arrayList, int i5, int i6);

    ListenableFuture o(boolean z2);

    default void c() {
    }

    default void m() {
    }

    default void l(I.j jVar) {
    }
}
