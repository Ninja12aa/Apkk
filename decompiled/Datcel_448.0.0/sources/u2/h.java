package u2;

import android.view.MotionEvent;
import android.view.View;
import java.lang.ref.WeakReference;
import v2.C1385a;
import v2.C1389e;

/* loaded from: classes.dex */
public final class h implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final C1385a f16515a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f16516b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakReference f16517c;

    /* renamed from: d, reason: collision with root package name */
    public final View.OnTouchListener f16518d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16519e = true;

    public h(C1385a c1385a, View view, View view2) {
        this.f16515a = c1385a;
        this.f16516b = new WeakReference(view2);
        this.f16517c = new WeakReference(view);
        this.f16518d = C1389e.f(view2);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        kotlin.jvm.internal.k.f(view, "view");
        kotlin.jvm.internal.k.f(motionEvent, "motionEvent");
        View view2 = (View) this.f16517c.get();
        View view3 = (View) this.f16516b.get();
        if (view2 != null && view3 != null && motionEvent.getAction() == 1) {
            c.c(this.f16515a, view2, view3);
        }
        View.OnTouchListener onTouchListener = this.f16518d;
        return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
    }
}
