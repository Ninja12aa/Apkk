package B2;

import B.C0009c0;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import r3.I;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f356S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ o f357T;

    public /* synthetic */ m(o oVar, int i5) {
        this.f356S = i5;
        this.f357T = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f356S) {
            case 0:
                break;
            case 1:
                o oVar = this.f357T;
                synchronized (oVar) {
                    if (oVar.f359a == 1) {
                        oVar.a("Timed out while binding");
                    }
                }
                return;
            default:
                this.f357T.a("Service disconnected");
                return;
        }
        while (true) {
            o oVar2 = this.f357T;
            synchronized (oVar2) {
                try {
                    if (oVar2.f359a != 2) {
                        return;
                    }
                    if (oVar2.f362d.isEmpty()) {
                        oVar2.c();
                        return;
                    }
                    p pVar = (p) oVar2.f362d.poll();
                    oVar2.f363e.put(pVar.f365a, pVar);
                    ((ScheduledExecutorService) oVar2.f364f.f375U).schedule(new I(1, oVar2, pVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(pVar)));
                    }
                    q qVar = oVar2.f364f;
                    Messenger messenger = oVar2.f360b;
                    int i5 = pVar.f367c;
                    Context context = (Context) qVar.f374T;
                    Message obtain = Message.obtain();
                    obtain.what = i5;
                    obtain.arg1 = pVar.f365a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", pVar.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, pVar.f368d);
                    obtain.setData(bundle);
                    try {
                        C0009c0 c0009c0 = oVar2.f361c;
                        Messenger messenger2 = (Messenger) c0009c0.f192T;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            h hVar = (h) c0009c0.f193U;
                            if (hVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = hVar.f341S;
                            messenger3.getClass();
                            messenger3.send(obtain);
                        }
                    } catch (RemoteException e6) {
                        oVar2.a(e6.getMessage());
                    }
                } finally {
                }
            }
        }
    }
}
