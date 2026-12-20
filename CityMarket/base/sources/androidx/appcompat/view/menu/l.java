package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.citymarket.nuevaapp.R;
import p253q.K;
import p253q.S;

/* JADX INFO: compiled from: StandardMenuPopup.java */
/* JADX INFO: loaded from: classes.dex */
public final class l extends p237p.d implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, View.OnKeyListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f11179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f11180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f11181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f11182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f11183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f11184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f11185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final S f11186i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public i.a f11189l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public View f11190m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f11191n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public j.a f11192o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewTreeObserver f11193p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11194q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f11195r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f11196s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f11198u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f11187j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final b f11188k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11197t = 0;

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            l lVar = l.this;
            if (lVar.a()) {
                S s10 = lVar.f11186i;
                if (s10.f34672y) {
                    return;
                }
                View view = lVar.f11191n;
                if (view == null || !view.isShown()) {
                    lVar.dismiss();
                } else {
                    s10.show();
                }
            }
        }
    }

    /* JADX INFO: compiled from: StandardMenuPopup.java */
    public class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l lVar = l.this;
            ViewTreeObserver viewTreeObserver = lVar.f11193p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    lVar.f11193p = view.getViewTreeObserver();
                }
                lVar.f11193p.removeGlobalOnLayoutListener(lVar.f11187j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public l(Context context, f fVar, View view, int i10, int i11, boolean z10) {
        this.f11179b = context;
        this.f11180c = fVar;
        this.f11182e = z10;
        this.f11181d = new e(fVar, LayoutInflater.from(context), z10, R.layout.abc_popup_menu_item_layout);
        this.f11184g = i10;
        this.f11185h = i11;
        Resources resources = context.getResources();
        this.f11183f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f11190m = view;
        this.f11186i = new S(context, null, i10, i11);
        fVar.b(this, context);
    }

    @Override // p237p.f
    public final boolean a() {
        return !this.f11194q && this.f11186i.f34673z.isShowing();
    }

    @Override // androidx.appcompat.view.menu.j
    public final void b(f fVar, boolean z10) {
        if (fVar != this.f11180c) {
            return;
        }
        dismiss();
        j.a aVar = this.f11192o;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void c(boolean z10) {
        this.f11195r = false;
        e eVar = this.f11181d;
        if (eVar != null) {
            eVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean d() {
        return false;
    }

    @Override // p237p.f
    public final void dismiss() {
        if (a()) {
            this.f11186i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public final void e(j.a aVar) {
        this.f11192o = aVar;
    }

    @Override // p237p.f
    public final K h() {
        return this.f11186i.f34650c;
    }

    @Override // androidx.appcompat.view.menu.j
    public final boolean i(m mVar) {
        if (mVar.hasVisibleItems()) {
            i iVar = new i(this.f11179b, mVar, this.f11191n, this.f11182e, this.f11184g, this.f11185h);
            j.a aVar = this.f11192o;
            iVar.f11174i = aVar;
            p237p.d dVar = iVar.f11175j;
            if (dVar != null) {
                dVar.e(aVar);
            }
            boolean zT = p237p.d.t(mVar);
            iVar.f11173h = zT;
            p237p.d dVar2 = iVar.f11175j;
            if (dVar2 != null) {
                dVar2.n(zT);
            }
            iVar.f11176k = this.f11189l;
            this.f11189l = null;
            this.f11180c.c(false);
            S s10 = this.f11186i;
            int width = s10.f34653f;
            int iM = s10.m();
            if ((Gravity.getAbsoluteGravity(this.f11197t, this.f11190m.getLayoutDirection()) & 7) == 5) {
                width += this.f11190m.getWidth();
            }
            if (!iVar.b()) {
                if (iVar.f11171f != null) {
                    iVar.d(width, iM, true, true);
                }
            }
            j.a aVar2 = this.f11192o;
            if (aVar2 != null) {
                aVar2.c(mVar);
            }
            return true;
        }
        return false;
    }

    @Override // p237p.d
    public final void k(f fVar) {
    }

    @Override // p237p.d
    public final void m(View view) {
        this.f11190m = view;
    }

    @Override // p237p.d
    public final void n(boolean z10) {
        this.f11181d.f11104c = z10;
    }

    @Override // p237p.d
    public final void o(int i10) {
        this.f11197t = i10;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f11194q = true;
        this.f11180c.c(true);
        ViewTreeObserver viewTreeObserver = this.f11193p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f11193p = this.f11191n.getViewTreeObserver();
            }
            this.f11193p.removeGlobalOnLayoutListener(this.f11187j);
            this.f11193p = null;
        }
        this.f11191n.removeOnAttachStateChangeListener(this.f11188k);
        i.a aVar = this.f11189l;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p237p.d
    public final void p(int i10) {
        this.f11186i.f34653f = i10;
    }

    @Override // p237p.d
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.f11189l = (i.a) onDismissListener;
    }

    @Override // p237p.d
    public final void r(boolean z10) {
        this.f11198u = z10;
    }

    @Override // p237p.d
    public final void s(int i10) {
        this.f11186i.j(i10);
    }

    @Override // p237p.f
    public final void show() {
        View view;
        if (a()) {
            return;
        }
        if (this.f11194q || (view = this.f11190m) == null) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
        this.f11191n = view;
        S s10 = this.f11186i;
        s10.f34673z.setOnDismissListener(this);
        s10.f34663p = this;
        s10.f34672y = true;
        s10.f34673z.setFocusable(true);
        View view2 = this.f11191n;
        boolean z10 = this.f11193p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f11193p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f11187j);
        }
        view2.addOnAttachStateChangeListener(this.f11188k);
        s10.f34662o = view2;
        s10.f34659l = this.f11197t;
        boolean z11 = this.f11195r;
        Context context = this.f11179b;
        e eVar = this.f11181d;
        if (!z11) {
            this.f11196s = p237p.d.l(eVar, context, this.f11183f);
            this.f11195r = true;
        }
        s10.q(this.f11196s);
        s10.f34673z.setInputMethodMode(2);
        Rect rect = this.f34160a;
        s10.f34671x = rect != null ? new Rect(rect) : null;
        s10.show();
        K k10 = s10.f34650c;
        k10.setOnKeyListener(this);
        if (this.f11198u) {
            f fVar = this.f11180c;
            if (fVar.f11121m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) k10, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(fVar.f11121m);
                }
                frameLayout.setEnabled(false);
                k10.addHeaderView(frameLayout, null, false);
            }
        }
        s10.o(eVar);
        s10.show();
    }
}
