package e;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.M;
import androidx.lifecycle.W;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements R4.a {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f8468S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ M f8469T;

    public /* synthetic */ d(M m6, int i5) {
        this.f8468S = i5;
        this.f8469T = m6;
    }

    @Override // R4.a
    public final Object invoke() {
        switch (this.f8468S) {
            case 0:
                this.f8469T.reportFullyDrawn();
                return F4.p.f1660a;
            case 1:
                return m.b(this.f8469T);
            case 2:
                S0.a aVar = new S0.a();
                this.f8469T.getNavigationEventDispatcher().a(aVar);
                return aVar;
            case 3:
                M m6 = this.f8469T;
                return new W(m6.getApplication(), m6, m6.getIntent() != null ? m6.getIntent().getExtras() : null);
            default:
                M m7 = this.f8469T;
                w wVar = new w(new RunnableC1277b(m7, 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (kotlin.jvm.internal.l.a(Looper.myLooper(), Looper.getMainLooper())) {
                        m7.getLifecycle().a(new e(0, wVar, m7));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new c(0, m7, wVar));
                    }
                }
                return wVar;
        }
    }
}
