package t3;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import r0.RunnableC1185c;

/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16283a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f16284b;

    public /* synthetic */ l(m mVar, int i9) {
        this.f16283a = i9;
        this.f16284b = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f16283a) {
            case 0:
                break;
            case 1:
                m mVar = this.f16284b;
                synchronized (mVar) {
                    if (mVar.f16285a == 1) {
                        mVar.a("Timed out while binding");
                    }
                }
                return;
            default:
                this.f16284b.a("Service disconnected");
                return;
        }
        while (true) {
            m mVar2 = this.f16284b;
            synchronized (mVar2) {
                try {
                    if (mVar2.f16285a != 2) {
                        return;
                    }
                    if (mVar2.f16288d.isEmpty()) {
                        mVar2.c();
                        return;
                    }
                    n nVar = (n) mVar2.f16288d.poll();
                    mVar2.f16289e.put(nVar.f16291a, nVar);
                    ((ScheduledExecutorService) mVar2.f16290f.f16300d).schedule(new RunnableC1185c(mVar2, nVar, 2), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(nVar)));
                    }
                    o oVar = mVar2.f16290f;
                    Messenger messenger = mVar2.f16286b;
                    int i9 = nVar.f16293c;
                    Context context = (Context) oVar.f16299c;
                    Message obtain = Message.obtain();
                    obtain.what = i9;
                    obtain.arg1 = nVar.f16291a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", nVar.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", nVar.f16294d);
                    obtain.setData(bundle);
                    try {
                        l5.g gVar = mVar2.f16287c;
                        Messenger messenger2 = (Messenger) gVar.f14178b;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            h hVar = (h) gVar.f14179c;
                            if (hVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = hVar.f16274a;
                            messenger3.getClass();
                            messenger3.send(obtain);
                        }
                    } catch (RemoteException e9) {
                        mVar2.a(e9.getMessage());
                    }
                } finally {
                }
            }
        }
    }
}
