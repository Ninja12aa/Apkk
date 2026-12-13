package p;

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
import androidx.lifecycle.G;
import java.util.ArrayList;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class n implements O.a {

    /* renamed from: A, reason: collision with root package name */
    public final l f14841A;

    /* renamed from: B, reason: collision with root package name */
    public D f14842B;

    /* renamed from: C, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f14843C;

    /* renamed from: D, reason: collision with root package name */
    public CharSequence f14844D;

    /* renamed from: E, reason: collision with root package name */
    public CharSequence f14845E;

    /* renamed from: L, reason: collision with root package name */
    public int f14852L;

    /* renamed from: M, reason: collision with root package name */
    public View f14853M;

    /* renamed from: N, reason: collision with root package name */
    public o f14854N;

    /* renamed from: O, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f14855O;

    /* renamed from: a, reason: collision with root package name */
    public final int f14856a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14857b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14858c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14859d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f14860e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f14861f;

    /* renamed from: t, reason: collision with root package name */
    public Intent f14862t;

    /* renamed from: u, reason: collision with root package name */
    public char f14863u;

    /* renamed from: w, reason: collision with root package name */
    public char f14865w;

    /* renamed from: y, reason: collision with root package name */
    public Drawable f14867y;

    /* renamed from: v, reason: collision with root package name */
    public int f14864v = 4096;

    /* renamed from: x, reason: collision with root package name */
    public int f14866x = 4096;

    /* renamed from: z, reason: collision with root package name */
    public int f14868z = 0;

    /* renamed from: F, reason: collision with root package name */
    public ColorStateList f14846F = null;

    /* renamed from: G, reason: collision with root package name */
    public PorterDuff.Mode f14847G = null;

    /* renamed from: H, reason: collision with root package name */
    public boolean f14848H = false;

    /* renamed from: I, reason: collision with root package name */
    public boolean f14849I = false;

    /* renamed from: J, reason: collision with root package name */
    public boolean f14850J = false;

    /* renamed from: K, reason: collision with root package name */
    public int f14851K = 16;
    public boolean P = false;

    public n(l lVar, int i9, int i10, int i11, int i12, CharSequence charSequence, int i13) {
        this.f14841A = lVar;
        this.f14856a = i10;
        this.f14857b = i9;
        this.f14858c = i11;
        this.f14859d = i12;
        this.f14860e = charSequence;
        this.f14852L = i13;
    }

    public static void b(StringBuilder sb, int i9, int i10, String str) {
        if ((i9 & i10) == i10) {
            sb.append(str);
        }
    }

    @Override // O.a
    public final O.a a(o oVar) {
        this.f14853M = null;
        this.f14854N = oVar;
        this.f14841A.p(true);
        o oVar2 = this.f14854N;
        if (oVar2 != null) {
            oVar2.f14869a = new G(this, 23);
            oVar2.f14870b.setVisibilityListener(oVar2);
        }
        return this;
    }

    @Override // O.a
    public final o c() {
        return this.f14854N;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f14852L & 8) == 0) {
            return false;
        }
        if (this.f14853M == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14855O;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f14841A.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f14850J && (this.f14848H || this.f14849I)) {
            drawable = drawable.mutate();
            if (this.f14848H) {
                drawable.setTintList(this.f14846F);
            }
            if (this.f14849I) {
                drawable.setTintMode(this.f14847G);
            }
            this.f14850J = false;
        }
        return drawable;
    }

    public final boolean e() {
        o oVar;
        if ((this.f14852L & 8) != 0) {
            if (this.f14853M == null && (oVar = this.f14854N) != null) {
                this.f14853M = oVar.f14870b.onCreateActionView(this);
            }
            if (this.f14853M != null) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f14855O;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f14841A.f(this);
        }
        return false;
    }

    public final void f(boolean z8) {
        if (z8) {
            this.f14851K |= 32;
        } else {
            this.f14851K &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f14853M;
        if (view != null) {
            return view;
        }
        o oVar = this.f14854N;
        if (oVar == null) {
            return null;
        }
        View onCreateActionView = oVar.f14870b.onCreateActionView(this);
        this.f14853M = onCreateActionView;
        return onCreateActionView;
    }

    @Override // O.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f14866x;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f14865w;
    }

    @Override // O.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f14844D;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f14857b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f14867y;
        if (drawable != null) {
            return d(drawable);
        }
        int i9 = this.f14868z;
        if (i9 == 0) {
            return null;
        }
        Drawable l = AbstractC1404c.l(this.f14841A.f14825a, i9);
        this.f14868z = 0;
        this.f14867y = l;
        return d(l);
    }

    @Override // O.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f14846F;
    }

    @Override // O.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f14847G;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f14862t;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f14856a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // O.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f14864v;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f14863u;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f14858c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f14842B;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f14860e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f14861f;
        return charSequence != null ? charSequence : this.f14860e;
    }

    @Override // O.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f14845E;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f14842B != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.P;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f14851K & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f14851K & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f14851K & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        o oVar = this.f14854N;
        return (oVar == null || !oVar.f14870b.overridesItemVisibility()) ? (this.f14851K & 8) == 0 : (this.f14851K & 8) == 0 && this.f14854N.f14870b.isVisible();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i9;
        this.f14853M = view;
        this.f14854N = null;
        if (view != null && view.getId() == -1 && (i9 = this.f14856a) > 0) {
            view.setId(i9);
        }
        l lVar = this.f14841A;
        lVar.f14835x = true;
        lVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        if (this.f14865w == c3) {
            return this;
        }
        this.f14865w = Character.toLowerCase(c3);
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z8) {
        int i9 = this.f14851K;
        int i10 = (z8 ? 1 : 0) | (i9 & (-2));
        this.f14851K = i10;
        if (i9 != i10) {
            this.f14841A.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z8) {
        int i9 = this.f14851K;
        if ((i9 & 4) == 0) {
            int i10 = (i9 & (-3)) | (z8 ? 2 : 0);
            this.f14851K = i10;
            if (i9 != i10) {
                this.f14841A.p(false);
            }
            return this;
        }
        l lVar = this.f14841A;
        lVar.getClass();
        ArrayList arrayList = lVar.f14830f;
        int size = arrayList.size();
        lVar.w();
        for (int i11 = 0; i11 < size; i11++) {
            n nVar = (n) arrayList.get(i11);
            if (nVar.f14857b == this.f14857b && (nVar.f14851K & 4) != 0 && nVar.isCheckable()) {
                boolean z9 = nVar == this;
                int i12 = nVar.f14851K;
                int i13 = (z9 ? 2 : 0) | (i12 & (-3));
                nVar.f14851K = i13;
                if (i12 != i13) {
                    nVar.f14841A.p(false);
                }
            }
        }
        lVar.v();
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z8) {
        if (z8) {
            this.f14851K |= 16;
        } else {
            this.f14851K &= -17;
        }
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f14868z = 0;
        this.f14867y = drawable;
        this.f14850J = true;
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f14846F = colorStateList;
        this.f14848H = true;
        this.f14850J = true;
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f14847G = mode;
        this.f14849I = true;
        this.f14850J = true;
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f14862t = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        if (this.f14863u == c3) {
            return this;
        }
        this.f14863u = c3;
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f14855O = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f14843C = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c9) {
        this.f14863u = c3;
        this.f14865w = Character.toLowerCase(c9);
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i9) {
        int i10 = i9 & 3;
        if (i10 != 0 && i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f14852L = i9;
        l lVar = this.f14841A;
        lVar.f14835x = true;
        lVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i9) {
        setShowAsAction(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f14860e = charSequence;
        this.f14841A.p(false);
        D d4 = this.f14842B;
        if (d4 != null) {
            d4.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f14861f = charSequence;
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z8) {
        int i9 = this.f14851K;
        int i10 = (z8 ? 0 : 8) | (i9 & (-9));
        this.f14851K = i10;
        if (i9 != i10) {
            l lVar = this.f14841A;
            lVar.f14832u = true;
            lVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f14860e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // O.a, android.view.MenuItem
    public final O.a setContentDescription(CharSequence charSequence) {
        this.f14844D = charSequence;
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final O.a setTooltipText(CharSequence charSequence) {
        this.f14845E = charSequence;
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i9) {
        if (this.f14865w == c3 && this.f14866x == i9) {
            return this;
        }
        this.f14865w = Character.toLowerCase(c3);
        this.f14866x = KeyEvent.normalizeMetaState(i9);
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i9) {
        if (this.f14863u == c3 && this.f14864v == i9) {
            return this;
        }
        this.f14863u = c3;
        this.f14864v = KeyEvent.normalizeMetaState(i9);
        this.f14841A.p(false);
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c9, int i9, int i10) {
        this.f14863u = c3;
        this.f14864v = KeyEvent.normalizeMetaState(i9);
        this.f14865w = Character.toLowerCase(c9);
        this.f14866x = KeyEvent.normalizeMetaState(i10);
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i9) {
        this.f14867y = null;
        this.f14868z = i9;
        this.f14850J = true;
        this.f14841A.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i9) {
        setTitle(this.f14841A.f14825a.getString(i9));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i9) {
        int i10;
        Context context = this.f14841A.f14825a;
        View inflate = LayoutInflater.from(context).inflate(i9, (ViewGroup) new LinearLayout(context), false);
        this.f14853M = inflate;
        this.f14854N = null;
        if (inflate != null && inflate.getId() == -1 && (i10 = this.f14856a) > 0) {
            inflate.setId(i10);
        }
        l lVar = this.f14841A;
        lVar.f14835x = true;
        lVar.p(true);
        return this;
    }
}
