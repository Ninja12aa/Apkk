package u2;

import android.view.View;
import android.widget.AdapterView;
import java.lang.ref.WeakReference;
import v2.C1385a;

/* loaded from: classes.dex */
public final class b implements AdapterView.OnItemClickListener {

    /* renamed from: a, reason: collision with root package name */
    public C1385a f16488a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f16489b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f16490c;

    /* renamed from: d, reason: collision with root package name */
    public AdapterView.OnItemClickListener f16491d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16492e;

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i9, long j9) {
        kotlin.jvm.internal.k.f(view, "view");
        AdapterView.OnItemClickListener onItemClickListener = this.f16491d;
        if (onItemClickListener != null) {
            onItemClickListener.onItemClick(adapterView, view, i9, j9);
        }
        View view2 = (View) this.f16490c.get();
        AdapterView adapterView2 = (AdapterView) this.f16489b.get();
        if (view2 == null || adapterView2 == null) {
            return;
        }
        c.c(this.f16488a, view2, adapterView2);
    }
}
