package Q3;

import U.InterfaceC0289n;
import U.q0;
import android.view.View;

/* loaded from: classes.dex */
public final class b implements InterfaceC0289n {

    /* renamed from: a, reason: collision with root package name */
    public int f5429a;

    /* renamed from: b, reason: collision with root package name */
    public final View f5430b;

    /* renamed from: c, reason: collision with root package name */
    public int f5431c;

    public b(View view) {
        this.f5430b = view;
    }

    @Override // U.InterfaceC0289n
    public q0 i(View view, q0 q0Var) {
        int i9 = q0Var.f6712a.f(519).f4121b;
        View view2 = this.f5430b;
        int i10 = this.f5429a;
        if (i10 >= 0) {
            view2.getLayoutParams().height = i10 + i9;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.f5431c + i9, view2.getPaddingRight(), view2.getPaddingBottom());
        return q0Var;
    }

    public b(View view, int i9, int i10) {
        this.f5429a = i9;
        this.f5430b = view;
        this.f5431c = i10;
    }
}
