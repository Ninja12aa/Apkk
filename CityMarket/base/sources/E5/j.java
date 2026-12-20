package E5;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import okhttp3.internal.ws.WebSocketProtocol;
import p227o5.C3127d;
import p259q5.InterfaceC3189e;
import p259q5.InterfaceC3207n;
import p275r5.AbstractC3239h;
import p275r5.C3236e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.0 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC3239h<g> {
    public j(Context context, Looper looper, C3236e c3236e, InterfaceC3189e interfaceC3189e, InterfaceC3207n interfaceC3207n) {
        super(context, looper, WebSocketProtocol.PAYLOAD_SHORT, c3236e, interfaceC3189e, interfaceC3207n);
    }

    @Override // p275r5.AbstractC3234c
    public final String A() {
        return "com.google.android.gms.auth.api.phone.service.SmsRetrieverApiService.START";
    }

    @Override // p275r5.AbstractC3234c, p5.a.f
    public final int l() {
        return 12451000;
    }

    @Override // p275r5.AbstractC3234c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
        return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new h(iBinder);
    }

    @Override // p275r5.AbstractC3234c
    public final C3127d[] u() {
        return d.f1664b;
    }

    @Override // p275r5.AbstractC3234c
    public final String z() {
        return "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService";
    }
}
