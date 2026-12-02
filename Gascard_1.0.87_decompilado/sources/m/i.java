package m;

import O2.AbstractC0192d7;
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
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i implements MenuItem {

    /* renamed from: A, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f11643A;

    /* renamed from: a, reason: collision with root package name */
    public final int f11645a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11646b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11647c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11648d;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f11649e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f11650f;

    /* renamed from: g, reason: collision with root package name */
    public Intent f11651g;

    /* renamed from: h, reason: collision with root package name */
    public char f11652h;
    public char j;

    /* renamed from: l, reason: collision with root package name */
    public Drawable f11655l;

    /* renamed from: n, reason: collision with root package name */
    public final h f11657n;

    /* renamed from: o, reason: collision with root package name */
    public r f11658o;

    /* renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f11659p;

    /* renamed from: q, reason: collision with root package name */
    public CharSequence f11660q;

    /* renamed from: r, reason: collision with root package name */
    public CharSequence f11661r;

    /* renamed from: z, reason: collision with root package name */
    public View f11669z;

    /* renamed from: i, reason: collision with root package name */
    public int f11653i = RecognitionOptions.AZTEC;

    /* renamed from: k, reason: collision with root package name */
    public int f11654k = RecognitionOptions.AZTEC;

    /* renamed from: m, reason: collision with root package name */
    public int f11656m = 0;

    /* renamed from: s, reason: collision with root package name */
    public ColorStateList f11662s = null;

    /* renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f11663t = null;

    /* renamed from: u, reason: collision with root package name */
    public boolean f11664u = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f11665v = false;

    /* renamed from: w, reason: collision with root package name */
    public boolean f11666w = false;

    /* renamed from: x, reason: collision with root package name */
    public int f11667x = 16;

    /* renamed from: B, reason: collision with root package name */
    public boolean f11644B = false;

    /* renamed from: y, reason: collision with root package name */
    public int f11668y = 0;

    public i(h hVar, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f11657n = hVar;
        this.f11645a = i7;
        this.f11646b = i6;
        this.f11647c = i8;
        this.f11648d = i9;
        this.f11649e = charSequence;
    }

    public static void a(int i6, int i7, String str, StringBuilder sb) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    public final Drawable b(Drawable drawable) {
        if (drawable != null && this.f11666w && (this.f11664u || this.f11665v)) {
            drawable = drawable.mutate();
            if (this.f11664u) {
                drawable.setTintList(this.f11662s);
            }
            if (this.f11665v) {
                drawable.setTintMode(this.f11663t);
            }
            this.f11666w = false;
        }
        return drawable;
    }

    public final i c(CharSequence charSequence) {
        this.f11660q = charSequence;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f11668y & 8) == 0) {
            return false;
        }
        if (this.f11669z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f11643A;
        if (onActionExpandListener != null && !onActionExpandListener.onMenuItemActionCollapse(this)) {
            return false;
        }
        return this.f11657n.d(this);
    }

    public final void d(boolean z3) {
        if (z3) {
            this.f11667x |= 32;
        } else {
            this.f11667x &= -33;
        }
    }

    public final i e(CharSequence charSequence) {
        this.f11661r = charSequence;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if ((this.f11668y & 8) != 0 && this.f11669z != null) {
            MenuItem.OnActionExpandListener onActionExpandListener = this.f11643A;
            if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
                return this.f11657n.f(this);
            }
            return false;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f11669z;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f11654k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f11660q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f11646b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f11655l;
        if (drawable != null) {
            return b(drawable);
        }
        int i6 = this.f11656m;
        if (i6 != 0) {
            Drawable b6 = AbstractC0192d7.b(this.f11657n.f11624a, i6);
            this.f11656m = 0;
            this.f11655l = b6;
            return b(b6);
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f11662s;
    }

    @Override // android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f11663t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f11651g;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return this.f11645a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f11653i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f11652h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f11647c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f11658o;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f11649e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11650f;
        if (charSequence != null) {
            return charSequence;
        }
        return this.f11649e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f11661r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        if (this.f11658o != null) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f11644B;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        if ((this.f11667x & 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        if ((this.f11667x & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        if ((this.f11667x & 16) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        if ((this.f11667x & 8) == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i6;
        this.f11669z = view;
        if (view != null && view.getId() == -1 && (i6 = this.f11645a) > 0) {
            view.setId(i6);
        }
        h hVar = this.f11657n;
        hVar.f11633k = true;
        hVar.o(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.j == c6) {
            return this;
        }
        this.j = Character.toLowerCase(c6);
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z3) {
        int i6 = this.f11667x;
        int i7 = (z3 ? 1 : 0) | (i6 & (-2));
        this.f11667x = i7;
        if (i6 != i7) {
            this.f11657n.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z3) {
        boolean z4;
        int i6;
        int i7 = this.f11667x;
        int i8 = i7 & 4;
        int i9 = 2;
        h hVar = this.f11657n;
        if (i8 != 0) {
            ArrayList arrayList = hVar.f11629f;
            int size = arrayList.size();
            hVar.s();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = (i) arrayList.get(i10);
                if (iVar.f11646b == this.f11646b && (iVar.f11667x & 4) != 0 && iVar.isCheckable()) {
                    if (iVar == this) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    int i11 = iVar.f11667x;
                    int i12 = i11 & (-3);
                    if (z4) {
                        i6 = 2;
                    } else {
                        i6 = 0;
                    }
                    int i13 = i6 | i12;
                    iVar.f11667x = i13;
                    if (i11 != i13) {
                        iVar.f11657n.o(false);
                    }
                }
            }
            hVar.r();
            return this;
        }
        int i14 = i7 & (-3);
        if (!z3) {
            i9 = 0;
        }
        int i15 = i14 | i9;
        this.f11667x = i15;
        if (i7 != i15) {
            hVar.o(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        c(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z3) {
        if (z3) {
            this.f11667x |= 16;
        } else {
            this.f11667x &= -17;
        }
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f11656m = 0;
        this.f11655l = drawable;
        this.f11666w = true;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11662s = colorStateList;
        this.f11664u = true;
        this.f11666w = true;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11663t = mode;
        this.f11665v = true;
        this.f11666w = true;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f11651g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f11652h == c6) {
            return this;
        }
        this.f11652h = c6;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f11643A = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11659p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7) {
        this.f11652h = c6;
        this.j = Character.toLowerCase(c7);
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f11668y = i6;
        h hVar = this.f11657n;
        hVar.f11633k = true;
        hVar.o(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f11649e = charSequence;
        this.f11657n.o(false);
        r rVar = this.f11658o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11650f = charSequence;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        e(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z3) {
        int i6;
        int i7 = this.f11667x;
        int i8 = i7 & (-9);
        if (z3) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        int i9 = i6 | i8;
        this.f11667x = i9;
        if (i7 != i9) {
            h hVar = this.f11657n;
            hVar.f11631h = true;
            hVar.o(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f11649e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6, int i6) {
        if (this.j == c6 && this.f11654k == i6) {
            return this;
        }
        this.j = Character.toLowerCase(c6);
        this.f11654k = KeyEvent.normalizeMetaState(i6);
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6, int i6) {
        if (this.f11652h == c6 && this.f11653i == i6) {
            return this;
        }
        this.f11652h = c6;
        this.f11653i = KeyEvent.normalizeMetaState(i6);
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f11652h = c6;
        this.f11653i = KeyEvent.normalizeMetaState(i6);
        this.j = Character.toLowerCase(c7);
        this.f11654k = KeyEvent.normalizeMetaState(i7);
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i6) {
        this.f11655l = null;
        this.f11656m = i6;
        this.f11666w = true;
        this.f11657n.o(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i6) {
        setTitle(this.f11657n.f11624a.getString(i6));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i6) {
        int i7;
        h hVar = this.f11657n;
        Context context = hVar.f11624a;
        View inflate = LayoutInflater.from(context).inflate(i6, (ViewGroup) new LinearLayout(context), false);
        this.f11669z = inflate;
        if (inflate != null && inflate.getId() == -1 && (i7 = this.f11645a) > 0) {
            inflate.setId(i7);
        }
        hVar.f11633k = true;
        hVar.o(true);
        return this;
    }
}
