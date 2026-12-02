package Q4;

import io.sentry.flutter.SentryFlutterPlugin;
import kotlin.jvm.functions.Function0;
import o5.C1513b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3870H;

    public /* synthetic */ b(int i6) {
        this.f3870H = i6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f3870H) {
            case 0:
                return 33554432;
            case 1:
                return new Object();
            case 2:
                return SentryFlutterPlugin.a();
            case 3:
                return SentryFlutterPlugin.b();
            default:
                return new C1513b(1);
        }
    }
}
