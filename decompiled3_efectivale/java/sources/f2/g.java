package f2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g extends ContextCompat {
    public static Intent m(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        int i6;
        if (f.a()) {
            if (true != f.a()) {
                i6 = 0;
            } else {
                i6 = 2;
            }
            return context.registerReceiver(broadcastReceiver, intentFilter, i6);
        }
        return context.registerReceiver(broadcastReceiver, intentFilter);
    }
}
