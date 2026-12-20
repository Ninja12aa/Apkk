package p259q5;

import F5.h;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class D0 extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ E0 f34925a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(E0 e10, Looper looper) {
        super(looper);
        Objects.requireNonNull(e10);
        this.f34925a = e10;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            synchronized (this.f34925a.f34929a) {
                C3247p.h(null);
                throw null;
            }
        }
        if (i10 == 1) {
            RuntimeException runtimeException = (RuntimeException) message.obj;
            Log.e("TransformedResultImpl", "Runtime exception on the transformation worker thread: ".concat(String.valueOf(runtimeException.getMessage())));
            throw runtimeException;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 59);
        sb2.append("TransformationResultHandler received unknown message type: ");
        sb2.append(i10);
        Log.e("TransformedResultImpl", sb2.toString());
    }
}
