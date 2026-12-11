package n;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final class u0 implements View.OnClickListener {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11214S = 0;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f11215T;

    public u0(A0 a02) {
        this.f11215T = a02;
        a02.f11009a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f11214S) {
            case 0:
                w0 w0Var = ((Toolbar) this.f11215T).f5469F0;
                MenuItemC1571j menuItemC1571j = w0Var == null ? null : w0Var.f11229T;
                if (menuItemC1571j != null) {
                    menuItemC1571j.collapseActionView();
                    break;
                }
                break;
            default:
                A0 a02 = (A0) this.f11215T;
                if (a02.f11018k != null) {
                    a02.getClass();
                    break;
                }
                break;
        }
    }

    public u0(Toolbar toolbar) {
        this.f11215T = toolbar;
    }
}
