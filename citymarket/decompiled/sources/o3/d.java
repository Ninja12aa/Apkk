package o3;

import android.content.Context;
import e3.z;
import l3.i;
import x3.v;

/* loaded from: classes.dex */
public abstract class d {
    public static c a(Context context, z zVar) {
        t3.b c10 = i.c(context, String.format("%s.%s", v.i(zVar.e()), "settings"));
        if (c10 == null) {
            c10 = i.c(context, "settings");
        }
        if (c10 == null) {
            return null;
        }
        return b(c10);
    }

    private static c b(t3.b bVar) {
        return new c(bVar);
    }
}
