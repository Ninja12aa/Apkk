package androidx.appcompat.app;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;

/* loaded from: classes.dex */
public abstract class b implements DrawerLayout.d {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0011b f1034a;

    /* renamed from: b, reason: collision with root package name */
    private final DrawerLayout f1035b;

    /* renamed from: c, reason: collision with root package name */
    private h.d f1036c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1037d;

    /* renamed from: e, reason: collision with root package name */
    private Drawable f1038e;

    /* renamed from: f, reason: collision with root package name */
    boolean f1039f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1040g;

    /* renamed from: h, reason: collision with root package name */
    private final int f1041h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1042i;

    /* renamed from: j, reason: collision with root package name */
    View.OnClickListener f1043j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1044k;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            b bVar = b.this;
            if (bVar.f1039f) {
                bVar.l();
                return;
            }
            View.OnClickListener onClickListener = bVar.f1043j;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* renamed from: androidx.appcompat.app.b$b, reason: collision with other inner class name */
    public interface InterfaceC0011b {
        boolean a();

        Context b();

        void c(Drawable drawable, int i10);

        Drawable d();
    }

    public interface c {
        InterfaceC0011b getDrawerToggleDelegate();
    }

    private static class d implements InterfaceC0011b {

        /* renamed from: a, reason: collision with root package name */
        private final Activity f1046a;

        static class a {
            static void a(ActionBar actionBar, int i10) {
                actionBar.setHomeActionContentDescription(i10);
            }

            static void b(ActionBar actionBar, Drawable drawable) {
                actionBar.setHomeAsUpIndicator(drawable);
            }
        }

        d(Activity activity) {
            this.f1046a = activity;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public boolean a() {
            ActionBar actionBar = this.f1046a.getActionBar();
            return (actionBar == null || (actionBar.getDisplayOptions() & 4) == 0) ? false : true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Context b() {
            ActionBar actionBar = this.f1046a.getActionBar();
            return actionBar != null ? actionBar.getThemedContext() : this.f1046a;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public void c(Drawable drawable, int i10) {
            ActionBar actionBar = this.f1046a.getActionBar();
            if (actionBar != null) {
                a.b(actionBar, drawable);
                a.a(actionBar, i10);
            }
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Drawable d() {
            TypedArray obtainStyledAttributes = b().obtainStyledAttributes(null, new int[]{R.attr.homeAsUpIndicator}, R.attr.actionBarStyle, 0);
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            obtainStyledAttributes.recycle();
            return drawable;
        }
    }

    static class e implements InterfaceC0011b {

        /* renamed from: a, reason: collision with root package name */
        final Toolbar f1047a;

        /* renamed from: b, reason: collision with root package name */
        final Drawable f1048b;

        /* renamed from: c, reason: collision with root package name */
        final CharSequence f1049c;

        e(Toolbar toolbar) {
            this.f1047a = toolbar;
            this.f1048b = toolbar.getNavigationIcon();
            this.f1049c = toolbar.getNavigationContentDescription();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public boolean a() {
            return true;
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Context b() {
            return this.f1047a.getContext();
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public void c(Drawable drawable, int i10) {
            this.f1047a.setNavigationIcon(drawable);
            e(i10);
        }

        @Override // androidx.appcompat.app.b.InterfaceC0011b
        public Drawable d() {
            return this.f1048b;
        }

        public void e(int i10) {
            if (i10 == 0) {
                this.f1047a.setNavigationContentDescription(this.f1049c);
            } else {
                this.f1047a.setNavigationContentDescription(i10);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    b(Activity activity, Toolbar toolbar, DrawerLayout drawerLayout, h.d dVar, int i10, int i11) {
        this.f1037d = true;
        this.f1039f = true;
        this.f1044k = false;
        if (toolbar != null) {
            this.f1034a = new e(toolbar);
            toolbar.setNavigationOnClickListener(new a());
        } else if (activity instanceof c) {
            this.f1034a = ((c) activity).getDrawerToggleDelegate();
        } else {
            this.f1034a = new d(activity);
        }
        this.f1035b = drawerLayout;
        this.f1041h = i10;
        this.f1042i = i11;
        if (dVar == null) {
            this.f1036c = new h.d(this.f1034a.b());
        } else {
            this.f1036c = dVar;
        }
        this.f1038e = e();
    }

    private void j(float f10) {
        h.d dVar;
        boolean z10;
        if (f10 != 1.0f) {
            if (f10 == 0.0f) {
                dVar = this.f1036c;
                z10 = false;
            }
            this.f1036c.e(f10);
        }
        dVar = this.f1036c;
        z10 = true;
        dVar.g(z10);
        this.f1036c.e(f10);
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void c(int i10) {
    }

    @Override // androidx.drawerlayout.widget.DrawerLayout.d
    public void d(View view, float f10) {
        if (this.f1037d) {
            j(Math.min(1.0f, Math.max(0.0f, f10)));
        } else {
            j(0.0f);
        }
    }

    Drawable e() {
        return this.f1034a.d();
    }

    public void f(Configuration configuration) {
        if (!this.f1040g) {
            this.f1038e = e();
        }
        k();
    }

    public boolean g(MenuItem menuItem) {
        if (menuItem == null || menuItem.getItemId() != 16908332 || !this.f1039f) {
            return false;
        }
        l();
        return true;
    }

    void h(Drawable drawable, int i10) {
        if (!this.f1044k && !this.f1034a.a()) {
            Log.w("ActionBarDrawerToggle", "DrawerToggle may not show up because NavigationIcon is not visible. You may need to call actionbar.setDisplayHomeAsUpEnabled(true);");
            this.f1044k = true;
        }
        this.f1034a.c(drawable, i10);
    }

    public void i(boolean z10) {
        Drawable drawable;
        int i10;
        if (z10 != this.f1039f) {
            if (z10) {
                drawable = this.f1036c;
                i10 = this.f1035b.C(8388611) ? this.f1042i : this.f1041h;
            } else {
                drawable = this.f1038e;
                i10 = 0;
            }
            h(drawable, i10);
            this.f1039f = z10;
        }
    }

    public void k() {
        j(this.f1035b.C(8388611) ? 1.0f : 0.0f);
        if (this.f1039f) {
            h(this.f1036c, this.f1035b.C(8388611) ? this.f1042i : this.f1041h);
        }
    }

    void l() {
        int q10 = this.f1035b.q(8388611);
        if (this.f1035b.F(8388611) && q10 != 2) {
            this.f1035b.d(8388611);
        } else if (q10 != 1) {
            this.f1035b.K(8388611);
        }
    }

    public b(Activity activity, DrawerLayout drawerLayout, int i10, int i11) {
        this(activity, null, drawerLayout, null, i10, i11);
    }
}
