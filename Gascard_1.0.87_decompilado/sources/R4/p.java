package R4;

import B.RunnableC0004c;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.functions.Function1;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3973H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f3974L;

    public /* synthetic */ p(io.flutter.plugin.common.a aVar, int i6) {
        this.f3973H = i6;
        this.f3974L = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3973H) {
            case 0:
                S4.d dVar = (S4.d) obj;
                G5.i.f("it", dVar);
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this.f3974L, 27, dVar));
                break;
            default:
                Exception exc = (Exception) obj;
                G5.i.f("it", exc);
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(exc, 28, this.f3974L));
                break;
        }
        return C1686n.f12852a;
    }
}
