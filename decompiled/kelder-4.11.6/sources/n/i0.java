package n;

import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import m.MenuC1570i;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final class i0 extends AbstractC1596d0 implements InterfaceC1598e0 {

    /* renamed from: r0, reason: collision with root package name */
    public static final Method f11162r0;
    public i1.n q0;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f11162r0 = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // n.InterfaceC1598e0
    public final void b(MenuC1570i menuC1570i, MenuItemC1571j menuItemC1571j) {
        i1.n nVar = this.q0;
        if (nVar != null) {
            nVar.b(menuC1570i, menuItemC1571j);
        }
    }

    @Override // n.InterfaceC1598e0
    public final void d(MenuC1570i menuC1570i, MenuItemC1571j menuItemC1571j) {
        i1.n nVar = this.q0;
        if (nVar != null) {
            nVar.d(menuC1570i, menuItemC1571j);
        }
    }
}
