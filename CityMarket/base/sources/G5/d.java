package G5;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import p211n5.t;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC3239h {
    public d(Context context, Looper looper, C3236e c3236e, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, 457, c3236e, interfaceC3189e, interfaceC3207n);
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String A() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override // p275r5.AbstractC3234c
    public final boolean D() {
        return true;
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 261200000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        return iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new e(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return t.f33657b;
    }

    @Override // p275r5.AbstractC3234c
    @NonNull
    public final String z() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }
}
