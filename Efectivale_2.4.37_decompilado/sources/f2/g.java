package f2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.content.ContextCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
