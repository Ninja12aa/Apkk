package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private int f3045a;

    /* renamed from: b, reason: collision with root package name */
    private int f3046b;

    public m(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f3045a | this.f3046b;
    }

    public void b(View view, View view2, int i6) {
        c(view, view2, i6, 0);
    }

    public void c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f3046b = i6;
        } else {
            this.f3045a = i6;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i6) {
        if (i6 == 1) {
            this.f3046b = 0;
        } else {
            this.f3045a = 0;
        }
    }
}
