package p259q5;

import F5.h;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T f34986a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(T t10, Looper looper) {
        super(looper);
        Objects.requireNonNull(t10);
        this.f34986a = t10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        T t10 = this.f34986a;
        if (i10 == 1) {
            Lock lock = t10.f34994b;
            lock.lock();
            try {
                if (t10.j()) {
                    t10.n();
                }
                return;
            } finally {
                lock.unlock();
            }
        }
        if (i10 == 2) {
            t10.l();
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
        sb2.append("Unknown message id: ");
        sb2.append(i10);
        Log.w("GoogleApiClientImpl", sb2.toString());
    }
}
