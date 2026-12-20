package androidx.lifecycle;

import com.onesignal.core.activities.PermissionsActivity;
import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.NotNull;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.N0;
import p316te.X;

/* JADX INFO: compiled from: LifecycleOwner.kt */
/* JADX INFO: loaded from: classes.dex */
public final class r {
    @NotNull
    public static final C1490m a(@NotNull PermissionsActivity permissionsActivity) {
        C1490m c1490m;
        Intrinsics.checkNotNullParameter(permissionsActivity, "<this>");
        Lifecycle lifecycle = permissionsActivity.getLifecycle();
        Intrinsics.checkNotNullParameter(lifecycle, "<this>");
        loop0: while (true) {
            c1490m = (C1490m) lifecycle.f15257a.f15292a.get();
            if (c1490m != null) {
                break;
            }
            N0 n0C = C3279g.c();
            Ae.b bVar = X.f36277a;
            c1490m = new C1490m(lifecycle, CoroutineContext.Element.a.c(p395ye.s.f38119a.d1(), n0C));
            AtomicReference<Object> atomicReference = lifecycle.f15257a.f15292a;
            do {
                if (atomicReference.compareAndSet(null, c1490m)) {
                    Ae.b bVar2 = X.f36277a;
                    C3279g.e(c1490m, p395ye.s.f38119a.d1(), null, new C1489l(c1490m, null), 2);
                    break loop0;
                }
            } while (atomicReference.get() == null);
        }
        return c1490m;
    }
}
