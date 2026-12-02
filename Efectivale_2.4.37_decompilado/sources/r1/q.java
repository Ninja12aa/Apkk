package r1;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.internal.zacs;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class q implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f14505b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q(s sVar) {
        this.f14505b = sVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zacs zacsVar;
        zacsVar = this.f14505b.f14515j;
        zacsVar.b(new ConnectionResult(4));
    }
}
