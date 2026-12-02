package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class p {
    public static p f(Context context) {
        return k0.g.m(context);
    }

    public static void g(Context context, Configuration configuration) {
        k0.g.g(context, configuration);
    }

    public abstract Operation a(String str);

    public final Operation b(q qVar) {
        return c(Collections.singletonList(qVar));
    }

    public abstract Operation c(List list);

    public Operation d(String str, e eVar, k kVar) {
        return e(str, eVar, Collections.singletonList(kVar));
    }

    public abstract Operation e(String str, e eVar, List list);
}
