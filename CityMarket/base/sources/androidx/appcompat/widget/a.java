package androidx.appcompat.widget;

import E0.AbstractC0581b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.view.menu.k;
import androidx.appcompat.view.menu.m;
import com.citymarket.nuevaapp.R;
import java.util.ArrayList;
import p253q.C3172q;
import p253q.M;
import p253q.f0;

/* JADX INFO: compiled from: ActionMenuPresenter.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends androidx.appcompat.view.menu.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d f11465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f11466j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11467k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f11471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f11472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11473q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final SparseBooleanArray f11474r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public e f11475s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C0156a f11476t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f11477u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public b f11478v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final f f11479w;

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class C0156a extends i {
        public C0156a(Context context, m mVar, View view) {
            super(context, mVar, view, false, R.attr.actionOverflowMenuStyle);
            if (!mVar.f11201A.f()) {
                View view2 = a.this.f11465i;
                this.f11171f = view2 == null ? (View) a.this.f11055h : view2;
            }
            f fVar = a.this.f11479w;
            this.f11174i = fVar;
            p237p.d dVar = this.f11175j;
            if (dVar != null) {
                dVar.e(fVar);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            a aVar = a.this;
            aVar.f11476t = null;
            aVar.getClass();
            super.c();
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class b extends ActionMenuItemView.b {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public final p237p.d a() {
            C0156a c0156a = a.this.f11476t;
            if (c0156a != null) {
                return c0156a.a();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f11482a;

        public c(e eVar) {
            this.f11482a = eVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            androidx.appcompat.view.menu.f.a aVar;
            a aVar2 = a.this;
            androidx.appcompat.view.menu.f fVar = aVar2.f11050c;
            if (fVar != null && (aVar = fVar.f11113e) != null) {
                aVar.b(fVar);
            }
            View view = (View) aVar2.f11055h;
            if (view != null && view.getWindowToken() != null) {
                e eVar = this.f11482a;
                if (eVar.b()) {
                    aVar2.f11475s = eVar;
                } else if (eVar.f11171f != null) {
                    eVar.d(0, 0, false, false);
                    aVar2.f11475s = eVar;
                }
            }
            aVar2.f11477u = null;
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class d extends C3172q implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ActionMenuPresenter.java */
        public class C0157a extends M {
            public C0157a(View view, a aVar) {
                super(view);
            }

            @Override // p253q.M
            public final p237p.f b() {
                e eVar = a.this.f11475s;
                if (eVar == null) {
                    return null;
                }
                return eVar.a();
            }

            @Override // p253q.M
            public final boolean c() {
                a.this.o();
                return true;
            }

            @Override // p253q.M
            public final boolean d() {
                a aVar = a.this;
                if (aVar.f11477u != null) {
                    return false;
                }
                aVar.m();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, R.attr.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            f0.a(this, getContentDescription());
            setOnTouchListener(new C0157a(this, a.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public final boolean b() {
            return false;
        }

        @Override // android.view.View
        public final boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            a.this.o();
            return true;
        }

        @Override // android.widget.ImageView
        public final boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                p334v0.a.C0478a.f(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class e extends i {
        public e(Context context, androidx.appcompat.view.menu.f fVar, View view, boolean z10) {
            super(context, fVar, view, z10, R.attr.actionOverflowMenuStyle);
            this.f11172g = 8388613;
            f fVar2 = a.this.f11479w;
            this.f11174i = fVar2;
            p237p.d dVar = this.f11175j;
            if (dVar != null) {
                dVar.e(fVar2);
            }
        }

        @Override // androidx.appcompat.view.menu.i
        public final void c() {
            a aVar = a.this;
            androidx.appcompat.view.menu.f fVar = aVar.f11050c;
            if (fVar != null) {
                fVar.c(true);
            }
            aVar.f11475s = null;
            super.c();
        }
    }

    /* JADX INFO: compiled from: ActionMenuPresenter.java */
    public class f implements j.a {
        public f() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            if (fVar instanceof m) {
                ((m) fVar).f11202z.k().c(false);
            }
            j.a aVar = a.this.f11052e;
            if (aVar != null) {
                aVar.b(fVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public final boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            a aVar = a.this;
            if (fVar == aVar.f11050c) {
                return false;
            }
            ((m) fVar).f11201A.getClass();
            aVar.getClass();
            j.a aVar2 = aVar.f11052e;
            if (aVar2 != null) {
                return aVar2.c(fVar);
            }
            return false;
        }
    }

    public a(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
        this.f11474r = new SparseBooleanArray();
        this.f11479w = new f();
    }

    @Override // androidx.appcompat.view.menu.a
    public final void a(h hVar, k.a aVar) {
        aVar.d(hVar);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f11055h);
        if (this.f11478v == null) {
            this.f11478v = new b();
        }
        actionMenuItemView.setPopupCallback(this.f11478v);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public final void b(androidx.appcompat.view.menu.f fVar, boolean z10) {
        m();
        C0156a c0156a = this.f11476t;
        if (c0156a != null && c0156a.b()) {
            c0156a.f11175j.dismiss();
        }
        super.b(fVar, z10);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public final void c(boolean z10) {
        ArrayList<h> arrayList;
        super.c(z10);
        ((View) this.f11055h).requestLayout();
        androidx.appcompat.view.menu.f fVar = this.f11050c;
        boolean z11 = false;
        if (fVar != null) {
            fVar.i();
            ArrayList<h> arrayList2 = fVar.f11117i;
            int size = arrayList2.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC0581b abstractC0581b = arrayList2.get(i10).f11136A;
            }
        }
        androidx.appcompat.view.menu.f fVar2 = this.f11050c;
        if (fVar2 != null) {
            fVar2.i();
            arrayList = fVar2.f11118j;
        } else {
            arrayList = null;
        }
        if (this.f11468l && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z11 = !arrayList.get(0).f11138C;
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f11465i == null) {
                this.f11465i = new d(this.f11048a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f11465i.getParent();
            if (viewGroup != this.f11055h) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f11465i);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f11055h;
                d dVar = this.f11465i;
                actionMenuView.getClass();
                ActionMenuView.c cVar = new ActionMenuView.c(-2, -2);
                ((LinearLayout.LayoutParams) cVar).gravity = 16;
                cVar.f11272a = true;
                actionMenuView.addView(dVar, cVar);
            }
        } else {
            d dVar2 = this.f11465i;
            if (dVar2 != null) {
                Object parent = dVar2.getParent();
                Object obj = this.f11055h;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f11465i);
                }
            }
        }
        ((ActionMenuView) this.f11055h).setOverflowReserved(this.f11468l);
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public final boolean d() {
        int size;
        ArrayList<h> arrayListL;
        int i10;
        boolean z10;
        androidx.appcompat.view.menu.f fVar = this.f11050c;
        if (fVar != null) {
            arrayListL = fVar.l();
            size = arrayListL.size();
        } else {
            size = 0;
            arrayListL = null;
        }
        int i11 = this.f11472p;
        int i12 = this.f11471o;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) this.f11055h;
        int i13 = 0;
        boolean z11 = false;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = 2;
            z10 = true;
            if (i13 >= size) {
                break;
            }
            h hVar = arrayListL.get(i13);
            int i16 = hVar.f11163y;
            if ((i16 & 2) == 2) {
                i14++;
            } else if ((i16 & 1) == 1) {
                i15++;
            } else {
                z11 = true;
            }
            if (this.f11473q && hVar.f11138C) {
                i11 = 0;
            }
            i13++;
        }
        if (this.f11468l && (z11 || i15 + i14 > i11)) {
            i11--;
        }
        int i17 = i11 - i14;
        SparseBooleanArray sparseBooleanArray = this.f11474r;
        sparseBooleanArray.clear();
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            h hVar2 = arrayListL.get(i18);
            int i20 = hVar2.f11163y;
            boolean z12 = (i20 & 2) == i10 ? z10 : false;
            int i21 = hVar2.f11140b;
            if (z12) {
                View viewK = k(hVar2, null, viewGroup);
                viewK.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredWidth = viewK.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                if (i21 != 0) {
                    sparseBooleanArray.put(i21, z10);
                }
                hVar2.g(z10);
            } else {
                if ((i20 & 1) == z10) {
                    boolean z13 = sparseBooleanArray.get(i21);
                    boolean z14 = ((i17 > 0 || z13) && i12 > 0) ? z10 : false;
                    if (z14) {
                        View viewK2 = k(hVar2, null, viewGroup);
                        viewK2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        int measuredWidth2 = viewK2.getMeasuredWidth();
                        i12 -= measuredWidth2;
                        if (i19 == 0) {
                            i19 = measuredWidth2;
                        }
                        z14 &= i12 + i19 > 0;
                    }
                    if (z14 && i21 != 0) {
                        sparseBooleanArray.put(i21, true);
                    } else if (z13) {
                        sparseBooleanArray.put(i21, false);
                        for (int i22 = 0; i22 < i18; i22++) {
                            h hVar3 = arrayListL.get(i22);
                            if (hVar3.f11140b == i21) {
                                if (hVar3.f()) {
                                    i17++;
                                }
                                hVar3.g(false);
                            }
                        }
                    }
                    if (z14) {
                        i17--;
                    }
                    hVar2.g(z14);
                } else {
                    hVar2.g(false);
                }
                i18++;
                i10 = 2;
                z10 = true;
            }
            i18++;
            i10 = 2;
            z10 = true;
        }
        return z10;
    }

    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public final void g(@NonNull Context context, androidx.appcompat.view.menu.f fVar) {
        super.g(context, fVar);
        Resources resources = context.getResources();
        p221o.a aVarA = p221o.a.a(context);
        if (!this.f11469m) {
            this.f11468l = true;
        }
        this.f11470n = aVarA.f33758a.getResources().getDisplayMetrics().widthPixels / 2;
        this.f11472p = aVarA.b();
        int measuredWidth = this.f11470n;
        if (this.f11468l) {
            if (this.f11465i == null) {
                d dVar = new d(this.f11048a);
                this.f11465i = dVar;
                if (this.f11467k) {
                    dVar.setImageDrawable(this.f11466j);
                    this.f11466j = null;
                    this.f11467k = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f11465i.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f11465i.getMeasuredWidth();
        } else {
            this.f11465i = null;
        }
        this.f11471o = measuredWidth;
        float f10 = resources.getDisplayMetrics().density;
    }

    @Override // androidx.appcompat.view.menu.a
    public final boolean h(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f11465i) {
            return false;
        }
        viewGroup.removeViewAt(i10);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.appcompat.view.menu.a, androidx.appcompat.view.menu.j
    public final boolean i(m mVar) {
        boolean z10;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        m mVar2 = mVar;
        while (true) {
            androidx.appcompat.view.menu.f fVar = mVar2.f11202z;
            if (fVar == this.f11050c) {
                break;
            }
            mVar2 = (m) fVar;
        }
        ViewGroup viewGroup = (ViewGroup) this.f11055h;
        View view = null;
        view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if ((childAt instanceof k.a) && ((k.a) childAt).getItemData() == mVar2.f11201A) {
                    view = childAt;
                    break;
                }
            }
        }
        if (view == null) {
            return false;
        }
        mVar.f11201A.getClass();
        int size = mVar.f11114f.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                z10 = false;
                break;
            }
            MenuItem item = mVar.getItem(i11);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i11++;
        }
        C0156a c0156a = new C0156a(this.f11049b, mVar, view);
        this.f11476t = c0156a;
        c0156a.f11173h = z10;
        p237p.d dVar = c0156a.f11175j;
        if (dVar != null) {
            dVar.n(z10);
        }
        C0156a c0156a2 = this.f11476t;
        if (!c0156a2.b()) {
            if (c0156a2.f11171f == null) {
                throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
            }
            c0156a2.d(0, 0, false, false);
        }
        super.i(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.a
    public final View k(h hVar, View view, ViewGroup viewGroup) {
        View actionView = hVar.getActionView();
        if (actionView == null || hVar.e()) {
            actionView = super.k(hVar, view, viewGroup);
        }
        actionView.setVisibility(hVar.f11138C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof ActionMenuView.c)) {
            actionView.setLayoutParams(ActionMenuView.l(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.a
    public final boolean l(h hVar) {
        return hVar.f();
    }

    public final boolean m() {
        Object obj;
        c cVar = this.f11477u;
        if (cVar != null && (obj = this.f11055h) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.f11477u = null;
            return true;
        }
        e eVar = this.f11475s;
        if (eVar == null) {
            return false;
        }
        if (eVar.b()) {
            eVar.f11175j.dismiss();
        }
        return true;
    }

    public final boolean n() {
        e eVar = this.f11475s;
        return eVar != null && eVar.b();
    }

    public final boolean o() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.f11468l || n() || (fVar = this.f11050c) == null || this.f11055h == null || this.f11477u != null) {
            return false;
        }
        fVar.i();
        if (fVar.f11118j.isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f11049b, this.f11050c, this.f11465i, true));
        this.f11477u = cVar;
        ((View) this.f11055h).post(cVar);
        return true;
    }
}
