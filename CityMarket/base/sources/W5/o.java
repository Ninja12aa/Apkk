package W5;

import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class o<T> implements InterfaceC1242g, InterfaceC1241f, InterfaceC1240e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f8924a = new CountDownLatch(1);

    private o() {
    }

    public /* synthetic */ o(byte[] bArr) {
    }

    @Override // W5.InterfaceC1240e
    public final void b() {
        this.f8924a.countDown();
    }

    @Override // W5.InterfaceC1241f
    public final void onFailure(@NonNull Exception exc) {
        this.f8924a.countDown();
    }

    @Override // W5.InterfaceC1242g
    public final void onSuccess(T t10) {
        this.f8924a.countDown();
    }
}
