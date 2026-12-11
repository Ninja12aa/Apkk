package B2;

import java.util.concurrent.CountDownLatch;
import k3.AbstractC1497j;
import k3.InterfaceC1490c;
import k3.InterfaceC1491d;
import k3.InterfaceC1492e;
import k3.InterfaceC1493f;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements InterfaceC1491d, InterfaceC1493f, InterfaceC1492e, InterfaceC1490c {

    /* renamed from: S, reason: collision with root package name */
    public final CountDownLatch f345S;

    @Override // k3.InterfaceC1490c
    public void onCanceled() {
        this.f345S.countDown();
    }

    @Override // k3.InterfaceC1491d
    public void onComplete(AbstractC1497j abstractC1497j) {
        this.f345S.countDown();
    }

    @Override // k3.InterfaceC1492e
    public void onFailure(Exception exc) {
        this.f345S.countDown();
    }

    @Override // k3.InterfaceC1493f
    public void onSuccess(Object obj) {
        this.f345S.countDown();
    }
}
