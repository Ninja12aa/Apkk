package q;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.linn.datcel.R;
import java.util.ArrayList;

/* renamed from: q.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1120k implements p.x {

    /* renamed from: A, reason: collision with root package name */
    public int f15303A;

    /* renamed from: B, reason: collision with root package name */
    public int f15304B;

    /* renamed from: C, reason: collision with root package name */
    public int f15305C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f15306D;

    /* renamed from: F, reason: collision with root package name */
    public C1112g f15308F;

    /* renamed from: G, reason: collision with root package name */
    public C1112g f15309G;

    /* renamed from: H, reason: collision with root package name */
    public RunnableC1116i f15310H;

    /* renamed from: I, reason: collision with root package name */
    public C1114h f15311I;

    /* renamed from: a, reason: collision with root package name */
    public final Context f15313a;

    /* renamed from: b, reason: collision with root package name */
    public Context f15314b;

    /* renamed from: c, reason: collision with root package name */
    public p.l f15315c;

    /* renamed from: d, reason: collision with root package name */
    public final LayoutInflater f15316d;

    /* renamed from: e, reason: collision with root package name */
    public p.w f15317e;

    /* renamed from: u, reason: collision with root package name */
    public p.z f15320u;

    /* renamed from: v, reason: collision with root package name */
    public C1118j f15321v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f15322w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f15323x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f15324y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f15325z;

    /* renamed from: f, reason: collision with root package name */
    public final int f15318f = R.layout.abc_action_menu_layout;

    /* renamed from: t, reason: collision with root package name */
    public final int f15319t = R.layout.abc_action_menu_item_layout;

    /* renamed from: E, reason: collision with root package name */
    public final SparseBooleanArray f15307E = new SparseBooleanArray();

    /* renamed from: J, reason: collision with root package name */
    public final Y6.f f15312J = new Y6.f(this, 22);

    public C1120k(Context context) {
        this.f15313a = context;
        this.f15316d = LayoutInflater.from(context);
    }

    @Override // p.x
    public final void a(p.l lVar, boolean z8) {
        c();
        C1112g c1112g = this.f15309G;
        if (c1112g != null && c1112g.b()) {
            c1112g.f14889i.dismiss();
        }
        p.w wVar = this.f15317e;
        if (wVar != null) {
            wVar.a(lVar, z8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [p.y] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    public final View b(p.n nVar, View view, ViewGroup viewGroup) {
        View actionView = nVar.getActionView();
        if (actionView == null || nVar.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof p.y ? (p.y) view : (p.y) this.f15316d.inflate(this.f15319t, viewGroup, false);
            actionMenuItemView.b(nVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.f15320u);
            if (this.f15311I == null) {
                this.f15311I = new C1114h(this);
            }
            actionMenuItemView2.setPopupCallback(this.f15311I);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(nVar.P ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C1126n)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    public final boolean c() {
        Object obj;
        RunnableC1116i runnableC1116i = this.f15310H;
        if (runnableC1116i != null && (obj = this.f15320u) != null) {
            ((View) obj).removeCallbacks(runnableC1116i);
            this.f15310H = null;
            return true;
        }
        C1112g c1112g = this.f15308F;
        if (c1112g == null) {
            return false;
        }
        if (c1112g.b()) {
            c1112g.f14889i.dismiss();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.x
    public final void d() {
        int i9;
        ViewGroup viewGroup = (ViewGroup) this.f15320u;
        ArrayList arrayList = null;
        boolean z8 = false;
        if (viewGroup != null) {
            p.l lVar = this.f15315c;
            if (lVar != null) {
                lVar.i();
                ArrayList l = this.f15315c.l();
                int size = l.size();
                i9 = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    p.n nVar = (p.n) l.get(i10);
                    if ((nVar.f14851K & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i9);
                        p.n itemData = childAt instanceof p.y ? ((p.y) childAt).getItemData() : null;
                        View b9 = b(nVar, childAt, viewGroup);
                        if (nVar != itemData) {
                            b9.setPressed(false);
                            b9.jumpDrawablesToCurrentState();
                        }
                        if (b9 != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) b9.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(b9);
                            }
                            ((ViewGroup) this.f15320u).addView(b9, i9);
                        }
                        i9++;
                    }
                }
            } else {
                i9 = 0;
            }
            while (i9 < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i9) == this.f15321v) {
                    i9++;
                } else {
                    viewGroup.removeViewAt(i9);
                }
            }
        }
        ((View) this.f15320u).requestLayout();
        p.l lVar2 = this.f15315c;
        if (lVar2 != null) {
            lVar2.i();
            ArrayList arrayList2 = lVar2.f14833v;
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                p.o oVar = ((p.n) arrayList2.get(i11)).f14854N;
            }
        }
        p.l lVar3 = this.f15315c;
        if (lVar3 != null) {
            lVar3.i();
            arrayList = lVar3.f14834w;
        }
        if (this.f15324y && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z8 = !((p.n) arrayList.get(0)).P;
            } else if (size3 > 0) {
                z8 = true;
            }
        }
        if (z8) {
            if (this.f15321v == null) {
                this.f15321v = new C1118j(this, this.f15313a);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.f15321v.getParent();
            if (viewGroup3 != this.f15320u) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.f15321v);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f15320u;
                C1118j c1118j = this.f15321v;
                actionMenuView.getClass();
                C1126n j9 = ActionMenuView.j();
                j9.f15335a = true;
                actionMenuView.addView(c1118j, j9);
            }
        } else {
            C1118j c1118j2 = this.f15321v;
            if (c1118j2 != null) {
                Object parent = c1118j2.getParent();
                Object obj = this.f15320u;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f15321v);
                }
            }
        }
        ((ActionMenuView) this.f15320u).setOverflowReserved(this.f15324y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.x
    public final boolean e(p.D d4) {
        boolean z8;
        if (d4.hasVisibleItems()) {
            p.D d7 = d4;
            while (true) {
                p.l lVar = d7.f14749M;
                if (lVar == this.f15315c) {
                    break;
                }
                d7 = (p.D) lVar;
            }
            ViewGroup viewGroup = (ViewGroup) this.f15320u;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i9 = 0;
                while (true) {
                    if (i9 >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i9);
                    if ((childAt instanceof p.y) && ((p.y) childAt).getItemData() == d7.f14750N) {
                        view = childAt;
                        break;
                    }
                    i9++;
                }
            }
            if (view != null) {
                d4.f14750N.getClass();
                int size = d4.f14830f.size();
                int i10 = 0;
                while (true) {
                    if (i10 >= size) {
                        z8 = false;
                        break;
                    }
                    MenuItem item = d4.getItem(i10);
                    if (item.isVisible() && item.getIcon() != null) {
                        z8 = true;
                        break;
                    }
                    i10++;
                }
                C1112g c1112g = new C1112g(this, this.f15314b, d4, view);
                this.f15309G = c1112g;
                c1112g.f14887g = z8;
                p.t tVar = c1112g.f14889i;
                if (tVar != null) {
                    tVar.o(z8);
                }
                C1112g c1112g2 = this.f15309G;
                if (!c1112g2.b()) {
                    if (c1112g2.f14885e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    c1112g2.d(0, 0, false, false);
                }
                p.w wVar = this.f15317e;
                if (wVar != null) {
                    wVar.j(d4);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean f() {
        C1112g c1112g = this.f15308F;
        return c1112g != null && c1112g.b();
    }

    @Override // p.x
    public final void g(Context context, p.l lVar) {
        this.f15314b = context;
        LayoutInflater.from(context);
        this.f15315c = lVar;
        Resources resources = context.getResources();
        if (!this.f15325z) {
            this.f15324y = true;
        }
        int i9 = 2;
        this.f15303A = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i10 > 600 || ((i10 > 960 && i11 > 720) || (i10 > 720 && i11 > 960))) {
            i9 = 5;
        } else if (i10 >= 500 || ((i10 > 640 && i11 > 480) || (i10 > 480 && i11 > 640))) {
            i9 = 4;
        } else if (i10 >= 360) {
            i9 = 3;
        }
        this.f15305C = i9;
        int i12 = this.f15303A;
        if (this.f15324y) {
            if (this.f15321v == null) {
                C1118j c1118j = new C1118j(this, this.f15313a);
                this.f15321v = c1118j;
                if (this.f15323x) {
                    c1118j.setImageDrawable(this.f15322w);
                    this.f15322w = null;
                    this.f15323x = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f15321v.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i12 -= this.f15321v.getMeasuredWidth();
        } else {
            this.f15321v = null;
        }
        this.f15304B = i12;
        float f9 = resources.getDisplayMetrics().density;
    }

    @Override // p.x
    public final boolean h(p.n nVar) {
        return false;
    }

    @Override // p.x
    public final boolean i() {
        int i9;
        ArrayList arrayList;
        int i10;
        boolean z8;
        C1120k c1120k = this;
        p.l lVar = c1120k.f15315c;
        if (lVar != null) {
            arrayList = lVar.l();
            i9 = arrayList.size();
        } else {
            i9 = 0;
            arrayList = null;
        }
        int i11 = c1120k.f15305C;
        int i12 = c1120k.f15304B;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1120k.f15320u;
        int i13 = 0;
        boolean z9 = false;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            i10 = 2;
            z8 = true;
            if (i13 >= i9) {
                break;
            }
            p.n nVar = (p.n) arrayList.get(i13);
            int i16 = nVar.f14852L;
            if ((i16 & 2) == 2) {
                i14++;
            } else if ((i16 & 1) == 1) {
                i15++;
            } else {
                z9 = true;
            }
            if (c1120k.f15306D && nVar.P) {
                i11 = 0;
            }
            i13++;
        }
        if (c1120k.f15324y && (z9 || i15 + i14 > i11)) {
            i11--;
        }
        int i17 = i11 - i14;
        SparseBooleanArray sparseBooleanArray = c1120k.f15307E;
        sparseBooleanArray.clear();
        int i18 = 0;
        int i19 = 0;
        while (i18 < i9) {
            p.n nVar2 = (p.n) arrayList.get(i18);
            int i20 = nVar2.f14852L;
            boolean z10 = (i20 & 2) == i10 ? z8 : false;
            int i21 = nVar2.f14857b;
            if (z10) {
                View b9 = c1120k.b(nVar2, null, viewGroup);
                b9.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = b9.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                if (i21 != 0) {
                    sparseBooleanArray.put(i21, z8);
                }
                nVar2.f(z8);
            } else if ((i20 & 1) == z8) {
                boolean z11 = sparseBooleanArray.get(i21);
                boolean z12 = ((i17 > 0 || z11) && i12 > 0) ? z8 : false;
                if (z12) {
                    View b10 = c1120k.b(nVar2, null, viewGroup);
                    b10.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = b10.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 &= i12 + i19 > 0;
                }
                if (z12 && i21 != 0) {
                    sparseBooleanArray.put(i21, true);
                } else if (z11) {
                    sparseBooleanArray.put(i21, false);
                    for (int i22 = 0; i22 < i18; i22++) {
                        p.n nVar3 = (p.n) arrayList.get(i22);
                        if (nVar3.f14857b == i21) {
                            if ((nVar3.f14851K & 32) == 32) {
                                i17++;
                            }
                            nVar3.f(false);
                        }
                    }
                }
                if (z12) {
                    i17--;
                }
                nVar2.f(z12);
            } else {
                nVar2.f(false);
                i18++;
                i10 = 2;
                c1120k = this;
                z8 = true;
            }
            i18++;
            i10 = 2;
            c1120k = this;
            z8 = true;
        }
        return z8;
    }

    @Override // p.x
    public final void j(p.w wVar) {
        throw null;
    }

    @Override // p.x
    public final boolean k(p.n nVar) {
        return false;
    }

    public final boolean l() {
        p.l lVar;
        if (!this.f15324y || f() || (lVar = this.f15315c) == null || this.f15320u == null || this.f15310H != null) {
            return false;
        }
        lVar.i();
        if (lVar.f14834w.isEmpty()) {
            return false;
        }
        RunnableC1116i runnableC1116i = new RunnableC1116i(this, new C1112g(this, this.f15314b, this.f15315c, this.f15321v));
        this.f15310H = runnableC1116i;
        ((View) this.f15320u).post(runnableC1116i);
        return true;
    }
}
