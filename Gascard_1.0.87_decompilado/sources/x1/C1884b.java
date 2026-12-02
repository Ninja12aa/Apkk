package x1;

import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;
import y1.C1921c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: x1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1884b implements AdapterView.OnItemClickListener {

    /* renamed from: H, reason: collision with root package name */
    public C1921c f14004H;

    /* renamed from: L, reason: collision with root package name */
    public WeakReference f14005L;

    /* renamed from: M, reason: collision with root package name */
    public WeakReference f14006M;

    /* renamed from: Q, reason: collision with root package name */
    public AdapterView.OnItemClickListener f14007Q;

    /* renamed from: X, reason: collision with root package name */
    public boolean f14008X;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        G5.i.f("view", view);
        AdapterView.OnItemClickListener onItemClickListener = this.f14007Q;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i6, j);
        }
        View view2 = (View) this.f14006M.get();
        AdapterView adapterView2 = (AdapterView) this.f14005L.get();
        if (view2 != null && adapterView2 != null) {
            c.c(this.f14004H, view2, adapterView2);
        }
    }
}
