package p;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import x.C1432j;

/* loaded from: classes.dex */
public class A extends E4.g implements Menu {

    /* renamed from: c, reason: collision with root package name */
    public final l f14729c;

    public A(Context context, l lVar) {
        super(context);
        if (lVar == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f14729c = lVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return k(this.f14729c.a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i9, int i10, int i11, ComponentName componentName, Intent[] intentArr, Intent intent, int i12, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int addIntentOptions = this.f14729c.addIntentOptions(i9, i10, i11, componentName, intentArr, intent, i12, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i13 = 0; i13 < length; i13++) {
                menuItemArr[i13] = k(menuItemArr2[i13]);
            }
        }
        return addIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f14729c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C1432j c1432j = (C1432j) this.f2063b;
        if (c1432j != null) {
            c1432j.clear();
        }
        this.f14729c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f14729c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i9) {
        return k(this.f14729c.findItem(i9));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i9) {
        return k(this.f14729c.getItem(i9));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f14729c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i9, KeyEvent keyEvent) {
        return this.f14729c.isShortcutKey(i9, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i9, int i10) {
        return this.f14729c.performIdentifierAction(i9, i10);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i9, KeyEvent keyEvent, int i10) {
        return this.f14729c.performShortcut(i9, keyEvent, i10);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i9) {
        if (((C1432j) this.f2063b) != null) {
            int i10 = 0;
            while (true) {
                C1432j c1432j = (C1432j) this.f2063b;
                if (i10 >= c1432j.f17364c) {
                    break;
                }
                if (((O.a) c1432j.f(i10)).getGroupId() == i9) {
                    ((C1432j) this.f2063b).g(i10);
                    i10--;
                }
                i10++;
            }
        }
        this.f14729c.removeGroup(i9);
    }

    @Override // android.view.Menu
    public final void removeItem(int i9) {
        if (((C1432j) this.f2063b) != null) {
            int i10 = 0;
            while (true) {
                C1432j c1432j = (C1432j) this.f2063b;
                if (i10 >= c1432j.f17364c) {
                    break;
                }
                if (((O.a) c1432j.f(i10)).getItemId() == i9) {
                    ((C1432j) this.f2063b).g(i10);
                    break;
                }
                i10++;
            }
        }
        this.f14729c.removeItem(i9);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i9, boolean z8, boolean z9) {
        this.f14729c.setGroupCheckable(i9, z8, z9);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i9, boolean z8) {
        this.f14729c.setGroupEnabled(i9, z8);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i9, boolean z8) {
        this.f14729c.setGroupVisible(i9, z8);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z8) {
        this.f14729c.setQwertyMode(z8);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f14729c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9) {
        return this.f14729c.addSubMenu(i9);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9) {
        return k(this.f14729c.add(i9));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, CharSequence charSequence) {
        return this.f14729c.addSubMenu(i9, i10, i11, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, CharSequence charSequence) {
        return k(this.f14729c.a(i9, i10, i11, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i9, int i10, int i11, int i12) {
        return this.f14729c.addSubMenu(i9, i10, i11, i12);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i9, int i10, int i11, int i12) {
        return k(this.f14729c.add(i9, i10, i11, i12));
    }
}
