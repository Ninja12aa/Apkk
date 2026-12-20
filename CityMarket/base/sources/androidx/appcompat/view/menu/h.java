package androidx.appcompat.view.menu;

import E0.AbstractC0581b;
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
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: compiled from: MenuItemImpl.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p365x0.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public AbstractC0581b f11136A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f11137B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f11143e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f11144f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f11145g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f11146h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f11148j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f11150l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f11152n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public m f11153o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f11154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f11155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f11156r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f11163y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f11164z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11147i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11149k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f11151m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f11157s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuff.Mode f11158t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11159u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11160v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f11161w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f11162x = 16;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f11138C = false;

    /* JADX INFO: compiled from: MenuItemImpl.java */
    public class a {
        public a() {
        }
    }

    public h(f fVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f11152n = fVar;
        this.f11139a = i11;
        this.f11140b = i10;
        this.f11141c = i12;
        this.f11142d = i13;
        this.f11143e = charSequence;
        this.f11163y = i14;
    }

    public static void c(int i10, int i11, String str, StringBuilder sb2) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    @Override // p365x0.b
    public final AbstractC0581b a() {
        return this.f11136A;
    }

    @Override // p365x0.b
    @NonNull
    public final p365x0.b b(AbstractC0581b abstractC0581b) {
        AbstractC0581b abstractC0581b2 = this.f11136A;
        if (abstractC0581b2 != null) {
            abstractC0581b2.f1560a = null;
        }
        this.f11164z = null;
        this.f11136A = abstractC0581b;
        this.f11152n.p(true);
        AbstractC0581b abstractC0581b3 = this.f11136A;
        if (abstractC0581b3 != null) {
            abstractC0581b3.h(new a());
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f11163y & 8) == 0) {
            return false;
        }
        if (this.f11164z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f11137B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f11152n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f11161w && (this.f11159u || this.f11160v)) {
            drawable = drawable.mutate();
            if (this.f11159u) {
                p334v0.a.C0478a.h(drawable, this.f11157s);
            }
            if (this.f11160v) {
                p334v0.a.C0478a.i(drawable, this.f11158t);
            }
            this.f11161w = false;
        }
        return drawable;
    }

    public final boolean e() {
        AbstractC0581b abstractC0581b;
        if ((this.f11163y & 8) == 0) {
            return false;
        }
        if (this.f11164z == null && (abstractC0581b = this.f11136A) != null) {
            this.f11164z = abstractC0581b.d(this);
        }
        return this.f11164z != null;
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f11137B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f11152n.f(this);
        }
        return false;
    }

    public final boolean f() {
        return (this.f11162x & 32) == 32;
    }

    public final void g(boolean z10) {
        if (z10) {
            this.f11162x |= 32;
        } else {
            this.f11162x &= -33;
        }
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f11164z;
        if (view != null) {
            return view;
        }
        AbstractC0581b abstractC0581b = this.f11136A;
        if (abstractC0581b == null) {
            return null;
        }
        View viewD = abstractC0581b.d(this);
        this.f11164z = viewD;
        return viewD;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f11149k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f11148j;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f11155q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f11140b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f11150l;
        if (drawable != null) {
            return d(drawable);
        }
        int i10 = this.f11151m;
        if (i10 == 0) {
            return null;
        }
        Drawable drawableA = p175l.a.a(this.f11152n.f11109a, i10);
        this.f11151m = 0;
        this.f11150l = drawableA;
        return d(drawableA);
    }

    @Override // p365x0.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f11157s;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f11158t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f11145g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f11139a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f11147i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f11146h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f11141c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f11153o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f11143e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f11144f;
        return charSequence != null ? charSequence : this.f11143e;
    }

    @Override // p365x0.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f11156r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f11153o != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f11138C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f11162x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f11162x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f11162x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        AbstractC0581b abstractC0581b = this.f11136A;
        if (abstractC0581b == null || !abstractC0581b.g()) {
            return (this.f11162x & 8) == 0;
        }
        return (this.f11162x & 8) == 0 && this.f11136A.b();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i10) {
        int i11;
        Context context = this.f11152n.f11109a;
        View viewInflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f11164z = viewInflate;
        this.f11136A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i11 = this.f11139a) > 0) {
            viewInflate.setId(i11);
        }
        f fVar = this.f11152n;
        fVar.f11119k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(View view) {
        int i10;
        this.f11164z = view;
        this.f11136A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f11139a) > 0) {
            view.setId(i10);
        }
        f fVar = this.f11152n;
        fVar.f11119k = true;
        fVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c10) {
        if (this.f11148j == c10) {
            return this;
        }
        this.f11148j = Character.toLowerCase(c10);
        this.f11152n.p(false);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c10, int i10) {
        if (this.f11148j == c10 && this.f11149k == i10) {
            return this;
        }
        this.f11148j = Character.toLowerCase(c10);
        this.f11149k = KeyEvent.normalizeMetaState(i10);
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i10 = this.f11162x;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.f11162x = i11;
        if (i10 != i11) {
            this.f11152n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i10 = this.f11162x;
        if ((i10 & 4) != 0) {
            f fVar = this.f11152n;
            fVar.getClass();
            ArrayList<h> arrayList = fVar.f11114f;
            int size = arrayList.size();
            fVar.w();
            for (int i11 = 0; i11 < size; i11++) {
                h hVar = arrayList.get(i11);
                if (hVar.f11140b == this.f11140b && (hVar.f11162x & 4) != 0 && hVar.isCheckable()) {
                    boolean z11 = hVar == this;
                    int i12 = hVar.f11162x;
                    int i13 = (z11 ? 2 : 0) | (i12 & (-3));
                    hVar.f11162x = i13;
                    if (i12 != i13) {
                        hVar.f11152n.p(false);
                    }
                }
            }
            fVar.v();
        } else {
            int i14 = (i10 & (-3)) | (z10 ? 2 : 0);
            this.f11162x = i14;
            if (i10 != i14) {
                this.f11152n.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final p365x0.b setContentDescription(CharSequence charSequence) {
        this.f11155q = charSequence;
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        if (z10) {
            this.f11162x |= 16;
        } else {
            this.f11162x &= -17;
        }
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f11150l = null;
        this.f11151m = i10;
        this.f11161w = true;
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f11151m = 0;
        this.f11150l = drawable;
        this.f11161w = true;
        this.f11152n.p(false);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f11157s = colorStateList;
        this.f11159u = true;
        this.f11161w = true;
        this.f11152n.p(false);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f11158t = mode;
        this.f11160v = true;
        this.f11161w = true;
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f11145g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c10) {
        if (this.f11146h == c10) {
            return this;
        }
        this.f11146h = c10;
        this.f11152n.p(false);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c10, int i10) {
        if (this.f11146h == c10 && this.f11147i == i10) {
            return this;
        }
        this.f11146h = c10;
        this.f11147i = KeyEvent.normalizeMetaState(i10);
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f11137B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f11154p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c10, char c11) {
        this.f11146h = c10;
        this.f11148j = Character.toLowerCase(c11);
        this.f11152n.p(false);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c10, char c11, int i10, int i11) {
        this.f11146h = c10;
        this.f11147i = KeyEvent.normalizeMetaState(i10);
        this.f11148j = Character.toLowerCase(c11);
        this.f11149k = KeyEvent.normalizeMetaState(i11);
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f11163y = i10;
        f fVar = this.f11152n;
        fVar.f11119k = true;
        fVar.p(true);
    }

    @Override // android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f11152n.f11109a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f11143e = charSequence;
        this.f11152n.p(false);
        m mVar = this.f11153o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f11144f = charSequence;
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // p365x0.b, android.view.MenuItem
    @NonNull
    public final p365x0.b setTooltipText(CharSequence charSequence) {
        this.f11156r = charSequence;
        this.f11152n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10 = this.f11162x;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.f11162x = i11;
        if (i10 != i11) {
            f fVar = this.f11152n;
            fVar.f11116h = true;
            fVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f11143e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }
}
