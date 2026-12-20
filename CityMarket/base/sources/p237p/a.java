package p237p;

import E0.AbstractC0581b;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import p365x0.b;

/* JADX INFO: compiled from: ActionMenuItem.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f34131d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f34132e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Intent f34133f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char f34134g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f34136i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f34138k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Context f34139l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f34140m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public CharSequence f34141n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34135h = 4096;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f34137j = 4096;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ColorStateList f34142o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PorterDuff.Mode f34143p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34144q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f34145r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f34146s = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f34139l = context;
        this.f34128a = i11;
        this.f34129b = i10;
        this.f34130c = i13;
        this.f34131d = charSequence;
    }

    @Override // p365x0.b
    public final AbstractC0581b a() {
        return null;
    }

    @Override // p365x0.b
    @NonNull
    public final b b(AbstractC0581b abstractC0581b) {
        throw new UnsupportedOperationException();
    }

    public final void c() {
        Drawable drawable = this.f34138k;
        if (drawable != null) {
            if (this.f34144q || this.f34145r) {
                this.f34138k = drawable;
                Drawable drawableMutate = drawable.mutate();
                this.f34138k = drawableMutate;
                if (this.f34144q) {
                    p334v0.a.C0478a.h(drawableMutate, this.f34142o);
                }
                if (this.f34145r) {
                    p334v0.a.C0478a.i(this.f34138k, this.f34143p);
                }
            }
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f34137j;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f34136i;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f34140m;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f34129b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f34138k;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f34142o;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f34143p;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f34133f;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f34128a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f34135h;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f34134g;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f34130c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f34131d;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f34132e;
        return charSequence != null ? charSequence : this.f34131d;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f34141n;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f34146s & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f34146s & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f34146s & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f34146s & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        this.f34136i = Character.toLowerCase(c10);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f34136i = Character.toLowerCase(c10);
        this.f34137j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f34146s = (z10 ? 1 : 0) | (this.f34146s & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f34146s = (z10 ? 2 : 0) | (this.f34146s & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f34140m = charSequence;
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final b setContentDescription(CharSequence charSequence) {
        this.f34140m = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f34146s = (z10 ? 16 : 0) | (this.f34146s & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f34138k = p270r0.a.C0448a.b(this.f34139l, i10);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f34138k = drawable;
        c();
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f34142o = colorStateList;
        this.f34144q = true;
        c();
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f34143p = mode;
        this.f34145r = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f34133f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        this.f34134g = c10;
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c10, int i10) {
        this.f34134g = c10;
        this.f34135h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f34134g = c10;
        this.f34136i = Character.toLowerCase(c11);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f34134g = c10;
        this.f34135h = KeyEvent.normalizeMetaState(i10);
        this.f34136i = Character.toLowerCase(c11);
        this.f34137j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f34131d = this.f34139l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f34131d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f34132e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f34141n = charSequence;
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final b setTooltipText(CharSequence charSequence) {
        this.f34141n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f34146s = (this.f34146s & 8) | (z10 ? 0 : 8);
        return this;
    }
}
