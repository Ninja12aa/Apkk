package L4;

import B.RunnableC0004c;
import E1.i;
import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.plugin.common.a f1926a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f1927b = new Handler(Looper.getMainLooper());

    public b(io.flutter.plugin.common.a aVar) {
        this.f1926a = aVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void a(Object obj) {
        this.f1927b.post(new RunnableC0004c(this, 12, obj));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void b() {
        io.flutter.plugin.common.a aVar = this.f1926a;
        Objects.requireNonNull(aVar);
        this.f1927b.post(new A.d(13, aVar));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void c(String str, String str2, Object obj) {
        this.f1927b.post(new i(this, str, str2, obj, 3));
    }
}
