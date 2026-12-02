package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.MenuView;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class g implements SupportMenuItem {
    private View A;
    private ActionProvider B;
    private MenuItem.OnActionExpandListener C;
    private ContextMenu.ContextMenuInfo E;

    /* renamed from: a, reason: collision with root package name */
    private final int f1057a;

    /* renamed from: b, reason: collision with root package name */
    private final int f1058b;

    /* renamed from: c, reason: collision with root package name */
    private final int f1059c;

    /* renamed from: d, reason: collision with root package name */
    private final int f1060d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f1061e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f1062f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f1063g;

    /* renamed from: h, reason: collision with root package name */
    private char f1064h;

    /* renamed from: j, reason: collision with root package name */
    private char f1066j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1068l;

    /* renamed from: n, reason: collision with root package name */
    MenuBuilder f1070n;

    /* renamed from: o, reason: collision with root package name */
    private m f1071o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f1072p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f1073q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f1074r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f1075s;

    /* renamed from: z, reason: collision with root package name */
    private int f1082z;

    /* renamed from: i, reason: collision with root package name */
    private int f1065i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f1067k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f1069m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f1076t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f1077u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1078v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1079w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1080x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f1081y = 16;
    private boolean D = false;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements ActionProvider.VisibilityListener {
        a() {
        }

        @Override // androidx.core.view.ActionProvider.VisibilityListener
        public void onActionProviderVisibilityChanged(boolean z6) {
            g gVar = g.this;
            gVar.f1070n.L(gVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(MenuBuilder menuBuilder, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f1070n = menuBuilder;
        this.f1057a = i7;
        this.f1058b = i6;
        this.f1059c = i8;
        this.f1060d = i9;
        this.f1061e = charSequence;
        this.f1082z = i10;
    }

    private static void d(StringBuilder sb, int i6, int i7, String str) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f1080x && (this.f1078v || this.f1079w)) {
            drawable = androidx.core.graphics.drawable.a.r(drawable).mutate();
            if (this.f1078v) {
                androidx.core.graphics.drawable.a.o(drawable, this.f1076t);
            }
            if (this.f1079w) {
                androidx.core.graphics.drawable.a.p(drawable, this.f1077u);
            }
            this.f1080x = false;
        }
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean A() {
        if (this.f1070n.J() && g() != 0) {
            return true;
        }
        return false;
    }

    public boolean B() {
        if ((this.f1082z & 4) == 4) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public SupportMenuItem a(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.B;
        if (actionProvider2 != null) {
            actionProvider2.g();
        }
        this.A = null;
        this.B = actionProvider;
        this.f1070n.M(true);
        ActionProvider actionProvider3 = this.B;
        if (actionProvider3 != null) {
            actionProvider3.i(new a());
        }
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public ActionProvider b() {
        return this.B;
    }

    public void c() {
        this.f1070n.K(this);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f1082z & 8) == 0) {
            return false;
        }
        if (this.A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f1070n.f(this);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.C;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionExpand(this)) {
            return false;
        }
        return this.f1070n.m(this);
    }

    public int f() {
        return this.f1060d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char g() {
        if (this.f1070n.I()) {
            return this.f1066j;
        }
        return this.f1064h;
    }

    @Override // android.view.MenuItem
    public android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public View getActionView() {
        View view = this.A;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.B;
        if (actionProvider != null) {
            View c7 = actionProvider.c(this);
            this.A = c7;
            return c7;
        }
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f1067k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f1066j;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f1074r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f1058b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f1068l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f1069m != 0) {
            Drawable b7 = d.a.b(this.f1070n.w(), this.f1069m);
            this.f1069m = 0;
            this.f1068l = b7;
            return e(b7);
        }
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f1076t;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f1077u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f1063g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f1057a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.E;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f1065i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f1064h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f1059c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f1071o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f1061e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1062f;
        if (charSequence == null) {
            return this.f1061e;
        }
        return charSequence;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f1075s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String h() {
        int i6;
        char g6 = g();
        if (g6 == 0) {
            return "";
        }
        Resources resources = this.f1070n.w().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f1070n.w()).hasPermanentMenuKey()) {
            sb.append(resources.getString(c.h.f5554k));
        }
        if (this.f1070n.I()) {
            i6 = this.f1067k;
        } else {
            i6 = this.f1065i;
        }
        d(sb, i6, 65536, resources.getString(c.h.f5550g));
        d(sb, i6, 4096, resources.getString(c.h.f5546c));
        d(sb, i6, 2, resources.getString(c.h.f5545b));
        d(sb, i6, 1, resources.getString(c.h.f5551h));
        d(sb, i6, 4, resources.getString(c.h.f5553j));
        d(sb, i6, 8, resources.getString(c.h.f5549f));
        if (g6 != '\b') {
            if (g6 != '\n') {
                if (g6 != ' ') {
                    sb.append(g6);
                } else {
                    sb.append(resources.getString(c.h.f5552i));
                }
            } else {
                sb.append(resources.getString(c.h.f5548e));
            }
        } else {
            sb.append(resources.getString(c.h.f5547d));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        if (this.f1071o != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence i(MenuView.ItemView itemView) {
        if (itemView != null && itemView.c()) {
            return getTitleCondensed();
        }
        return getTitle();
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        if ((this.f1081y & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        if ((this.f1081y & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        if ((this.f1081y & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        ActionProvider actionProvider = this.B;
        if (actionProvider != null && actionProvider.f()) {
            if ((this.f1081y & 8) != 0 || !this.B.b()) {
                return false;
            }
            return true;
        }
        if ((this.f1081y & 8) != 0) {
            return false;
        }
        return true;
    }

    public boolean j() {
        ActionProvider actionProvider;
        if ((this.f1082z & 8) != 0) {
            if (this.A == null && (actionProvider = this.B) != null) {
                this.A = actionProvider.c(this);
            }
            if (this.A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f1073q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        MenuBuilder menuBuilder = this.f1070n;
        if (menuBuilder.h(menuBuilder, this)) {
            return true;
        }
        Runnable runnable = this.f1072p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f1063g != null) {
            try {
                this.f1070n.w().startActivity(this.f1063g);
                return true;
            } catch (ActivityNotFoundException e6) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e6);
            }
        }
        ActionProvider actionProvider = this.B;
        if (actionProvider != null && actionProvider.d()) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if ((this.f1081y & 32) == 32) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if ((this.f1081y & 4) != 0) {
            return true;
        }
        return false;
    }

    public boolean n() {
        if ((this.f1082z & 1) == 1) {
            return true;
        }
        return false;
    }

    public boolean o() {
        if ((this.f1082z & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(int i6) {
        Context w6 = this.f1070n.w();
        setActionView(LayoutInflater.from(w6).inflate(i6, (ViewGroup) new LinearLayout(w6), false));
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setActionView(View view) {
        int i6;
        this.A = view;
        this.B = null;
        if (view != null && view.getId() == -1 && (i6 = this.f1057a) > 0) {
            view.setId(i6);
        }
        this.f1070n.K(this);
        return this;
    }

    public void r(boolean z6) {
        this.D = z6;
        this.f1070n.M(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(boolean z6) {
        int i6;
        int i7 = this.f1081y;
        int i8 = i7 & (-3);
        if (z6) {
            i6 = 2;
        } else {
            i6 = 0;
        }
        int i9 = i6 | i8;
        this.f1081y = i9;
        if (i7 != i9) {
            this.f1070n.M(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7) {
        if (this.f1066j == c7) {
            return this;
        }
        this.f1066j = Character.toLowerCase(c7);
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        int i6 = this.f1081y;
        int i7 = (z6 ? 1 : 0) | (i6 & (-2));
        this.f1081y = i7;
        if (i6 != i7) {
            this.f1070n.M(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        if ((this.f1081y & 4) != 0) {
            this.f1070n.X(this);
            return this;
        }
        s(z6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        if (z6) {
            this.f1081y |= 16;
        } else {
            this.f1081y &= -17;
        }
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f1069m = 0;
        this.f1068l = drawable;
        this.f1080x = true;
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1076t = colorStateList;
        this.f1078v = true;
        this.f1080x = true;
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1077u = mode;
        this.f1079w = true;
        this.f1080x = true;
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f1063g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c7) {
        if (this.f1064h == c7) {
            return this;
        }
        this.f1064h = c7;
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1073q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8) {
        this.f1064h = c7;
        this.f1066j = Character.toLowerCase(c8);
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1082z = i6;
        this.f1070n.K(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f1061e = charSequence;
        this.f1070n.M(false);
        m mVar = this.f1071o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1062f = charSequence;
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        if (y(z6)) {
            this.f1070n.L(this);
        }
        return this;
    }

    public void t(boolean z6) {
        int i6;
        int i7 = this.f1081y & (-5);
        if (z6) {
            i6 = 4;
        } else {
            i6 = 0;
        }
        this.f1081y = i6 | i7;
    }

    public String toString() {
        CharSequence charSequence = this.f1061e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z6) {
        if (z6) {
            this.f1081y |= 32;
        } else {
            this.f1081y &= -33;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.E = contextMenuInfo;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public SupportMenuItem setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    public void x(m mVar) {
        this.f1071o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(boolean z6) {
        int i6;
        int i7 = this.f1081y;
        int i8 = i7 & (-9);
        if (z6) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        int i9 = i6 | i8;
        this.f1081y = i9;
        if (i7 == i9) {
            return false;
        }
        return true;
    }

    public boolean z() {
        return this.f1070n.C();
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f1074r = charSequence;
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f1075s = charSequence;
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c7, int i6) {
        if (this.f1066j == c7 && this.f1067k == i6) {
            return this;
        }
        this.f1066j = Character.toLowerCase(c7);
        this.f1067k = KeyEvent.normalizeMetaState(i6);
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setNumericShortcut(char c7, int i6) {
        if (this.f1064h == c7 && this.f1065i == i6) {
            return this;
        }
        this.f1064h = c7;
        this.f1065i = KeyEvent.normalizeMetaState(i6);
        this.f1070n.M(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public MenuItem setShortcut(char c7, char c8, int i6, int i7) {
        this.f1064h = c7;
        this.f1065i = KeyEvent.normalizeMetaState(i6);
        this.f1066j = Character.toLowerCase(c8);
        this.f1067k = KeyEvent.normalizeMetaState(i7);
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f1068l = null;
        this.f1069m = i6;
        this.f1080x = true;
        this.f1070n.M(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        return setTitle(this.f1070n.w().getString(i6));
    }
}
