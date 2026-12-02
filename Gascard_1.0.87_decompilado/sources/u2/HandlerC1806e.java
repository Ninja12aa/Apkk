package u2;

import B.AbstractC0025m0;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC1806e extends I2.e {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 1) {
            if (i6 != 2) {
                Log.wtf("BasePendingResult", AbstractC0025m0.i(i6, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).d(Status.f6534a0);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        if (pair.first == null) {
            try {
                throw null;
            } catch (RuntimeException e5) {
                G2.j jVar = BasePendingResult.j;
                throw e5;
            }
        }
        throw new ClassCastException();
    }
}
