package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes.dex */
class u extends PopupWindow {

    /* renamed from: b, reason: collision with root package name */
    private static final boolean f1976b = false;

    /* renamed from: a, reason: collision with root package name */
    private boolean f1977a;

    public u(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        a(context, attributeSet, i10, i11);
    }

    private void a(Context context, AttributeSet attributeSet, int i10, int i11) {
        k1 v10 = k1.v(context, attributeSet, f.j.f27645i2, i10, i11);
        if (v10.s(f.j.f27655k2)) {
            b(v10.a(f.j.f27655k2, false));
        }
        setBackgroundDrawable(v10.g(f.j.f27650j2));
        v10.w();
    }

    private void b(boolean z10) {
        if (f1976b) {
            this.f1977a = z10;
        } else {
            androidx.core.widget.h.a(this, z10);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11) {
        if (f1976b && this.f1977a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i10, int i11, int i12, int i13) {
        if (f1976b && this.f1977a) {
            i11 -= view.getHeight();
        }
        super.update(view, i10, i11, i12, i13);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (f1976b && this.f1977a) {
            i11 -= view.getHeight();
        }
        super.showAsDropDown(view, i10, i11, i12);
    }
}
