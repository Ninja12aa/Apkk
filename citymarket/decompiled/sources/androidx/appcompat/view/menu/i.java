package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.n;
import androidx.core.view.b;

/* loaded from: classes.dex */
public final class i implements x.b {
    private View A;
    private androidx.core.view.b B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a, reason: collision with root package name */
    private final int f1404a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1405b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1406c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1407d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1408e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f1409f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f1410g;

    /* renamed from: h, reason: collision with root package name */
    private char f1411h;

    /* renamed from: j, reason: collision with root package name */
    private char f1413j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1415l;

    /* renamed from: n, reason: collision with root package name */
    g f1417n;

    /* renamed from: o, reason: collision with root package name */
    private r f1418o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f1419p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1420q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f1421r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f1422s;

    /* renamed from: z, reason: collision with root package name */
    private int f1429z;

    /* renamed from: i, reason: collision with root package name */
    private int f1412i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f1414k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f1416m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f1423t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1424u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1425v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1426w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1427x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f1428y = 16;
    private boolean D = false;

    class a implements b.InterfaceC0040b {
        a() {
        }

        @Override // androidx.core.view.b.InterfaceC0040b
        public void onActionProviderVisibilityChanged(boolean z10) {
            i iVar = i.this;
            iVar.f1417n.onItemVisibleChanged(iVar);
        }
    }

