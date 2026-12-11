package g3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: g3.d0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1357d0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final N1 f9510a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9511b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9512c;

    public C1357d0(N1 n12) {
        F2.C.h(n12);
        this.f9510a = n12;
    }

    public final void a() {
        N1 n12 = this.f9510a;
        n12.l0();
        n12.k().C();
        n12.k().C();
        if (this.f9511b) {
            n12.f().f9403f0.a("Unregistering connectivity change receiver");
            this.f9511b = false;
            this.f9512c = false;
            try {
                n12.f9229d0.f9708S.unregisterReceiver(this);
            } catch (IllegalArgumentException e6) {
                n12.f().f9395X.b(e6, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        N1 n12 = this.f9510a;
        n12.l0();
        String action = intent.getAction();
        n12.f().f9403f0.b(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            n12.f().f9398a0.b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        C1351b0 c1351b0 = n12.f9219T;
        N1.T(c1351b0);
        boolean G5 = c1351b0.G();
        if (this.f9512c != G5) {
            this.f9512c = G5;
            n12.k().L(new A3.a(this, G5));
        }
    }
}
