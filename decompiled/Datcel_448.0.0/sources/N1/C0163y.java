package N1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: N1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0163y extends K {

    /* renamed from: a, reason: collision with root package name */
    public RecyclerView f4694a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f4695b = new a0(this);

    /* renamed from: c, reason: collision with root package name */
    public C0160v f4696c;

    /* renamed from: d, reason: collision with root package name */
    public C0160v f4697d;

    public static int b(View view, AbstractC0161w abstractC0161w) {
        return ((abstractC0161w.c(view) / 2) + abstractC0161w.e(view)) - ((abstractC0161w.l() / 2) + abstractC0161w.k());
    }

    public static View c(I i9, AbstractC0161w abstractC0161w) {
        int v9 = i9.v();
        View view = null;
        if (v9 == 0) {
            return null;
        }
        int l = (abstractC0161w.l() / 2) + abstractC0161w.k();
        int i10 = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < v9; i11++) {
            View u6 = i9.u(i11);
            int abs = Math.abs(((abstractC0161w.c(u6) / 2) + abstractC0161w.e(u6)) - l);
            if (abs < i10) {
                view = u6;
                i10 = abs;
            }
        }
        return view;
    }

    public final int[] a(I i9, View view) {
        int[] iArr = new int[2];
        if (i9.d()) {
            iArr[0] = b(view, d(i9));
        } else {
            iArr[0] = 0;
        }
        if (i9.e()) {
            iArr[1] = b(view, e(i9));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final AbstractC0161w d(I i9) {
        C0160v c0160v = this.f4697d;
        if (c0160v == null || ((I) c0160v.f4690b) != i9) {
            this.f4697d = new C0160v(i9, 0);
        }
        return this.f4697d;
    }

    public final AbstractC0161w e(I i9) {
        C0160v c0160v = this.f4696c;
        if (c0160v == null || ((I) c0160v.f4690b) != i9) {
            this.f4696c = new C0160v(i9, 1);
        }
        return this.f4696c;
    }

    public final void f() {
        I layoutManager;
        RecyclerView recyclerView = this.f4694a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        View c3 = layoutManager.e() ? c(layoutManager, e(layoutManager)) : layoutManager.d() ? c(layoutManager, d(layoutManager)) : null;
        if (c3 == null) {
            return;
        }
        int[] a2 = a(layoutManager, c3);
        int i9 = a2[0];
        if (i9 == 0 && a2[1] == 0) {
            return;
        }
        this.f4694a.Z(i9, a2[1], false);
    }
}
