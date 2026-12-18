package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
@Metadata
/* loaded from: classes.dex */
public interface Job extends CoroutineContext.Element {

    /* renamed from: d, reason: collision with root package name */
    public static final b f13405d = b.f13406b;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class a {
        public static /* synthetic */ DisposableHandle a(Job job, boolean z6, boolean z7, Function1 function1, int i6, Object obj) {
            if (obj == null) {
                if ((i6 & 1) != 0) {
                    z6 = false;
                }
                if ((i6 & 2) != 0) {
                    z7 = true;
                }
                return job.y(z6, z7, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
        }
    }

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static final class b implements CoroutineContext.Key {

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ b f13406b = new b();

        private b() {
        }
    }

    CancellationException B();

    boolean R();

    void b0(CancellationException cancellationException);

    DisposableHandle y(boolean z6, boolean z7, Function1 function1);
}
