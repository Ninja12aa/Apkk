package g1;

import com.google.android.datatransport.runtime.retries.Function;
import com.google.android.datatransport.runtime.retries.RetryStrategy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
