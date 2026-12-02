package m;

import B0.d0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.github.dart_lang.jni.R;
import n.AbstractC1416d0;
import n.C1424h0;
import n.C1426i0;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q extends j implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* renamed from: L, reason: collision with root package name */
    public final Context f11682L;

    /* renamed from: M, reason: collision with root package name */
    public final h f11683M;

    /* renamed from: Q, reason: collision with root package name */
    public final f f11684Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f11685X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f11686Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f11687Z;

    /* renamed from: a0, reason: collision with root package name */
    public final C1426i0 f11688a0;

    /* renamed from: d0, reason: collision with root package name */
    public PopupWindow.OnDismissListener f11691d0;

    /* renamed from: e0, reason: collision with root package name */
    public View f11692e0;

    /* renamed from: f0, reason: collision with root package name */
    public View f11693f0;

    /* renamed from: g0, reason: collision with root package name */
    public m f11694g0;
    public ViewTreeObserver h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f11695i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f11696j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f11697k0;

    /* renamed from: m0, reason: collision with root package name */
    public boolean f11699m0;

    /* renamed from: b0, reason: collision with root package name */
    public final c f11689b0 = new c(this, 1);

    /* renamed from: c0, reason: collision with root package name */
    public final d0 f11690c0 = new d0(3, this);

    /* renamed from: l0, reason: collision with root package name */
    public int f11698l0 = 0;

    /* JADX WARN: Type inference failed for: r6v1, types: [n.i0, n.d0] */
    public q(Context context, h hVar, View view, int i6, boolean z3) {
        this.f11682L = context;
        this.f11683M = hVar;
        this.f11685X = z3;
        this.f11684Q = new f(hVar, LayoutInflater.from(context), z3, R.layout.abc_popup_menu_item_layout);
        this.f11687Z = i6;
        Resources resources = context.getResources();
        this.f11686Y = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f11692e0 = view;
        this.f11688a0 = new AbstractC1416d0(context, i6);
        hVar.b(this, context);
    }

    @Override // m.p
    public final void a() {
        View view;
        boolean z3;
        Rect rect;
        if (i()) {
            return;
        }
        if (!this.f11695i0 && (view = this.f11692e0) != null) {
            this.f11693f0 = view;
            C1426i0 c1426i0 = this.f11688a0;
            n.r rVar = c1426i0.f11931o0;
            n.r rVar2 = c1426i0.f11931o0;
            rVar.setOnDismissListener(this);
            c1426i0.f11923f0 = this;
            c1426i0.f11930n0 = true;
            rVar2.setFocusable(true);
            View view2 = this.f11693f0;
            if (this.h0 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.h0 = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f11689b0);
            }
            view2.addOnAttachStateChangeListener(this.f11690c0);
            c1426i0.f11922e0 = view2;
            c1426i0.f11920c0 = this.f11698l0;
            boolean z4 = this.f11696j0;
            Context context = this.f11682L;
            f fVar = this.f11684Q;
            if (!z4) {
                this.f11697k0 = j.m(fVar, context, this.f11686Y);
                this.f11696j0 = true;
            }
            int i6 = this.f11697k0;
            Rect rect2 = c1426i0.f11928l0;
            Drawable background = rVar2.getBackground();
            if (background != null) {
                background.getPadding(rect2);
                c1426i0.f11914Q = rect2.left + rect2.right + i6;
            } else {
                c1426i0.f11914Q = i6;
            }
            rVar2.setInputMethodMode(2);
            Rect rect3 = this.f11670H;
            if (rect3 != null) {
                rect = new Rect(rect3);
            } else {
                rect = null;
            }
            c1426i0.f11929m0 = rect;
            c1426i0.a();
            C1424h0 c1424h0 = c1426i0.f11913M;
            c1424h0.setOnKeyListener(this);
            if (this.f11699m0) {
                h hVar = this.f11683M;
                if (hVar.f11634l != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c1424h0, false);
                    TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                    if (textView != null) {
                        textView.setText(hVar.f11634l);
                    }
                    frameLayout.setEnabled(false);
                    c1424h0.addHeaderView(frameLayout, null, false);
                }
            }
            c1426i0.b(fVar);
            c1426i0.a();
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // m.n
    public final void b(h hVar, boolean z3) {
        if (hVar == this.f11683M) {
            dismiss();
            m mVar = this.f11694g0;
            if (mVar != null) {
                mVar.b(hVar, z3);
            }
        }
    }

    @Override // m.n
    public final void c() {
        this.f11696j0 = false;
        f fVar = this.f11684Q;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // m.p
    public final ListView d() {
        return this.f11688a0.f11913M;
    }

    @Override // m.p
    public final void dismiss() {
        if (i()) {
            this.f11688a0.dismiss();
        }
    }

    @Override // m.n
    public final boolean g() {
        return false;
    }

    @Override // m.n
    public final boolean h(r rVar) {
        boolean z3;
        int i6;
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f11682L, rVar, this.f11693f0, this.f11685X, this.f11687Z, 0);
            m mVar = this.f11694g0;
            lVar.f11679h = mVar;
            j jVar = lVar.f11680i;
            if (jVar != null) {
                jVar.j(mVar);
            }
            int size = rVar.f11629f.size();
            int i7 = 0;
            while (true) {
                if (i7 < size) {
                    MenuItem item = rVar.getItem(i7);
                    if (item.isVisible() && item.getIcon() != null) {
                        z3 = true;
                        break;
                    }
                    i7++;
                } else {
                    z3 = false;
                    break;
                }
            }
            lVar.f11678g = z3;
            j jVar2 = lVar.f11680i;
            if (jVar2 != null) {
                jVar2.o(z3);
            }
            lVar.j = this.f11691d0;
            this.f11691d0 = null;
            this.f11683M.c(false);
            C1426i0 c1426i0 = this.f11688a0;
            int i8 = c1426i0.f11915X;
            if (!c1426i0.f11917Z) {
                i6 = 0;
            } else {
                i6 = c1426i0.f11916Y;
            }
            if ((Gravity.getAbsoluteGravity(this.f11698l0, this.f11692e0.getLayoutDirection()) & 7) == 5) {
                i8 += this.f11692e0.getWidth();
            }
            if (!lVar.b()) {
                if (lVar.f11676e != null) {
                    lVar.d(i8, i6, true, true);
                }
            }
            m mVar2 = this.f11694g0;
            if (mVar2 != null) {
                mVar2.y(rVar);
            }
            return true;
        }
        return false;
    }

    @Override // m.p
    public final boolean i() {
        if (!this.f11695i0 && this.f11688a0.f11931o0.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // m.n
    public final void j(m mVar) {
        this.f11694g0 = mVar;
    }

    @Override // m.j
    public final void n(View view) {
        this.f11692e0 = view;
    }

    @Override // m.j
    public final void o(boolean z3) {
        this.f11684Q.f11619c = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f11695i0 = true;
        this.f11683M.c(true);
        ViewTreeObserver viewTreeObserver = this.h0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.h0 = this.f11693f0.getViewTreeObserver();
            }
            this.h0.removeGlobalOnLayoutListener(this.f11689b0);
            this.h0 = null;
        }
        this.f11693f0.removeOnAttachStateChangeListener(this.f11690c0);
        PopupWindow.OnDismissListener onDismissListener = this.f11691d0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i6 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // m.j
    public final void p(int i6) {
        this.f11698l0 = i6;
    }

    @Override // m.j
    public final void q(int i6) {
        this.f11688a0.f11915X = i6;
    }

    @Override // m.j
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f11691d0 = onDismissListener;
    }

    @Override // m.j
    public final void s(boolean z3) {
        this.f11699m0 = z3;
    }

    @Override // m.j
    public final void t(int i6) {
        C1426i0 c1426i0 = this.f11688a0;
        c1426i0.f11916Y = i6;
        c1426i0.f11917Z = true;
    }

    @Override // m.j
    public final void l(h hVar) {
    }
}
