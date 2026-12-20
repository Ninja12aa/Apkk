package androidx.appcompat.widget;

import E0.L;
import E0.X;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.Toolbar.f;
import p253q.D;
import p253q.I;
import p253q.V;
import p253q.d0;

/* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f11519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f11521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f11522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f11523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Drawable f11524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f11526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f11527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f11528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f11529k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11530l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public androidx.appcompat.widget.a f11531m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f11532n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f11533o;

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    public class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p237p.a f11534a;

        public a() {
            this.f11534a = new p237p.a(d.this.f11519a.getContext(), 0, R.id.home, 0, 0, d.this.f11526h);
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            d dVar = d.this;
            Window.Callback callback = dVar.f11529k;
            if (callback == null || !dVar.f11530l) {
                return;
            }
            callback.onMenuItemSelected(0, this.f11534a);
        }
    }

    /* JADX INFO: compiled from: ToolbarWidgetWrapper.java */
    public class b extends X {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11536a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f11537b;

        public b(int i10) {
            this.f11537b = i10;
        }

        @Override // E0.X, E0.W
        public final void a() {
            this.f11536a = true;
        }

        @Override // E0.X, E0.W
        public final void b() {
            if (this.f11536a) {
                return;
            }
            d.this.f11519a.setVisibility(this.f11537b);
        }

        @Override // E0.X, E0.W
        public final void c() {
            d.this.f11519a.setVisibility(0);
        }
    }

    public d(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, com.citymarket.nuevaapp.R.string.abc_action_bar_up_description, com.citymarket.nuevaapp.R.drawable.abc_ic_ab_back_material);
    }

    public d(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f11532n = 0;
        this.f11519a = toolbar;
        this.f11526h = toolbar.getTitle();
        this.f11527i = toolbar.getSubtitle();
        this.f11525g = this.f11526h != null;
        this.f11524f = toolbar.getNavigationIcon();
        d0 d0VarG = d0.g(toolbar.getContext(), null, p142j.a.f30487a, com.citymarket.nuevaapp.R.attr.actionBarStyle, 0);
        int i12 = 15;
        this.f11533o = d0VarG.b(15);
        if (z10) {
            TypedArray typedArray = d0VarG.f34760b;
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                setTitle(text);
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f11527i = text2;
                if ((this.f11520b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableB = d0VarG.b(20);
            if (drawableB != null) {
                this.f11523e = drawableB;
                u();
            }
            Drawable drawableB2 = d0VarG.b(17);
            if (drawableB2 != null) {
                setIcon(drawableB2);
            }
            if (this.f11524f == null && (drawable = this.f11533o) != null) {
                this.f11524f = drawable;
                int i13 = this.f11520b & 4;
                Toolbar toolbar2 = this.f11519a;
                if (i13 != 0) {
                    toolbar2.setNavigationIcon(drawable);
                } else {
                    toolbar2.setNavigationIcon((Drawable) null);
                }
            }
            j(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f11521c;
                if (view != null && (this.f11520b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f11521c = viewInflate;
                if (viewInflate != null && (this.f11520b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                j(this.f11520b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                if (toolbar.f11444t == null) {
                    toolbar.f11444t = new V();
                }
                toolbar.f11444t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f11436l = resourceId2;
                D d10 = toolbar.f11426b;
                if (d10 != null) {
                    d10.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.f11437m = resourceId3;
                D d11 = toolbar.f11427c;
                if (d11 != null) {
                    d11.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f11533o = toolbar.getNavigationIcon();
            } else {
                i12 = 11;
            }
            this.f11520b = i12;
        }
        d0VarG.h();
        if (i10 != this.f11532n) {
            this.f11532n = i10;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i14 = this.f11532n;
                q(i14 != 0 ? toolbar.getContext().getString(i14) : null);
            }
        }
        this.f11528j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new a());
    }

    @Override // p253q.I
    public final boolean a() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f11519a.f11425a;
        return (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || !aVar.n()) ? false : true;
    }

    @Override // p253q.I
    public final void b() {
        this.f11530l = true;
    }

    @Override // p253q.I
    public final boolean c() {
        ActionMenuView actionMenuView;
        Toolbar toolbar = this.f11519a;
        return toolbar.getVisibility() == 0 && (actionMenuView = toolbar.f11425a) != null && actionMenuView.f11264s;
    }

    @Override // p253q.I
    public final void collapseActionView() {
        Toolbar.f fVar = this.f11519a.f11417M;
        h hVar = fVar == null ? null : fVar.f11456b;
        if (hVar != null) {
            hVar.collapseActionView();
        }
    }

    @Override // p253q.I
    public final void d(f fVar, j.a aVar) {
        androidx.appcompat.widget.a aVar2 = this.f11531m;
        Toolbar toolbar = this.f11519a;
        if (aVar2 == null) {
            this.f11531m = new androidx.appcompat.widget.a(toolbar.getContext());
        }
        androidx.appcompat.widget.a aVar3 = this.f11531m;
        aVar3.f11052e = aVar;
        if (fVar == null && toolbar.f11425a == null) {
            return;
        }
        toolbar.e();
        f fVar2 = toolbar.f11425a.f11261p;
        if (fVar2 == fVar) {
            return;
        }
        if (fVar2 != null) {
            fVar2.r(toolbar.f11416L);
            fVar2.r(toolbar.f11417M);
        }
        if (toolbar.f11417M == null) {
            toolbar.f11417M = toolbar.new f();
        }
        aVar3.f11473q = true;
        if (fVar != null) {
            fVar.b(aVar3, toolbar.f11434j);
            fVar.b(toolbar.f11417M, toolbar.f11434j);
        } else {
            aVar3.g(toolbar.f11434j, null);
            toolbar.f11417M.g(toolbar.f11434j, null);
            aVar3.c(true);
            toolbar.f11417M.c(true);
        }
        toolbar.f11425a.setPopupTheme(toolbar.f11435k);
        toolbar.f11425a.setPresenter(aVar3);
        toolbar.f11416L = aVar3;
        toolbar.u();
    }

    @Override // p253q.I
    public final boolean e() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f11519a.f11425a;
        return (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || (aVar.f11477u == null && !aVar.n())) ? false : true;
    }

    @Override // p253q.I
    public final boolean f() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f11519a.f11425a;
        return (actionMenuView == null || (aVar = actionMenuView.f11265t) == null || !aVar.m()) ? false : true;
    }

    @Override // p253q.I
    public final boolean g() {
        return this.f11519a.t();
    }

    @Override // p253q.I
    public final Context getContext() {
        return this.f11519a.getContext();
    }

    @Override // p253q.I
    public final CharSequence getTitle() {
        return this.f11519a.getTitle();
    }

    @Override // p253q.I
    public final void h() {
        androidx.appcompat.widget.a aVar;
        ActionMenuView actionMenuView = this.f11519a.f11425a;
        if (actionMenuView == null || (aVar = actionMenuView.f11265t) == null) {
            return;
        }
        aVar.m();
        androidx.appcompat.widget.a.C0156a c0156a = aVar.f11476t;
        if (c0156a == null || !c0156a.b()) {
            return;
        }
        c0156a.f11175j.dismiss();
    }

    @Override // p253q.I
    public final boolean i() {
        Toolbar.f fVar = this.f11519a.f11417M;
        return (fVar == null || fVar.f11456b == null) ? false : true;
    }

    @Override // p253q.I
    public final void j(int i10) {
        View view;
        int i11 = this.f11520b ^ i10;
        this.f11520b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    t();
                }
                int i12 = this.f11520b & 4;
                Toolbar toolbar = this.f11519a;
                if (i12 != 0) {
                    Drawable drawable = this.f11524f;
                    if (drawable == null) {
                        drawable = this.f11533o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i11 & 3) != 0) {
                u();
            }
            int i13 = i11 & 8;
            Toolbar toolbar2 = this.f11519a;
            if (i13 != 0) {
                if ((i10 & 8) != 0) {
                    toolbar2.setTitle(this.f11526h);
                    toolbar2.setSubtitle(this.f11527i);
                } else {
                    toolbar2.setTitle((CharSequence) null);
                    toolbar2.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f11521c) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // p253q.I
    public final void k() {
    }

    @Override // p253q.I
    public final void l(int i10) {
        this.f11523e = i10 != 0 ? p175l.a.a(this.f11519a.getContext(), i10) : null;
        u();
    }

    @Override // p253q.I
    public final E0.V m(int i10, long j10) {
        E0.V vA = L.a(this.f11519a);
        vA.a(i10 == 0 ? 1.0f : 0.0f);
        vA.c(j10);
        vA.d(new b(i10));
        return vA;
    }

    @Override // p253q.I
    public final void n(int i10) {
        this.f11519a.setVisibility(i10);
    }

    @Override // p253q.I
    public final int o() {
        return this.f11520b;
    }

    @Override // p253q.I
    public final void p() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // p253q.I
    public final void q(String str) {
        this.f11528j = str;
        t();
    }

    @Override // p253q.I
    public final void r() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // p253q.I
    public final void s(boolean z10) {
        this.f11519a.setCollapsible(z10);
    }

    @Override // p253q.I
    public final void setIcon(int i10) {
        setIcon(i10 != 0 ? p175l.a.a(this.f11519a.getContext(), i10) : null);
    }

    @Override // p253q.I
    public final void setIcon(Drawable drawable) {
        this.f11522d = drawable;
        u();
    }

    @Override // p253q.I
    public final void setTitle(CharSequence charSequence) {
        this.f11525g = true;
        this.f11526h = charSequence;
        if ((this.f11520b & 8) != 0) {
            Toolbar toolbar = this.f11519a;
            toolbar.setTitle(charSequence);
            if (this.f11525g) {
                L.o(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // p253q.I
    public final void setWindowCallback(Window.Callback callback) {
        this.f11529k = callback;
    }

    @Override // p253q.I
    public final void setWindowTitle(CharSequence charSequence) {
        if (this.f11525g) {
            return;
        }
        this.f11526h = charSequence;
        if ((this.f11520b & 8) != 0) {
            Toolbar toolbar = this.f11519a;
            toolbar.setTitle(charSequence);
            if (this.f11525g) {
                L.o(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final void t() {
        if ((this.f11520b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f11528j);
            Toolbar toolbar = this.f11519a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f11532n);
            } else {
                toolbar.setNavigationContentDescription(this.f11528j);
            }
        }
    }

    public final void u() {
        Drawable drawable;
        int i10 = this.f11520b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f11523e) == null) {
            drawable = this.f11522d;
        }
        this.f11519a.setLogo(drawable);
    }
}
