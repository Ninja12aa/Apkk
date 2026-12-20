package S5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.V6;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class H6 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1178s3 f6907a;

    public H6(C1178s3 c1178s3) {
        this.f6907a = c1178s3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C1178s3 c1178s3 = this.f6907a;
        if (intent == null) {
            N2 n10 = c1178s3.f7580f;
            C1178s3.m(n10);
            n10.f6998i.a("App receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            N2 n11 = c1178s3.f7580f;
            C1178s3.m(n11);
            n11.f6998i.a("App receiver called with null action");
        } else if (action.hashCode() != 1279883384 || !action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
            N2 n12 = c1178s3.f7580f;
            C1178s3.m(n12);
            n12.f6998i.a("App receiver called with unknown action");
        } else {
            N2 n13 = c1178s3.f7580f;
            C1178s3.m(n13);
            n13.f7003n.a("[sgtm] App Receiver notified batches are available");
            V6 v10 = c1178s3.f7581g;
            C1178s3.m(v10);
            v10.q(new Runnable() { // from class: S5.G6
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f6888a.f6907a.t().l(((Long) C1198v2.f7674G.a(null)).longValue());
                }
            });
        }
    }
}
