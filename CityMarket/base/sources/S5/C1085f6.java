package S5;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.zzhc;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: S5.f6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1085f6 extends AbstractC1174s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p6 f7291e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085f6(p6 p6Var, X3 x10) {
        super(x10);
        Objects.requireNonNull(p6Var);
        this.f7291e = p6Var;
    }

    @Override // S5.AbstractC1174s
    public final void a() throws Throwable {
        p6 p6Var = this.f7291e;
        p6Var.e().g();
        com.google.android.gms.internal.measurement.G6 g10 = p6Var.f7507c;
        p6.V(g10);
        List listQ = g10.q(null, V5.t(zzhc.SGTM_CLIENT), 1);
        if (!listQ.isEmpty()) {
            String str = ((s6) listQ.get(0)).f7612b;
            p6Var.c().f7003n.b(str, "[sgtm] Processing next sGTM batch for app");
            p6Var.d().getClass();
            p6Var.f7503J = SystemClock.elapsedRealtime();
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            intent.setPackage(str);
            Context context = p6Var.f7517m.f7575a;
            if (Build.VERSION.SDK_INT < 34) {
                context.sendBroadcast(intent);
            } else {
                context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
            }
        }
        p6Var.G();
    }
}
