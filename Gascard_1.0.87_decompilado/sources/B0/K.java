package B0;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K implements View.OnAttachStateChangeListener {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f418H = 0;

    /* renamed from: L, reason: collision with root package name */
    public final Object f419L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f420M;

    public K(L l4, f0 f0Var) {
        this.f420M = l4;
        this.f419L = f0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        IBinder iBinder;
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f418H) {
            case 0:
                f0 f0Var = (f0) this.f419L;
                C c6 = f0Var.f557c;
                f0Var.k();
                C0052o.i((ViewGroup) c6.f392z0.getParent(), ((L) this.f420M).f421H).h();
                return;
            case 1:
                G5.i.f("view", view);
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f420M).get();
                if (activity != null && (window = activity.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                    iBinder = attributes.token;
                } else {
                    iBinder = null;
                }
                if (activity != null && iBinder != null) {
                    ((Z0.i) this.f419L).c(iBinder, activity);
                    return;
                }
                return;
            default:
                View view2 = (View) this.f419L;
                view2.getViewTreeObserver().addOnDrawListener(new io.flutter.plugin.platform.F(view2, new io.flutter.plugin.platform.E(0, this)));
                view2.removeOnAttachStateChangeListener(this);
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f418H) {
            case 0:
                return;
            case 1:
                G5.i.f("view", view);
                return;
            default:
                return;
        }
    }

    public K(U2.f fVar, io.flutter.plugin.platform.p pVar) {
        this.f419L = fVar;
        this.f420M = pVar;
    }

    public K(Z0.i iVar, Activity activity) {
        G5.i.f("sidecarCompat", iVar);
        this.f419L = iVar;
        this.f420M = new WeakReference(activity);
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
