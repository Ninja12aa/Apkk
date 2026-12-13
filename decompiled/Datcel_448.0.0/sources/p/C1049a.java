package p;

import android.R;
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

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1049a implements O.a {

    /* renamed from: A, reason: collision with root package name */
    public boolean f14751A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f14752B;

    /* renamed from: C, reason: collision with root package name */
    public int f14753C;

    /* renamed from: a, reason: collision with root package name */
    public CharSequence f14754a;

    /* renamed from: b, reason: collision with root package name */
    public CharSequence f14755b;

    /* renamed from: c, reason: collision with root package name */
    public Intent f14756c;

    /* renamed from: d, reason: collision with root package name */
    public char f14757d;

    /* renamed from: e, reason: collision with root package name */
    public int f14758e;

    /* renamed from: f, reason: collision with root package name */
    public char f14759f;

    /* renamed from: t, reason: collision with root package name */
    public int f14760t;

    /* renamed from: u, reason: collision with root package name */
    public Drawable f14761u;

    /* renamed from: v, reason: collision with root package name */
    public Context f14762v;

    /* renamed from: w, reason: collision with root package name */
    public CharSequence f14763w;

    /* renamed from: x, reason: collision with root package name */
    public CharSequence f14764x;

    /* renamed from: y, reason: collision with root package name */
    public ColorStateList f14765y;

    /* renamed from: z, reason: collision with root package name */
    public PorterDuff.Mode f14766z;

    @Override // O.a
    public final O.a a(o oVar) {
        throw new UnsupportedOperationException();
    }

    public final void b() {
        Drawable drawable = this.f14761u;
        if (drawable != null) {
            if (this.f14751A || this.f14752B) {
                this.f14761u = drawable;
                Drawable mutate = drawable.mutate();
                this.f14761u = mutate;
                if (this.f14751A) {
                    mutate.setTintList(this.f14765y);
                }
                if (this.f14752B) {
                    this.f14761u.setTintMode(this.f14766z);
                }
            }
        }
    }

    @Override // O.a
    public final o c() {
        return null;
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

    @Override // O.a, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f14760t;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f14759f;
    }

    @Override // O.a, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f14763w;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f14761u;
    }

    @Override // O.a, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f14765y;
    }

    @Override // O.a, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f14766z;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f14756c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // O.a, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f14758e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f14757d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f14754a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f14755b;
        return charSequence != null ? charSequence : this.f14754a;
    }

    @Override // O.a, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f14764x;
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
        return (this.f14753C & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f14753C & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f14753C & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f14753C & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3) {
        this.f14759f = Character.toLowerCase(c3);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z8) {
        this.f14753C = (z8 ? 1 : 0) | (this.f14753C & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z8) {
        this.f14753C = (z8 ? 2 : 0) | (this.f14753C & (-3));
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final O.a setContentDescription(CharSequence charSequence) {
        this.f14763w = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z8) {
        this.f14753C = (z8 ? 16 : 0) | (this.f14753C & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f14761u = drawable;
        b();
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f14765y = colorStateList;
        this.f14751A = true;
        b();
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f14766z = mode;
        this.f14752B = true;
        b();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f14756c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3) {
        this.f14757d = c3;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c9) {
        this.f14757d = c3;
        this.f14759f = Character.toLowerCase(c9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f14754a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f14755b = charSequence;
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final O.a setTooltipText(CharSequence charSequence) {
        this.f14764x = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z8) {
        this.f14753C = (this.f14753C & 8) | (z8 ? 0 : 8);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i9) {
        throw new UnsupportedOperationException();
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c3, int i9) {
        this.f14759f = Character.toLowerCase(c3);
        this.f14760t = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f14763w = charSequence;
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c3, int i9) {
        this.f14757d = c3;
        this.f14758e = KeyEvent.normalizeMetaState(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i9) {
        this.f14754a = this.f14762v.getResources().getString(i9);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f14764x = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i9) {
        this.f14761u = this.f14762v.getDrawable(i9);
        b();
        return this;
    }

    @Override // O.a, android.view.MenuItem
    public final MenuItem setShortcut(char c3, char c9, int i9, int i10) {
        this.f14757d = c3;
        this.f14758e = KeyEvent.normalizeMetaState(i9);
        this.f14759f = Character.toLowerCase(c9);
        this.f14760t = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i9) {
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i9) {
        return this;
    }
}
