package B0;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.reflect.Field;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d0 implements View.OnAttachStateChangeListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f544H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f545L;

    public /* synthetic */ d0(int i6, Object obj) {
        this.f544H = i6;
        this.f545L = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i6 = this.f544H;
        Object obj = this.f545L;
        switch (i6) {
            case 0:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                Field field = n0.z.f12105a;
                n0.r.c(view2);
                return;
            case 1:
                view.getViewTreeObserver().addOnDrawListener((io.sentry.android.core.internal.util.i) obj);
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f544H) {
            case 0:
                return;
            case 1:
                view.removeOnAttachStateChangeListener(this);
                return;
            case 2:
                m.e eVar = (m.e) this.f545L;
                ViewTreeObserver viewTreeObserver = eVar.f11614q0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eVar.f11614q0 = view.getViewTreeObserver();
                    }
                    eVar.f11614q0.removeGlobalOnLayoutListener(eVar.f11600b0);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            default:
                m.q qVar = (m.q) this.f545L;
                ViewTreeObserver viewTreeObserver2 = qVar.h0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        qVar.h0 = view.getViewTreeObserver();
                    }
                    qVar.h0.removeGlobalOnLayoutListener(qVar.f11689b0);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
