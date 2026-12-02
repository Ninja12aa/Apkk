package O2;

import android.content.Context;
import android.os.Build;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class K0 {
    public static Context a(Context context) {
        int g6;
        Context applicationContext = context.getApplicationContext();
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 34 && (g6 = H.O.g(context)) != H.O.g(applicationContext)) {
            applicationContext = H.O.a(applicationContext, g6);
        }
        if (i6 >= 30) {
            String c6 = I.d.c(context);
            if (!Objects.equals(c6, I.d.c(applicationContext))) {
                return I.d.a(applicationContext, c6);
            }
        }
        return applicationContext;
    }
}
