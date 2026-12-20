package L5;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Handler {
    public a() {
        Looper.getMainLooper();
    }

    public a(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }
}
