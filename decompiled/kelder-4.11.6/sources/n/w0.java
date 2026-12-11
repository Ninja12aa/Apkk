package n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import m.InterfaceC1576o;
import m.MenuC1570i;
import m.MenuItemC1571j;

/* loaded from: classes.dex */
public final class w0 implements InterfaceC1576o {

    /* renamed from: S, reason: collision with root package name */
    public MenuC1570i f11228S;

    /* renamed from: T, reason: collision with root package name */
    public MenuItemC1571j f11229T;

    /* renamed from: U, reason: collision with root package name */
    public final /* synthetic */ Toolbar f11230U;

    public w0(Toolbar toolbar) {
        this.f11230U = toolbar;
    }

    @Override // m.InterfaceC1576o
    public final void b() {
        if (this.f11229T != null) {
            MenuC1570i menuC1570i = this.f11228S;
            if (menuC1570i != null) {
                int size = menuC1570i.f10789f.size();
                for (int i5 = 0; i5 < size; i5++) {
                    if (this.f11228S.getItem(i5) == this.f11229T) {
                        return;
                    }
                }
            }
            j(this.f11229T);
        }
    }

    @Override // m.InterfaceC1576o
    public final boolean d(MenuItemC1571j menuItemC1571j) {
        Toolbar toolbar = this.f11230U;
        toolbar.c();
        ViewParent parent = toolbar.f5482c0.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f5482c0);
            }
            toolbar.addView(toolbar.f5482c0);
        }
        View view = menuItemC1571j.f10829z;
        if (view == null) {
            view = null;
        }
        toolbar.f5483d0 = view;
        this.f11229T = menuItemC1571j;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f5483d0);
            }
            x0 g2 = Toolbar.g();
            g2.f11231a = (toolbar.f5488i0 & 112) | 8388611;
            g2.f11232b = 2;
            toolbar.f5483d0.setLayoutParams(g2);
            toolbar.addView(toolbar.f5483d0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((x0) childAt.getLayoutParams()).f11232b != 2 && childAt != toolbar.f5475S) {
                toolbar.removeViewAt(childCount);
                toolbar.f5502z0.add(childAt);
            }
        }
        toolbar.requestLayout();
        menuItemC1571j.f10804B = true;
        menuItemC1571j.f10817n.o(false);
        toolbar.s();
        return true;
    }

    @Override // m.InterfaceC1576o
    public final void e(Context context, MenuC1570i menuC1570i) {
        MenuItemC1571j menuItemC1571j;
        MenuC1570i menuC1570i2 = this.f11228S;
        if (menuC1570i2 != null && (menuItemC1571j = this.f11229T) != null) {
            menuC1570i2.d(menuItemC1571j);
        }
        this.f11228S = menuC1570i;
    }

    @Override // m.InterfaceC1576o
    public final boolean f() {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean g(m.s sVar) {
        return false;
    }

    @Override // m.InterfaceC1576o
    public final boolean j(MenuItemC1571j menuItemC1571j) {
        Toolbar toolbar = this.f11230U;
        toolbar.removeView(toolbar.f5483d0);
        toolbar.removeView(toolbar.f5482c0);
        toolbar.f5483d0 = null;
        ArrayList arrayList = toolbar.f5502z0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f11229T = null;
        toolbar.requestLayout();
        menuItemC1571j.f10804B = false;
        menuItemC1571j.f10817n.o(false);
        toolbar.s();
        return true;
    }

    @Override // m.InterfaceC1576o
    public final void a(MenuC1570i menuC1570i, boolean z2) {
    }
}
