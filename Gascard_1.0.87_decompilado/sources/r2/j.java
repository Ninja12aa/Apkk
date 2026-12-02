package r2;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import io.sentry.util.q;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12514H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ l f12515L;

    public /* synthetic */ j(l lVar, int i6) {
        this.f12514H = i6;
        this.f12515L = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12514H) {
            case 0:
                break;
            case 1:
                l lVar = this.f12515L;
                synchronized (lVar) {
                    if (lVar.f12517a == 1) {
                        lVar.a("Timed out while binding");
                    }
                }
                return;
            default:
                this.f12515L.a("Service disconnected");
                return;
        }
        while (true) {
            l lVar2 = this.f12515L;
            synchronized (lVar2) {
                try {
                    if (lVar2.f12517a == 2) {
                        if (lVar2.f12520d.isEmpty()) {
                            lVar2.c();
                            return;
                        }
                        m mVar = (m) lVar2.f12520d.poll();
                        lVar2.f12521e.put(mVar.f12523a, mVar);
                        ((ScheduledExecutorService) lVar2.f12522f.f12533c).schedule(new K.h(lVar2, 10, mVar), 30L, TimeUnit.SECONDS);
                        if (Log.isLoggable("MessengerIpcClient", 3)) {
                            Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(mVar)));
                        }
                        o oVar = lVar2.f12522f;
                        Messenger messenger = lVar2.f12518b;
                        int i6 = mVar.f12525c;
                        Context context = (Context) oVar.f12532b;
                        Message obtain = Message.obtain();
                        obtain.what = i6;
                        obtain.arg1 = mVar.f12523a;
                        obtain.replyTo = messenger;
                        Bundle bundle = new Bundle();
                        bundle.putBoolean("oneWay", mVar.a());
                        bundle.putString("pkg", context.getPackageName());
                        bundle.putBundle("data", mVar.f12526d);
                        obtain.setData(bundle);
                        try {
                            q qVar = lVar2.f12519c;
                            Messenger messenger2 = (Messenger) qVar.f10417L;
                            if (messenger2 != null) {
                                messenger2.send(obtain);
                            } else {
                                g gVar = (g) qVar.f10418M;
                                if (gVar != null) {
                                    Messenger messenger3 = gVar.f12506H;
                                    messenger3.getClass();
                                    messenger3.send(obtain);
                                } else {
                                    throw new IllegalStateException("Both messengers are null");
                                }
                            }
                        } catch (RemoteException e5) {
                            lVar2.a(e5.getMessage());
                        }
                    } else {
                        return;
                    }
                } finally {
                }
            }
        }
    }
}
