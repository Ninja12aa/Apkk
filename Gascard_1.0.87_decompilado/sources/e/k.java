package e;

import B0.H;
import U1.y;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.T;
import kotlin.jvm.functions.Function0;
import s5.C1686n;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k extends G5.j implements Function0 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7212H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ H f7213L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(H h6, int i6) {
        super(0);
        this.f7212H = i6;
        this.f7213L = h6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Bundle bundle;
        switch (this.f7212H) {
            case 0:
                H h6 = this.f7213L;
                Application application = h6.getApplication();
                if (h6.getIntent() != null) {
                    bundle = h6.getIntent().getExtras();
                } else {
                    bundle = null;
                }
                return new T(application, h6, bundle);
            case 1:
                this.f7213L.reportFullyDrawn();
                return C1686n.f12852a;
            case 2:
                H h7 = this.f7213L;
                return new n(h7.f7219Y, new k(h7, 1));
            default:
                H h8 = this.f7213L;
                w wVar = new w(new RunnableC0912d(h8, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!G5.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new y(h8, 2, wVar));
                    } else {
                        h8.f6331H.a(new C0914f(wVar, h8));
                    }
                }
                return wVar;
        }
    }
}
