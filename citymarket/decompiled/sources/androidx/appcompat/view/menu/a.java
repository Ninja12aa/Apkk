package androidx.appcompat.view.menu;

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

/* loaded from: classes.dex */
public class a implements x.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f1314a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1315b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1316c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f1317d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1318e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f1319f;

    /* renamed from: g, reason: collision with root package name */
    private char f1320g;

    /* renamed from: i, reason: collision with root package name */
    private char f1322i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f1324k;

    /* renamed from: l, reason: collision with root package name */
    private Context f1325l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1326m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f1327n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f1328o;

    /* renamed from: h, reason: collision with root package name */
    private int f1321h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f1323j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f1329p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f1330q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1331r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1332s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f1333t = 16;

    public a(Context context, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f1325l = context;
        this.f1314a = i11;
        this.f1315b = i10;
        this.f1316c = i13;
        this.f1317d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f1324k;
        if (drawable != null) {
            if (this.f1331r || this.f1332s) {
                Drawable r10 = androidx.core.graphics.drawable.a.r(drawable);
                this.f1324k = r10;
                Drawable mutate = r10.mutate();
                this.f1324k = mutate;
                if (this.f1331r) {
                    androidx.core.graphics.drawable.a.o(mutate, this.f1329p);
                }
                if (this.f1332s) {
                    androidx.core.graphics.drawable.a.p(this.f1324k, this.f1330q);
                }
            }
        }
    }

    @Override // x.b
    public x.b a(androidx.core.view.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // x.b
    public androidx.core.view.b b() {
        return null;
    }

    @Override // x.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public x.b setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public x.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // x.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public x.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // x.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // x.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1323j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1322i;
    }

    @Override // x.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1327n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1315b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f1324k;
    }

    @Override // x.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1329p;
    }

    @Override // x.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1330q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1319f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1314a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // x.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1321h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1320g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1316c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1317d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1318e;
        return charSequence != null ? charSequence : this.f1317d;
    }

    @Override // x.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1328o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // x.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1333t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1333t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1333t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f1333t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        this.f1322i = Character.toLowerCase(c10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        this.f1333t = (z10 ? 1 : 0) | (this.f1333t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        this.f1333t = (z10 ? 2 : 0) | (this.f1333t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f1333t = (z10 ? 16 : 0) | (this.f1333t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1324k = androidx.core.content.a.getDrawable(this.f1325l, i10);
        c();
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1329p = colorStateList;
        this.f1331r = true;
        c();
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1330q = mode;
        this.f1332s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1319f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        this.f1320g = c10;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1326m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1320g = c10;
        this.f1322i = Character.toLowerCase(c11);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        this.f1317d = this.f1325l.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1318e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        this.f1333t = (this.f1333t & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        this.f1322i = Character.toLowerCase(c10);
        this.f1323j = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public x.b setContentDescription(CharSequence charSequence) {
        this.f1327n = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1324k = drawable;
        c();
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        this.f1320g = c10;
        this.f1321h = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1320g = c10;
        this.f1321h = KeyEvent.normalizeMetaState(i10);
        this.f1322i = Character.toLowerCase(c11);
        this.f1323j = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1317d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public x.b setTooltipText(CharSequence charSequence) {
        this.f1328o = charSequence;
        return this;
    }
}
