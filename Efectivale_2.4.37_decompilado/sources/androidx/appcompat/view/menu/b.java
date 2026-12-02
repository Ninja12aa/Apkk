package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import java.util.ArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b implements MenuPresenter {

    /* renamed from: b, reason: collision with root package name */
    protected Context f1022b;

    /* renamed from: e, reason: collision with root package name */
    protected Context f1023e;

    /* renamed from: f, reason: collision with root package name */
    protected MenuBuilder f1024f;

    /* renamed from: g, reason: collision with root package name */
    protected LayoutInflater f1025g;

    /* renamed from: h, reason: collision with root package name */
    protected LayoutInflater f1026h;

    /* renamed from: i, reason: collision with root package name */
    private MenuPresenter.Callback f1027i;

    /* renamed from: j, reason: collision with root package name */
    private int f1028j;

    /* renamed from: k, reason: collision with root package name */
    private int f1029k;

    /* renamed from: l, reason: collision with root package name */
    protected MenuView f1030l;

    /* renamed from: m, reason: collision with root package name */
    private int f1031m;

    public b(Context context, int i6, int i7) {
        this.f1022b = context;
        this.f1025g = LayoutInflater.from(context);
        this.f1028j = i6;
        this.f1029k = i7;
    }

    protected void a(View view, int i6) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f1030l).addView(view, i6);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        MenuPresenter.Callback callback = this.f1027i;
        if (callback != null) {
            callback.b(menuBuilder, z6);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        g gVar;
        ViewGroup viewGroup = (ViewGroup) this.f1030l;
        if (viewGroup != null) {
            MenuBuilder menuBuilder = this.f1024f;
            int i6 = 0;
            if (menuBuilder != null) {
                menuBuilder.t();
                ArrayList G = this.f1024f.G();
                int size = G.size();
                int i7 = 0;
                for (int i8 = 0; i8 < size; i8++) {
                    g gVar2 = (g) G.get(i8);
                    if (s(i7, gVar2)) {
                        View childAt = viewGroup.getChildAt(i7);
                        if (childAt instanceof MenuView.ItemView) {
                            gVar = ((MenuView.ItemView) childAt).getItemData();
                        } else {
                            gVar = null;
                        }
                        View p6 = p(gVar2, childAt, viewGroup);
                        if (gVar2 != gVar) {
                            p6.setPressed(false);
                            p6.jumpDrawablesToCurrentState();
                        }
                        if (p6 != childAt) {
                            a(p6, i7);
                        }
                        i7++;
                    }
                }
                i6 = i7;
            }
            while (i6 < viewGroup.getChildCount()) {
                if (!n(viewGroup, i6)) {
                    i6++;
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean e(MenuBuilder menuBuilder, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean f(MenuBuilder menuBuilder, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void g(MenuPresenter.Callback callback) {
        this.f1027i = callback;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
        return this.f1031m;
    }

    public abstract void h(g gVar, MenuView.ItemView itemView);

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void i(Context context, MenuBuilder menuBuilder) {
        this.f1023e = context;
        this.f1026h = LayoutInflater.from(context);
        this.f1024f = menuBuilder;
    }

    public MenuView.ItemView k(ViewGroup viewGroup) {
        return (MenuView.ItemView) this.f1025g.inflate(this.f1029k, viewGroup, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [androidx.appcompat.view.menu.MenuBuilder] */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean l(m mVar) {
        MenuPresenter.Callback callback = this.f1027i;
        m mVar2 = mVar;
        if (callback != null) {
            if (mVar == null) {
                mVar2 = this.f1024f;
            }
            return callback.c(mVar2);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean n(ViewGroup viewGroup, int i6) {
        viewGroup.removeViewAt(i6);
        return true;
    }

    public MenuPresenter.Callback o() {
        return this.f1027i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View p(g gVar, View view, ViewGroup viewGroup) {
        MenuView.ItemView itemView;
        if (view instanceof MenuView.ItemView) {
            itemView = (MenuView.ItemView) view;
        } else {
            itemView = k(viewGroup);
        }
        h(gVar, itemView);
        return (View) itemView;
    }

    public MenuView q(ViewGroup viewGroup) {
        if (this.f1030l == null) {
            MenuView menuView = (MenuView) this.f1025g.inflate(this.f1028j, viewGroup, false);
            this.f1030l = menuView;
            menuView.b(this.f1024f);
            c(true);
        }
        return this.f1030l;
    }

    public void r(int i6) {
        this.f1031m = i6;
    }

    public abstract boolean s(int i6, g gVar);
}
