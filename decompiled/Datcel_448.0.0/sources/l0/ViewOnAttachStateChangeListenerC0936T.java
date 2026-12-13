package l0;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import java.util.WeakHashMap;

/* renamed from: l0.T, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0936T implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13825a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13826b;

    public /* synthetic */ ViewOnAttachStateChangeListenerC0936T(Object obj, int i9) {
        this.f13825a = i9;
        this.f13826b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager;
        Object obj = this.f13826b;
        switch (this.f13825a) {
            case 0:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = U.L.f6624a;
                U.B.c(view2);
                break;
            case 1:
                l4.n nVar = (l4.n) obj;
                if (nVar.f14082H != null && (accessibilityManager = nVar.f14081G) != null) {
                    WeakHashMap weakHashMap2 = U.L.f6624a;
                    if (nVar.isAttachedToWindow()) {
                        accessibilityManager.addTouchExplorationStateChangeListener(new V.b(nVar.f14082H));
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f13825a) {
            case 0:
                break;
            case 1:
                l4.n nVar = (l4.n) this.f13826b;
                e3.g gVar = nVar.f14082H;
                if (gVar != null && (accessibilityManager = nVar.f14081G) != null) {
                    accessibilityManager.removeTouchExplorationStateChangeListener(new V.b(gVar));
                    break;
                }
                break;
            case 2:
                p.f fVar = (p.f) this.f13826b;
                ViewTreeObserver viewTreeObserver = fVar.f14784K;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        fVar.f14784K = view.getViewTreeObserver();
                    }
                    fVar.f14784K.removeGlobalOnLayoutListener(fVar.f14794v);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                p.C c3 = (p.C) this.f13826b;
                ViewTreeObserver viewTreeObserver2 = c3.f14731B;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        c3.f14731B = view.getViewTreeObserver();
                    }
                    c3.f14731B.removeGlobalOnLayoutListener(c3.f14744v);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
