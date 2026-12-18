package r1;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zacs;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f14502b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(s sVar) {
        this.f14502b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zacs zacsVar;
        zacsVar = this.f14502b.f14512j;
        zacsVar.b(new ConnectionResult(4));
    }
}
