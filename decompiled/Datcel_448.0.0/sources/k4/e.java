package k4;

import E0.l;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import t3.m;
import t3.n;

/* loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13696a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13697b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f13696a = i9;
        this.f13697b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f13696a) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                Y7.d dVar = (Y7.d) this.f13697b;
                if (message.obj != null) {
                    throw new ClassCastException();
                }
                synchronized (dVar.f8099a) {
                    throw null;
                }
            default:
                int i9 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    Log.d("MessengerIpcClient", "Received response to request: " + i9);
                }
                m mVar = (m) this.f13697b;
                synchronized (mVar) {
                    try {
                        n nVar = (n) mVar.f16289e.get(i9);
                        if (nVar == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i9);
                            return true;
                        }
                        mVar.f16289e.remove(i9);
                        mVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            nVar.b(new l("Not supported by GmsCore", null));
                            return true;
                        }
                        switch (nVar.f16295e) {
                            case 0:
                                if (data.getBoolean("ack", false)) {
                                    nVar.c(null);
                                    return true;
                                }
                                nVar.b(new l("Invalid response to one way request", null));
                                return true;
                            default:
                                Bundle bundle = data.getBundle("data");
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                nVar.c(bundle);
                                return true;
                        }
                    } finally {
                    }
                }
        }
    }
}
