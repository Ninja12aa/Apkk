package k4;

import android.os.Handler;
import android.os.Message;

/* renamed from: k4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0913a implements Handler.Callback {
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            message.obj.getClass();
            throw new ClassCastException();
        }
        if (i9 != 1) {
            return false;
        }
        message.obj.getClass();
        throw new ClassCastException();
    }
}
