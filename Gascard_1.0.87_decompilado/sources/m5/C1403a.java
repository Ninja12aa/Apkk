package m5;

import io.flutter.plugin.common.MethodChannel;
import java.util.concurrent.CountDownLatch;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: m5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1403a implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f11756a;

    public C1403a(CountDownLatch countDownLatch) {
        this.f11756a = countDownLatch;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void a(Object obj) {
        this.f11756a.countDown();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void b() {
        this.f11756a.countDown();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void c(String str, String str2, Object obj) {
        this.f11756a.countDown();
    }
}
