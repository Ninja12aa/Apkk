package p259q5;

import F5.h;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f35023a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(X x10, Looper looper) {
        super(looper);
        Objects.requireNonNull(x10);
        this.f35023a = x10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            if (i10 == 2) {
                throw ((RuntimeException) message.obj);
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
            sb2.append("Unknown message id: ");
            sb2.append(i10);
            Log.w("GACStateManager", sb2.toString());
            return;
        }
        V v10 = (V) message.obj;
        X x10 = this.f35023a;
        v10.getClass();
        x10.f35025e.lock();
        try {
            if (x10.f35035o == v10.f35021a) {
                v10.a();
            }
        } finally {
            x10.f35025e.unlock();
        }
    }
}
