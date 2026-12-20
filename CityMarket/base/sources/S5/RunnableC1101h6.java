package S5;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.internal.measurement.Q6;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: renamed from: S5.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1101h6 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f7362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f7364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1109i6 f7365d;

    public RunnableC1101h6(C1109i6 c1109i6, String str, String str2, Bundle bundle) {
        this.f7362a = str;
        this.f7363b = str2;
        this.f7364c = bundle;
        Objects.requireNonNull(c1109i6);
        this.f7365d = c1109i6;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        p6 p6Var = this.f7365d.f7384a;
        Q6 q10 = p6Var.f0().q(null, C1198v2.f7699S0) ? p6Var.f7515k : Q6.f17649a;
        z6 z6VarL0 = p6Var.l0();
        p6Var.d().getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p6Var.d().getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Bundle bundle = this.f7364c;
        String str = this.f7362a;
        C cQ = z6VarL0.Q(str, this.f7363b, bundle, "auto", jCurrentTimeMillis, jElapsedRealtime, false, q10);
        C3247p.h(cQ);
        p6Var.h(cQ, str);
    }
}
