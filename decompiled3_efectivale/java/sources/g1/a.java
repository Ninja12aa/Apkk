package g1;

import com.google.android.datatransport.runtime.retries.Function;
import com.google.android.datatransport.runtime.retries.RetryStrategy;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a {
    public static Object a(int i6, Object obj, Function function, RetryStrategy retryStrategy) {
        Object apply;
        if (i6 < 1) {
            return function.apply(obj);
        }
        do {
            apply = function.apply(obj);
            obj = retryStrategy.a(obj, apply);
            if (obj == null) {
                break;
            }
            i6--;
        } while (i6 >= 1);
        return apply;
    }
}
