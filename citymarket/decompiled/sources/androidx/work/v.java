package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class v {
    protected v() {
    }

    public static v g(Context context) {
        return a1.j.m(context);
    }

    public static void h(Context context, b bVar) {
        a1.j.h(context, bVar);
    }

    public abstract o a(String str);

    public abstract o b(UUID uuid);

    public final o c(w wVar) {
        return d(Collections.singletonList(wVar));
    }

    public abstract o d(List list);

    public o e(String str, f fVar, n nVar) {
        return f(str, fVar, Collections.singletonList(nVar));
    }

    public abstract o f(String str, f fVar, List list);
}