    i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f1417n = gVar;
        this.f1404a = i11;
        this.f1405b = i10;
        this.f1406c = i12;
        this.f1407d = i13;
        this.f1408e = charSequence;
        this.f1429z = i14;
    }

    private static void d(StringBuilder sb2, int i10, int i11, String str) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1427x && (this.f1425v || this.f1426w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f1425v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f1423t);
            }
            if (this.f1426w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f1424u);
            }
            this.f1427x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f1417n.isShortcutsVisible() && g() != 0;
    }

    public boolean B() {
        return (this.f1429z & 4) == 4;
    }

    @Override // x.b
    public x.b a(androidx.core.view.b bVar) {
        androidx.core.view.b bVar2 = this.B;
        if (bVar2 != null) {
            bVar2.h();
        }
        this.A = null;
        this.B = bVar;
        this.f1417n.onItemsChanged(true);
        androidx.core.view.b bVar3 = this.B;
        if (bVar3 != null) {
            bVar3.j(new a());
        }
        return this;
    }

    @Override // x.b
    public androidx.core.view.b b() {
        return this.B;
    }

    public void c() {
        this.f1417n.onItemActionRequestChanged(this);
    }

    @Override // x.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1429z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1417n.collapseItemActionView(this);
        }
        return false;
    }

    @Override // x.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1417n.expandItemActionView(this);
        }
        return false;
    }

    public int f() {
        return this.f1407d;
    }

    char g() {
        return this.f1417n.isQwertyMode() ? this.f1413j : this.f1411h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // x.b, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        androidx.core.view.b bVar = this.B;
        if (bVar == null) {
            return null;
        }
        View d10 = bVar.d(this);
        this.A = d10;
        return d10;
    }

    @Override // x.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1414k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1413j;
    }

    @Override // x.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1421r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1405b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1415l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1416m == 0) {
            return null;
        }
        Drawable b10 = g.a.b(this.f1417n.getContext(), this.f1416m);
        this.f1416m = 0;
        this.f1415l = b10;
        return e(b10);
    }

    @Override // x.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1423t;
    }

    @Override // x.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1424u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1410g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1404a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // x.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1412i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1411h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1406c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1418o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1408e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1409f;
        return charSequence != null ? charSequence : this.f1408e;
    }

    @Override // x.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1422s;
    }

    String h() {
        int i10;
        char g10 = g();
        if (g10 == 0) {
            return "";
        }
        Resources resources = this.f1417n.getContext().getResources();
        StringBuilder sb2 = new StringBuilder();
        if (ViewConfiguration.get(this.f1417n.getContext()).hasPermanentMenuKey()) {
            sb2.append(resources.getString(f.h.f27588o));
        }
        int i11 = this.f1417n.isQwertyMode() ? this.f1414k : this.f1412i;
        d(sb2, i11, 65536, resources.getString(f.h.f27584k));
        d(sb2, i11, 4096, resources.getString(f.h.f27580g));
        d(sb2, i11, 2, resources.getString(f.h.f27579f));
        d(sb2, i11, 1, resources.getString(f.h.f27585l));
        d(sb2, i11, 4, resources.getString(f.h.f27587n));
        d(sb2, i11, 8, resources.getString(f.h.f27583j));
        if (g10 == '\b') {
            i10 = f.h.f27581h;
        } else if (g10 == '\n') {
            i10 = f.h.f27582i;
        } else {
            if (g10 != ' ') {
                sb2.append(g10);
                return sb2.toString();
            }
            i10 = f.h.f27586m;
        }
        sb2.append(resources.getString(i10));
        return sb2.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f1418o != null;
    }

    CharSequence i(n.a aVar) {
        return (aVar == null || !aVar.prefersCondensedTitle()) ? getTitle() : getTitleCondensed();
    }

    @Override // x.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f1428y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f1428y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f1428y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        androidx.core.view.b bVar = this.B;
        return (bVar == null || !bVar.g()) ? (this.f1428y & 8) == 0 : (this.f1428y & 8) == 0 && this.B.b();
    }

    public boolean j() {
        androidx.core.view.b bVar;
        if ((this.f1429z & 8) == 0) {
            return false;
        }
        if (this.A == null && (bVar = this.B) != null) {
            this.A = bVar.d(this);
        }
        return this.A != null;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1420q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        g gVar = this.f1417n;
        if (gVar.dispatchMenuItemSelected(gVar, this)) {
            return true;
        }
        Runnable runnable = this.f1419p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1410g != null) {
            try {
                this.f1417n.getContext().startActivity(this.f1410g);
                return true;
            } catch (ActivityNotFoundException e10) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e10);
            }
        }
        androidx.core.view.b bVar = this.B;
        return bVar != null && bVar.e();
    }

    public boolean l() {
        return (this.f1428y & 32) == 32;
    }

    public boolean m() {
        return (this.f1428y & 4) != 0;
    }

    public boolean n() {
        return (this.f1429z & 1) == 1;
    }

    public boolean o() {
        return (this.f1429z & 2) == 2;
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public x.b setActionView(int i10) {
        Context context = this.f1417n.getContext();
        setActionView(LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false));
        return this;
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public x.b setActionView(View view) {
        int i10;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i10 = this.f1404a) > 0) {
            view.setId(i10);
        }
        this.f1417n.onItemActionRequestChanged(this);
        return this;
    }

    public void r(boolean z10) {
        this.D = z10;
        this.f1417n.onItemsChanged(false);
    }

    void s(boolean z10) {
        int i10 = this.f1428y;
        int i11 = (z10 ? 2 : 0) | (i10 & (-3));
        this.f1428y = i11;
        if (i10 != i11) {
            this.f1417n.onItemsChanged(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10) {
        if (this.f1413j == c10) {
            return this;
        }
        this.f1413j = Character.toLowerCase(c10);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z10) {
        int i10 = this.f1428y;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f1428y = i11;
        if (i10 != i11) {
            this.f1417n.onItemsChanged(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z10) {
        if ((this.f1428y & 4) != 0) {
            this.f1417n.setExclusiveItemChecked(this);
        } else {
            s(z10);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z10) {
        this.f1428y = z10 ? this.f1428y | 16 : this.f1428y & (-17);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i10) {
        this.f1415l = null;
        this.f1416m = i10;
        this.f1427x = true;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1423t = colorStateList;
        this.f1425v = true;
        this.f1427x = true;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1424u = mode;
        this.f1426w = true;
        this.f1427x = true;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1410g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c10) {
        if (this.f1411h == c10) {
            return this;
        }
        this.f1411h = c10;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1420q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11) {
        this.f1411h = c10;
        this.f1413j = Character.toLowerCase(c11);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1429z = i10;
        this.f1417n.onItemActionRequestChanged(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i10) {
        return setTitle(this.f1417n.getContext().getString(i10));
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1409f = charSequence;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z10) {
        if (y(z10)) {
            this.f1417n.onItemVisibleChanged(this);
        }
        return this;
    }

    public void t(boolean z10) {
        this.f1428y = (z10 ? 4 : 0) | (this.f1428y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f1408e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z10) {
        this.f1428y = z10 ? this.f1428y | 32 : this.f1428y & (-33);
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // x.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public x.b setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    public void x(r rVar) {
        this.f1418o = rVar;
        rVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z10) {
        int i10 = this.f1428y;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f1428y = i11;
        return i10 != i11;
    }

    public boolean z() {
        return this.f1417n.getOptionalIconsVisible();
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f1413j == c10 && this.f1414k == i10) {
            return this;
        }
        this.f1413j = Character.toLowerCase(c10);
        this.f1414k = KeyEvent.normalizeMetaState(i10);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public x.b setContentDescription(CharSequence charSequence) {
        this.f1421r = charSequence;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1416m = 0;
        this.f1415l = drawable;
        this.f1427x = true;
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f1411h == c10 && this.f1412i == i10) {
            return this;
        }
        this.f1411h = c10;
        this.f1412i = KeyEvent.normalizeMetaState(i10);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // x.b, android.view.MenuItem
    public MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f1411h = c10;
        this.f1412i = KeyEvent.normalizeMetaState(i10);
        this.f1413j = Character.toLowerCase(c11);
        this.f1414k = KeyEvent.normalizeMetaState(i11);
        this.f1417n.onItemsChanged(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1408e = charSequence;
        this.f1417n.onItemsChanged(false);
        r rVar = this.f1418o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public x.b setTooltipText(CharSequence charSequence) {
        this.f1422s = charSequence;
        this.f1417n.onItemsChanged(false);
        return this;
    }
}
