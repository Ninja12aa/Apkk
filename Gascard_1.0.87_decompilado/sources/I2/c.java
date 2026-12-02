package I2;

import O3.B;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class c extends d0.c {
    public static void d(Context context, B b6, IntentFilter intentFilter) {
        int i6;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 33) {
            if (i7 >= 33) {
                i6 = 2;
            } else {
                i6 = 0;
            }
            context.registerReceiver(b6, intentFilter, i6);
            return;
        }
        context.registerReceiver(b6, intentFilter);
    }
}
