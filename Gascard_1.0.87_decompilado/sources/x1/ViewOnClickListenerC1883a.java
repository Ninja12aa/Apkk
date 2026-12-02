package x1;

import android.view.View;
import java.lang.ref.WeakReference;
import y1.C1921c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1883a implements View.OnClickListener {

    /* renamed from: H, reason: collision with root package name */
    public C1921c f13999H;

    /* renamed from: L, reason: collision with root package name */
    public WeakReference f14000L;

    /* renamed from: M, reason: collision with root package name */
    public WeakReference f14001M;

    /* renamed from: Q, reason: collision with root package name */
    public View.OnClickListener f14002Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f14003X;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (!R1.a.b(this)) {
            try {
                G5.i.f("view", view);
                View.OnClickListener onClickListener = this.f14002Q;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
                View view2 = (View) this.f14001M.get();
                View view3 = (View) this.f14000L.get();
                if (view2 != null && view3 != null) {
                    C1921c c1921c = this.f13999H;
                    G5.i.d("null cannot be cast to non-null type com.facebook.appevents.codeless.internal.EventBinding", c1921c);
                    c.c(c1921c, view2, view3);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
