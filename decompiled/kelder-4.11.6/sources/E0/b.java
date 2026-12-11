package E0;

import android.content.Context;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class b {
    public static final boolean a(Context context, String name) {
        l.f(context, "context");
        l.f(name, "name");
        return context.deleteSharedPreferences(name);
    }
}
