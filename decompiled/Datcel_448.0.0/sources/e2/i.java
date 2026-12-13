package e2;

import android.app.Activity;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import io.flutter.plugin.platform.y;
import io.flutter.plugin.platform.z;
import java.lang.ref.WeakReference;
import l0.C0937U;
import l0.C0954m;
import l0.LayoutInflaterFactory2C0920C;

/* loaded from: classes.dex */
public final class i implements View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11520a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final Object f11521b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f11522c;

    public i(LayoutInflaterFactory2C0920C layoutInflaterFactory2C0920C, C0937U c0937u) {
        this.f11522c = layoutInflaterFactory2C0920C;
        this.f11521b = c0937u;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Window window;
        WindowManager.LayoutParams attributes;
        switch (this.f11520a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                view.removeOnAttachStateChangeListener(this);
                Activity activity = (Activity) ((WeakReference) this.f11522c).get();
                IBinder iBinder = (activity == null || (window = activity.getWindow()) == null || (attributes = window.getAttributes()) == null) ? null : attributes.token;
                if (activity != null && iBinder != null) {
                    ((j) this.f11521b).c(iBinder, activity);
                    break;
                }
                break;
            case 1:
                y yVar = new y(this, 0);
                View view2 = (View) this.f11521b;
                view2.getViewTreeObserver().addOnDrawListener(new z(view2, yVar));
                view2.removeOnAttachStateChangeListener(this);
                break;
            default:
                C0937U c0937u = (C0937U) this.f11521b;
                c0937u.k();
                C0954m.i((ViewGroup) c0937u.f13829c.f13984U.getParent(), ((LayoutInflaterFactory2C0920C) this.f11522c).f13742a).h();
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.f11520a) {
            case 0:
                kotlin.jvm.internal.k.f(view, "view");
                break;
        }
    }

    public i(View view, io.flutter.plugin.platform.l lVar) {
        this.f11521b = view;
        this.f11522c = lVar;
    }

    public i(j sidecarCompat, Activity activity) {
        kotlin.jvm.internal.k.f(sidecarCompat, "sidecarCompat");
        this.f11521b = sidecarCompat;
        this.f11522c = new WeakReference(activity);
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
