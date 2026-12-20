package G5;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public class q extends Handler {
    public q() {
        Looper.getMainLooper();
    }

    public q(Looper looper) {
        super(looper);
        Looper.getMainLooper();
    }

    public q(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        Looper.getMainLooper();
    }
}
