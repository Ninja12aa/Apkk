package j4;

import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ C1478e f10334S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f10335T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ o f10336U;

    public m(o oVar, C1478e c1478e, MethodChannel.Result result) {
        this.f10336U = oVar;
        this.f10334S = c1478e;
        this.f10335T = result;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (o.f10344X) {
            o.a(this.f10336U, this.f10334S);
        }
        this.f10335T.success(null);
    }
}
