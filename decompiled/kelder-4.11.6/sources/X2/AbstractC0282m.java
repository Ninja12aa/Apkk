package X2;

import android.content.Context;
import android.os.Build;
import java.util.Objects;

/* renamed from: X2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0282m {
    public static Context a(Context context) {
        int g2;
        Context applicationContext = context.getApplicationContext();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 34 && (g2 = C.g.g(context)) != C.g.g(applicationContext)) {
            applicationContext = C.g.a(applicationContext, g2);
        }
        if (i5 >= 30) {
            String c6 = F.g.c(context);
            if (!Objects.equals(c6, F.g.c(applicationContext))) {
                return F.g.a(applicationContext, c6);
            }
        }
        return applicationContext;
    }
}
