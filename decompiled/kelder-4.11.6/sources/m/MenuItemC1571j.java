package m;

import X2.AbstractC0322s4;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* renamed from: m.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class MenuItemC1571j implements MenuItem {

    /* renamed from: A, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f10803A;

    /* renamed from: a, reason: collision with root package name */
    public final int f10805a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10806b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10807c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10808d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f10809e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f10810f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f10811g;

    /* renamed from: h, reason: collision with root package name */
    public char f10812h;
    public char j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f10815l;

    /* renamed from: n, reason: collision with root package name */
    public final MenuC1570i f10817n;

    /* renamed from: o, reason: collision with root package name */
    public s f10818o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f10819p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f10820q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f10821r;

    /* renamed from: z, reason: collision with root package name */
    public View f10829z;

    /* renamed from: i, reason: collision with root package name */
    public int f10813i = 4096;

    /* renamed from: k, reason: collision with root package name */
    public int f10814k = 4096;

    /* renamed from: m, reason: collision with root package name */
    public int f10816m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f10822s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f10823t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f10824u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10825v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f10826w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f10827x = 16;

    /* renamed from: B, reason: collision with root package name */
    public boolean f10804B = false;

    /* renamed from: y, reason: collision with root package name */
    public int f10828y = 0;

    public MenuItemC1571j(MenuC1570i menuC1570i, int i5, int i6, int i7, int i8, CharSequence charSequence) {
        this.f10817n = menuC1570i;
        this.f10805a = i6;
        this.f10806b = i5;
        this.f10807c = i7;
        this.f10808d = i8;
        this.f10809e = charSequence;
    }

    public static void a(int i5, int i6, String str, StringBuilder sb) {
        if ((i5 & i6) == i6) {
            sb.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f10826w && (this.f10824u || this.f10825v)) {
            drawable = drawable.mutate();
            if (this.f10824u) {
                drawable.setTintList(this.f10822s);
            }
            if (this.f10825v) {
                drawable.setTintMode(this.f10823t);
            }
            this.f10826w = false;
        }
        return drawable;
    }

    public final MenuItemC1571j c(CharSequence charSequence) {
        this.f10820q = charSequence;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f10828y & 8) == 0) {
            return false;
        }
        if (this.f10829z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f10803A;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f10817n.d(this);
        }
        return false;
    }

    public final void d(boolean z2) {
        if (z2) {
            this.f10827x |= 32;
        } else {
            this.f10827x &= -33;
        }
    }

    public final MenuItemC1571j e(CharSequence charSequence) {
        this.f10821r = charSequence;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        MenuItem.OnActionExpandListener onActionExpandListener;
        if ((((this.f10828y & 8) == 0 || this.f10829z == null) ? false : true) && ((onActionExpandListener = this.f10803A) == null || onActionExpandListener.onMenuItemActionExpand(this))) {
            return this.f10817n.f(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f10829z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f10814k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f10820q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f10806b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f10815l;
        if (drawable != null) {
            return b(drawable);
        }
        int i5 = this.f10816m;
        if (i5 == 0) {
            return null;
        }
        Drawable b2 = AbstractC0322s4.b(this.f10817n.f10784a, i5);
        this.f10816m = 0;
        this.f10815l = b2;
        return b(b2);
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f10822s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f10823t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f10811g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f10805a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f10813i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f10812h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f10807c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f10818o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f10809e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f10810f;
        return charSequence != null ? charSequence : this.f10809e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f10821r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f10818o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f10804B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f10827x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f10827x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f10827x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f10827x & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i5;
        this.f10829z = view;
        if (view != null && view.getId() == -1 && (i5 = this.f10805a) > 0) {
            view.setId(i5);
        }
        MenuC1570i menuC1570i = this.f10817n;
        menuC1570i.f10793k = true;
        menuC1570i.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.j == c6) {
            return this;
        }
        this.j = Character.toLowerCase(c6);
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z2) {
        int i5 = this.f10827x;
        int i6 = (z2 ? 1 : 0) | (i5 & (-2));
        this.f10827x = i6;
        if (i5 != i6) {
            this.f10817n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z2) {
        int i5 = this.f10827x;
        if ((i5 & 4) == 0) {
            int i6 = (i5 & (-3)) | (z2 ? 2 : 0);
            this.f10827x = i6;
            if (i5 != i6) {
                this.f10817n.o(false);
            }
            return this;
        }
        MenuC1570i menuC1570i = this.f10817n;
        menuC1570i.getClass();
        ArrayList arrayList = menuC1570i.f10789f;
        int size = arrayList.size();
        menuC1570i.s();
        for (int i7 = 0; i7 < size; i7++) {
            MenuItemC1571j menuItemC1571j = (MenuItemC1571j) arrayList.get(i7);
            if (menuItemC1571j.f10806b == this.f10806b && (menuItemC1571j.f10827x & 4) != 0 && menuItemC1571j.isCheckable()) {
                boolean z6 = menuItemC1571j == this;
                int i8 = menuItemC1571j.f10827x;
                int i9 = (z6 ? 2 : 0) | (i8 & (-3));
                menuItemC1571j.f10827x = i9;
                if (i8 != i9) {
                    menuItemC1571j.f10817n.o(false);
                }
            }
        }
        menuC1570i.r();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z2) {
        if (z2) {
            this.f10827x |= 16;
        } else {
            this.f10827x &= -17;
        }
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f10816m = 0;
        this.f10815l = drawable;
        this.f10826w = true;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f10822s = colorStateList;
        this.f10824u = true;
        this.f10826w = true;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f10823t = mode;
        this.f10825v = true;
        this.f10826w = true;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f10811g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f10812h == c6) {
            return this;
        }
        this.f10812h = c6;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f10803A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f10819p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f10812h = c6;
        this.j = Character.toLowerCase(c7);
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i5) {
        int i6 = i5 & 3;
        if (i6 != 0 && i6 != 1 && i6 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f10828y = i5;
        MenuC1570i menuC1570i = this.f10817n;
        menuC1570i.f10793k = true;
        menuC1570i.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i5) {
        setShowAsAction(i5);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f10809e = charSequence;
        this.f10817n.o(false);
        s sVar = this.f10818o;
        if (sVar != null) {
            sVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f10810f = charSequence;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z2) {
        int i5 = this.f10827x;
        int i6 = (z2 ? 0 : 8) | (i5 & (-9));
        this.f10827x = i6;
        if (i5 != i6) {
            MenuC1570i menuC1570i = this.f10817n;
            menuC1570i.f10791h = true;
            menuC1570i.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f10809e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i5) {
        if (this.j == c6 && this.f10814k == i5) {
            return this;
        }
        this.j = Character.toLowerCase(c6);
        this.f10814k = KeyEvent.normalizeMetaState(i5);
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i5) {
        if (this.f10812h == c6 && this.f10813i == i5) {
            return this;
        }
        this.f10812h = c6;
        this.f10813i = KeyEvent.normalizeMetaState(i5);
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i5, int i6) {
        this.f10812h = c6;
        this.f10813i = KeyEvent.normalizeMetaState(i5);
        this.j = Character.toLowerCase(c7);
        this.f10814k = KeyEvent.normalizeMetaState(i6);
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i5) {
        this.f10815l = null;
        this.f10816m = i5;
        this.f10826w = true;
        this.f10817n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i5) {
        setTitle(this.f10817n.f10784a.getString(i5));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i5) {
        int i6;
        Context context = this.f10817n.f10784a;
        View inflate = LayoutInflater.from(context).inflate(i5, (ViewGroup) new LinearLayout(context), false);
        this.f10829z = inflate;
        if (inflate != null && inflate.getId() == -1 && (i6 = this.f10805a) > 0) {
            inflate.setId(i6);
        }
        MenuC1570i menuC1570i = this.f10817n;
        menuC1570i.f10793k = true;
        menuC1570i.o(true);
        return this;
    }
}
