package androidx.fragment.app;

import E0.V;
import android.view.View;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: FragmentTransitionImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class H implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14948e;

    public H(I i10, int i11, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.f14944a = i11;
        this.f14945b = arrayList;
        this.f14946c = arrayList2;
        this.f14947d = arrayList3;
        this.f14948e = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (int i10 = 0; i10 < this.f14944a; i10++) {
            View view = (View) this.f14945b.get(i10);
            String str = (String) this.f14946c.get(i10);
            WeakHashMap<View, V> weakHashMap = E0.L.f1469a;
            E0.L.d.v(view, str);
            E0.L.d.v((View) this.f14947d.get(i10), (String) this.f14948e.get(i10));
        }
    }
}
