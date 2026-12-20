package p211n5;

import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f33661a;

    public /* synthetic */ w(A a10) {
        this.f33661a = a10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        while (true) {
            final A a10 = this.f33661a;
            synchronized (a10) {
                try {
                    if (a10.f33593a != 2) {
                        return;
                    }
                    ArrayDeque arrayDeque = a10.f33596d;
                    if (arrayDeque.isEmpty()) {
                        a10.d();
                        return;
                    }
                    final D d10 = (D) arrayDeque.poll();
                    SparseArray sparseArray = a10.f33597e;
                    int i10 = d10.f33601a;
                    sparseArray.put(i10, d10);
                    a10.f33598f.f33607b.schedule(new Runnable() { // from class: n5.y
                        @Override // java.lang.Runnable
                        public final void run() {
                            D d11 = d10;
                            A a11 = a10;
                            int i11 = d11.f33601a;
                            synchronized (a11) {
                                SparseArray sparseArray2 = a11.f33597e;
                                D d12 = (D) sparseArray2.get(i11);
                                if (d12 != null) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 20);
                                    sb2.append("Timing out request: ");
                                    sb2.append(i11);
                                    Log.w("MessengerIpcClient", sb2.toString());
                                    sparseArray2.remove(i11);
                                    d12.d(new E(3, "Timed out waiting for response", null));
                                    a11.d();
                                }
                            }
                        }
                    }, 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(d10)));
                    }
                    G g10 = a10.f33598f;
                    Messenger messenger = a10.f33594b;
                    int i11 = d10.f33603c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i11;
                    messageObtain.arg1 = i10;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", d10.a());
                    bundle.putString("pkg", g10.f33606a.getPackageName());
                    bundle.putBundle("data", d10.f33604d);
                    messageObtain.setData(bundle);
                    try {
                        B b10 = a10.f33595c;
                        Messenger messenger2 = b10.f33599a;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            o oVar = b10.f33600b;
                            if (oVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            oVar.f33645a.send(messageObtain);
                        }
                    } catch (RemoteException e10) {
                        a10.b(2, e10.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
