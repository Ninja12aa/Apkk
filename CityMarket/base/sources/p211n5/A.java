package p211n5;

import G5.q;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import p275r5.C3247p;
import p355w5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Messenger f33594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public B f33595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque f33596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SparseArray f33597e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ G f33598f;

    public /* synthetic */ A(G g10, byte[] bArr) {
        Objects.requireNonNull(g10);
        this.f33598f = g10;
        this.f33593a = 0;
        this.f33594b = new Messenger(new q(Looper.getMainLooper(), new Handler.Callback() { // from class: n5.z
            @Override // android.os.Handler.Callback
            public final /* synthetic */ boolean handleMessage(Message message) {
                int i10 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 30);
                    sb2.append("Received response to request: ");
                    sb2.append(i10);
                    Log.d("MessengerIpcClient", sb2.toString());
                }
                A a10 = this.f33665a;
                synchronized (a10) {
                    try {
                        SparseArray sparseArray = a10.f33597e;
                        D d10 = (D) sparseArray.get(i10);
                        if (d10 == null) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 39);
                            sb3.append("Received response for unknown request: ");
                            sb3.append(i10);
                            Log.w("MessengerIpcClient", sb3.toString());
                            return true;
                        }
                        sparseArray.remove(i10);
                        a10.d();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            d10.d(new E(4, "Not supported by GmsCore", null));
                            return true;
                        }
                        d10.b(data);
                        return true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }));
        this.f33596d = new ArrayDeque();
        this.f33597e = new SparseArray();
    }

    public final synchronized boolean a(D d10) {
        int i10 = this.f33593a;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f33596d.add(d10);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.f33596d.add(d10);
            this.f33598f.f33607b.execute(new w(this));
            return true;
        }
        this.f33596d.add(d10);
        C3247p.k(this.f33593a == 0);
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Starting bind to GmsCore");
        }
        this.f33593a = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            a aVarB = a.b();
            G g10 = this.f33598f;
            if (aVarB.a(g10.f33606a, intent, this, 1)) {
                g10.f33607b.schedule(new Runnable() { // from class: n5.u
                    @Override // java.lang.Runnable
                    public final void run() {
                        A a10 = this.f33658a;
                        synchronized (a10) {
                            if (a10.f33593a == 1) {
                                a10.b(1, "Timed out while binding");
                            }
                        }
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                b(0, "Unable to bind to service");
            }
        } catch (SecurityException e10) {
            c(0, "Unable to bind to service", e10);
        }
        return true;
    }

    public final synchronized void b(int i10, String str) {
        c(i10, str, null);
    }

    public final synchronized void c(int i10, String str, SecurityException securityException) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Disconnected: ".concat(String.valueOf(str)));
            }
            int i11 = this.f33593a;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.f33593a = 4;
                return;
            }
            if (Log.isLoggable("MessengerIpcClient", 2)) {
                Log.v("MessengerIpcClient", "Unbinding service");
            }
            this.f33593a = 4;
            a.b().c(this.f33598f.f33606a, this);
            E e10 = new E(i10, str, securityException);
            ArrayDeque arrayDeque = this.f33596d;
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((D) it.next()).d(e10);
            }
            arrayDeque.clear();
            int i12 = 0;
            while (true) {
                SparseArray sparseArray = this.f33597e;
                if (i12 >= sparseArray.size()) {
                    sparseArray.clear();
                    return;
                } else {
                    ((D) sparseArray.valueAt(i12)).d(e10);
                    i12++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        try {
            if (this.f33593a == 2 && this.f33596d.isEmpty() && this.f33597e.size() == 0) {
                if (Log.isLoggable("MessengerIpcClient", 2)) {
                    Log.v("MessengerIpcClient", "Finished handling requests, unbinding");
                }
                this.f33593a = 3;
                a.b().c(this.f33598f.f33606a, this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service connected");
        }
        this.f33598f.f33607b.execute(new Runnable() { // from class: n5.v
            @Override // java.lang.Runnable
            public final void run() {
                IBinder iBinder2 = iBinder;
                A a10 = this.f33659a;
                synchronized (a10) {
                    if (iBinder2 == null) {
                        a10.b(0, "Null service connection");
                        return;
                    }
                    try {
                        a10.f33595c = new B(iBinder2);
                        a10.f33593a = 2;
                        a10.f33598f.f33607b.execute(new w(a10));
                    } catch (RemoteException e10) {
                        a10.b(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("MessengerIpcClient", 2)) {
            Log.v("MessengerIpcClient", "Service disconnected");
        }
        this.f33598f.f33607b.execute(new Runnable() { // from class: n5.x
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f33662a.b(2, "Service disconnected");
            }
        });
    }
}
