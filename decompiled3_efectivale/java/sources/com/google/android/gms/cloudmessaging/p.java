package com.google.android.gms.cloudmessaging;

import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class p {

    /* renamed from: a, reason: collision with root package name */
    private final Messenger f6998a;

    /* renamed from: b, reason: collision with root package name */
    private final zzd f6999b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(IBinder iBinder) {
        String str;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f6998a = new Messenger(iBinder);
            this.f6999b = null;
        } else {
            if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
                this.f6999b = new zzd(iBinder);
                this.f6998a = null;
                return;
            }
            String valueOf = String.valueOf(interfaceDescriptor);
            if (valueOf.length() != 0) {
                str = "Invalid interface descriptor: ".concat(valueOf);
            } else {
                str = new String("Invalid interface descriptor: ");
            }
            Log.w("MessengerIpcClient", str);
            throw new RemoteException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(Message message) {
        Messenger messenger = this.f6998a;
        if (messenger != null) {
            messenger.send(message);
            return;
        }
        zzd zzdVar = this.f6999b;
        if (zzdVar != null) {
            zzdVar.d(message);
            return;
        }
        throw new IllegalStateException("Both messengers are null");
    }
}
