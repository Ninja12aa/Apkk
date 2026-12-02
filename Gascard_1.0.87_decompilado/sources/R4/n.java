package R4;

import B.RunnableC0004c;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import kotlin.jvm.functions.Function1;
import s5.C1678f;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Function1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f3970H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ r f3971L;

    public /* synthetic */ n(r rVar, int i6) {
        this.f3970H = i6;
        this.f3971L = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3970H) {
            case 0:
                String str = (String) obj;
                G5.i.f("it", str);
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this.f3971L, 26, str));
                break;
            case 1:
                List list = (List) obj;
                G5.i.f("it", list);
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this.f3971L, 29, list));
                break;
            case 2:
                String str2 = (String) obj;
                G5.i.f("error", str2);
                new Handler(Looper.getMainLooper()).post(new RunnableC0004c(this.f3971L.f3977L, 24, str2));
                break;
            case 3:
                Integer num = (Integer) obj;
                num.intValue();
                this.f3971L.f3977L.N(t5.s.e(new C1678f("name", "torchState"), new C1678f("data", num)));
                break;
            default:
                Double d6 = (Double) obj;
                d6.doubleValue();
                this.f3971L.f3977L.N(t5.s.e(new C1678f("name", "zoomScaleState"), new C1678f("data", d6)));
                break;
        }
        return C1686n.f12852a;
    }
}
