package u2;

import android.view.View;
import java.lang.ref.WeakReference;
import v2.C1385a;

/* renamed from: u2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1281a implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public C1385a f16483a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f16484b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f16485c;

    /* renamed from: d, reason: collision with root package name */
    public View.OnClickListener f16486d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16487e;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(view, "view");
            View.OnClickListener onClickListener = this.f16486d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            View view2 = (View) this.f16485c.get();
            View view3 = (View) this.f16484b.get();
            if (view2 == null || view3 == null) {
                return;
            }
            C1385a c1385a = this.f16483a;
            kotlin.jvm.internal.k.d(c1385a, "null cannot be cast to non-null type com.facebook.appevents.codeless.internal.EventBinding");
            c.c(c1385a, view2, view3);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
