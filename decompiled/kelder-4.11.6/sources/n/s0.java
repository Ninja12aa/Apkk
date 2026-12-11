package n;

import androidx.appcompat.widget.Toolbar;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f11211S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Toolbar f11212T;

    public /* synthetic */ s0(Toolbar toolbar, int i5) {
        this.f11211S = i5;
        this.f11212T = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f11211S) {
            case 0:
                w0 w0Var = this.f11212T.f5469F0;
                MenuItemC1571j menuItemC1571j = w0Var == null ? null : w0Var.f11229T;
                if (menuItemC1571j != null) {
                    menuItemC1571j.collapseActionView();
                    break;
                }
                break;
            default:
                this.f11212T.l();
                break;
        }
    }
}
