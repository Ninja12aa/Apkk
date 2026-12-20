package S5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U2 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p6 f7105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7107c;

    public U2(p6 p6Var) {
        C3247p.h(p6Var);
        this.f7105a = p6Var;
    }

    public final void a() {
        p6 p6Var = this.f7105a;
        p6Var.m0();
        p6Var.e().g();
        p6Var.e().g();
        if (this.f7106b) {
            p6Var.c().f7003n.a("Unregistering connectivity change receiver");
            this.f7106b = false;
            this.f7107c = false;
            try {
                p6Var.f7517m.f7575a.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                p6Var.c().f6995f.b(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        p6 p6Var = this.f7105a;
        p6Var.m0();
        String action = intent.getAction();
        p6Var.c().f7003n.b(action, "NetworkBroadcastReceiver received action");
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            p6Var.c().f6998i.b(action, "NetworkBroadcastReceiver received unknown action");
            return;
        }
        S2 s10 = p6Var.f7506b;
        p6.V(s10);
        boolean zL = s10.l();
        if (this.f7107c != zL) {
            this.f7107c = zL;
            p6Var.e().q(new T2(this, zL));
        }
    }
}
