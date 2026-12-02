package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a implements SupportMenuItem {

    /* renamed from: a, reason: collision with root package name */
    private final int f1002a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1003b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1004c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f1005d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1006e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f1007f;

    /* renamed from: g, reason: collision with root package name */
    private char f1008g;

    /* renamed from: i, reason: collision with root package name */
    private char f1010i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f1012k;

    /* renamed from: l, reason: collision with root package name */
    private Context f1013l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1014m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f1015n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f1016o;

    /* renamed from: h, reason: collision with root package name */
    private int f1009h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f1011j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f1017p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f1018q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1019r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1020s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f1021t = 16;

    public a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f1013l = context;
        this.f1002a = i7;
        this.f1003b = i6;
        this.f1004c = i9;
        this.f1005d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f1012k;
        if (drawable != null) {
            if (this.f1019r || this.f1020s) {
                Drawable r6 = androidx.core.graphics.drawable.a.r(drawable);
                this.f1012k = r6;
                Drawable mutate = r6.mutate();
                this.f1012k = mutate;
                if (this.f1019r) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1017p);
                }
                if (this.f1020s) {
                    androidx.core.graphics.drawable.a.p(this.f1012k, this.f1018q);
                }
            }
        }
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem a(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public ActionProvider b() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1011j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1010i;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1015n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1003b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f1012k;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1017p;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1018q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1007f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1002a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1009h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1008g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1004c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1005d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1006e;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f1005d;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1016o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.f1021t & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.f1021t & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.f1021t & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        if ((this.f1021t & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7) {
        this.f1010i = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        this.f1021t = (z6 ? 1 : 0) | (this.f1021t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        int i6;
        int i7 = this.f1021t & (-3);
        if (z6) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        this.f1021t = i6 | i7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        int i6;
        int i7 = this.f1021t & (-17);
        if (z6) {
            i6 = 16;
        } else {
            i6 = 0;
        }
        this.f1021t = i6 | i7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1012k = drawable;
        c();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1017p = colorStateList;
        this.f1019r = true;
        c();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1018q = mode;
        this.f1020s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1007f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c7) {
        this.f1008g = c7;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1014m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8) {
        this.f1008g = c7;
        this.f1010i = Character.toLowerCase(c8);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1005d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1006e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        int i6 = 8;
        int i7 = this.f1021t & 8;
        if (z6) {
            i6 = 0;
        }
        this.f1021t = i7 | i6;
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7, int i6) {
        this.f1010i = Character.toLowerCase(c7);
        this.f1011j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f1015n = charSequence;
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c7, int i6) {
        this.f1008g = c7;
        this.f1009h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f1005d = this.f1013l.getResources().getString(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f1016o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f1012k = ContextCompat.e(this.f1013l, i6);
        c();
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8, int i6, int i7) {
        this.f1008g = c7;
        this.f1009h = KeyEvent.normalizeMetaState(i6);
        this.f1010i = Character.toLowerCase(c8);
        this.f1011j = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }
}
