package n;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.github.dart_lang.jni.R;
import io.sentry.C1174q;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1427j implements m.n {

    /* renamed from: H, reason: collision with root package name */
    public final Context f11942H;

    /* renamed from: L, reason: collision with root package name */
    public Context f11943L;

    /* renamed from: M, reason: collision with root package name */
    public m.h f11944M;

    /* renamed from: Q, reason: collision with root package name */
    public final LayoutInflater f11945Q;

    /* renamed from: X, reason: collision with root package name */
    public m.m f11946X;

    /* renamed from: Z, reason: collision with root package name */
    public ActionMenuView f11948Z;

    /* renamed from: a0, reason: collision with root package name */
    public C1425i f11949a0;

    /* renamed from: b0, reason: collision with root package name */
    public Drawable f11950b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f11951c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f11952d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f11953e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f11954f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f11955g0;
    public int h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f11956i0;

    /* renamed from: k0, reason: collision with root package name */
    public C1421g f11958k0;

    /* renamed from: l0, reason: collision with root package name */
    public C1421g f11959l0;

    /* renamed from: m0, reason: collision with root package name */
    public K.h f11960m0;

    /* renamed from: n0, reason: collision with root package name */
    public C1423h f11961n0;

    /* renamed from: Y, reason: collision with root package name */
    public final int f11947Y = R.layout.abc_action_menu_item_layout;

    /* renamed from: j0, reason: collision with root package name */
    public final SparseBooleanArray f11957j0 = new SparseBooleanArray();

    /* renamed from: o0, reason: collision with root package name */
    public final C1174q f11962o0 = new C1174q(this);

    public C1427j(Context context) {
        this.f11942H = context;
        this.f11945Q = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [m.o] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final View a(m.i iVar, View view, ActionMenuView actionMenuView) {
        View view2;
        ActionMenuItemView actionMenuItemView;
        View view3 = iVar.f11669z;
        if (view3 != null) {
            view2 = view3;
        } else {
            view2 = null;
        }
        int i6 = 8;
        if (view2 == null || ((iVar.f11668y & 8) != 0 && view3 != null)) {
            if (view instanceof m.o) {
                actionMenuItemView = (m.o) view;
            } else {
                actionMenuItemView = (m.o) this.f11945Q.inflate(this.f11947Y, (ViewGroup) actionMenuView, false);
            }
            actionMenuItemView.a(iVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker(this.f11948Z);
            if (this.f11961n0 == null) {
                this.f11961n0 = new C1423h(this);
            }
            actionMenuItemView2.setPopupCallback(this.f11961n0);
            view2 = actionMenuItemView;
        }
        if (!iVar.f11644B) {
            i6 = 0;
        }
        view2.setVisibility(i6);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof C1431l)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    @Override // m.n
    public final void b(m.h hVar, boolean z3) {
        d();
        C1421g c1421g = this.f11959l0;
        if (c1421g != null && c1421g.b()) {
            c1421g.f11680i.dismiss();
        }
        m.m mVar = this.f11946X;
        if (mVar != null) {
            mVar.b(hVar, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.n
    public final void c() {
        int i6;
        m.i iVar;
        ActionMenuView actionMenuView = this.f11948Z;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (actionMenuView != null) {
            m.h hVar = this.f11944M;
            if (hVar != null) {
                hVar.i();
                ArrayList k6 = this.f11944M.k();
                int size = k6.size();
                i6 = 0;
                for (int i7 = 0; i7 < size; i7++) {
                    m.i iVar2 = (m.i) k6.get(i7);
                    if ((iVar2.f11667x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i6);
                        if (childAt instanceof m.o) {
                            iVar = ((m.o) childAt).getItemData();
                        } else {
                            iVar = null;
                        }
                        View a6 = a(iVar2, childAt, actionMenuView);
                        if (iVar2 != iVar) {
                            a6.setPressed(false);
                            a6.jumpDrawablesToCurrentState();
                        }
                        if (a6 != childAt) {
                            ViewGroup viewGroup = (ViewGroup) a6.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(a6);
                            }
                            this.f11948Z.addView(a6, i6);
                        }
                        i6++;
                    }
                }
            } else {
                i6 = 0;
            }
            while (i6 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i6) == this.f11949a0) {
                    i6++;
                } else {
                    actionMenuView.removeViewAt(i6);
                }
            }
        }
        this.f11948Z.requestLayout();
        m.h hVar2 = this.f11944M;
        if (hVar2 != null) {
            hVar2.i();
            ArrayList arrayList2 = hVar2.f11632i;
            int size2 = arrayList2.size();
            for (int i8 = 0; i8 < size2; i8++) {
                ((m.i) arrayList2.get(i8)).getClass();
            }
        }
        m.h hVar3 = this.f11944M;
        if (hVar3 != null) {
            hVar3.i();
            arrayList = hVar3.j;
        }
        if (this.f11952d0 && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((m.i) arrayList.get(0)).f11644B;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.f11949a0 == null) {
                this.f11949a0 = new C1425i(this, this.f11942H);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.f11949a0.getParent();
            if (viewGroup2 != this.f11948Z) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.f11949a0);
                }
                ActionMenuView actionMenuView2 = this.f11948Z;
                C1425i c1425i = this.f11949a0;
                actionMenuView2.getClass();
                C1431l h6 = ActionMenuView.h();
                h6.f11971a = true;
                actionMenuView2.addView(c1425i, h6);
            }
        } else {
            C1425i c1425i2 = this.f11949a0;
            if (c1425i2 != null) {
                ViewParent parent = c1425i2.getParent();
                ActionMenuView actionMenuView3 = this.f11948Z;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.f11949a0);
                }
            }
        }
        this.f11948Z.setOverflowReserved(this.f11952d0);
    }

    public final boolean d() {
        ActionMenuView actionMenuView;
        K.h hVar = this.f11960m0;
        if (hVar != null && (actionMenuView = this.f11948Z) != null) {
            actionMenuView.removeCallbacks(hVar);
            this.f11960m0 = null;
            return true;
        }
        C1421g c1421g = this.f11958k0;
        if (c1421g != null) {
            if (c1421g.b()) {
                c1421g.f11680i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override // m.n
    public final boolean e(m.i iVar) {
        return false;
    }

    @Override // m.n
    public final void f(Context context, m.h hVar) {
        this.f11943L = context;
        LayoutInflater.from(context);
        this.f11944M = hVar;
        Resources resources = context.getResources();
        if (!this.f11953e0) {
            this.f11952d0 = true;
        }
        int i6 = 2;
        this.f11954f0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i7 = configuration.screenWidthDp;
        int i8 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i7 <= 600 && ((i7 <= 960 || i8 <= 720) && (i7 <= 720 || i8 <= 960))) {
            if (i7 < 500 && ((i7 <= 640 || i8 <= 480) && (i7 <= 480 || i8 <= 640))) {
                if (i7 >= 360) {
                    i6 = 3;
                }
            } else {
                i6 = 4;
            }
        } else {
            i6 = 5;
        }
        this.h0 = i6;
        int i9 = this.f11954f0;
        if (this.f11952d0) {
            if (this.f11949a0 == null) {
                C1425i c1425i = new C1425i(this, this.f11942H);
                this.f11949a0 = c1425i;
                if (this.f11951c0) {
                    c1425i.setImageDrawable(this.f11950b0);
                    this.f11950b0 = null;
                    this.f11951c0 = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f11949a0.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i9 -= this.f11949a0.getMeasuredWidth();
        } else {
            this.f11949a0 = null;
        }
        this.f11955g0 = i9;
        float f2 = resources.getDisplayMetrics().density;
    }

    @Override // m.n
    public final boolean g() {
        int i6;
        ArrayList arrayList;
        int i7;
        boolean z3;
        boolean z4;
        boolean z6;
        boolean z7;
        C1427j c1427j = this;
        m.h hVar = c1427j.f11944M;
        if (hVar != null) {
            arrayList = hVar.k();
            i6 = arrayList.size();
        } else {
            i6 = 0;
            arrayList = null;
        }
        int i8 = c1427j.h0;
        int i9 = c1427j.f11955g0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = c1427j.f11948Z;
        int i10 = 0;
        boolean z8 = false;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i7 = 2;
            z3 = true;
            if (i10 >= i6) {
                break;
            }
            m.i iVar = (m.i) arrayList.get(i10);
            int i13 = iVar.f11668y;
            if ((i13 & 2) == 2) {
                i11++;
            } else if ((i13 & 1) == 1) {
                i12++;
            } else {
                z8 = true;
            }
            if (c1427j.f11956i0 && iVar.f11644B) {
                i8 = 0;
            }
            i10++;
        }
        if (c1427j.f11952d0 && (z8 || i12 + i11 > i8)) {
            i8--;
        }
        int i14 = i8 - i11;
        SparseBooleanArray sparseBooleanArray = c1427j.f11957j0;
        sparseBooleanArray.clear();
        int i15 = 0;
        int i16 = 0;
        while (i15 < i6) {
            m.i iVar2 = (m.i) arrayList.get(i15);
            int i17 = iVar2.f11668y;
            if ((i17 & 2) == i7) {
                z4 = z3;
            } else {
                z4 = false;
            }
            int i18 = iVar2.f11646b;
            if (z4) {
                View a6 = c1427j.a(iVar2, null, actionMenuView);
                a6.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a6.getMeasuredWidth();
                i9 -= measuredWidth;
                if (i16 == 0) {
                    i16 = measuredWidth;
                }
                if (i18 != 0) {
                    sparseBooleanArray.put(i18, z3);
                }
                iVar2.d(z3);
            } else if ((i17 & 1) == z3) {
                boolean z9 = sparseBooleanArray.get(i18);
                if ((i14 > 0 || z9) && i9 > 0) {
                    z6 = z3;
                } else {
                    z6 = false;
                }
                if (z6) {
                    View a7 = c1427j.a(iVar2, null, actionMenuView);
                    a7.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a7.getMeasuredWidth();
                    i9 -= measuredWidth2;
                    if (i16 == 0) {
                        i16 = measuredWidth2;
                    }
                    if (i9 + i16 > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z6 &= z7;
                }
                if (z6 && i18 != 0) {
                    sparseBooleanArray.put(i18, true);
                } else if (z9) {
                    sparseBooleanArray.put(i18, false);
                    for (int i19 = 0; i19 < i15; i19++) {
                        m.i iVar3 = (m.i) arrayList.get(i19);
                        if (iVar3.f11646b == i18) {
                            if ((iVar3.f11667x & 32) == 32) {
                                i14++;
                            }
                            iVar3.d(false);
                        }
                    }
                }
                if (z6) {
                    i14--;
                }
                iVar2.d(z6);
            } else {
                iVar2.d(false);
                i15++;
                i7 = 2;
                c1427j = this;
                z3 = true;
            }
            i15++;
            i7 = 2;
            c1427j = this;
            z3 = true;
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // m.n
    public final boolean h(m.r rVar) {
        boolean z3;
        if (rVar.hasVisibleItems()) {
            m.r rVar2 = rVar;
            while (true) {
                m.h hVar = rVar2.f11700v;
                if (hVar == this.f11944M) {
                    break;
                }
                rVar2 = (m.r) hVar;
            }
            m.i iVar = rVar2.f11701w;
            ActionMenuView actionMenuView = this.f11948Z;
            View view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= childCount) {
                        break;
                    }
                    View childAt = actionMenuView.getChildAt(i6);
                    if ((childAt instanceof m.o) && ((m.o) childAt).getItemData() == iVar) {
                        view = childAt;
                        break;
                    }
                    i6++;
                }
            }
            if (view != null) {
                rVar.f11701w.getClass();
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
                C1421g c1421g = new C1421g(this, this.f11943L, rVar, view);
                this.f11959l0 = c1421g;
                c1421g.f11678g = z3;
                m.j jVar = c1421g.f11680i;
                if (jVar != null) {
                    jVar.o(z3);
                }
                C1421g c1421g2 = this.f11959l0;
                if (!c1421g2.b()) {
                    if (c1421g2.f11676e != null) {
                        c1421g2.d(0, 0, false, false);
                    } else {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                }
                m.m mVar = this.f11946X;
                if (mVar != null) {
                    mVar.y(rVar);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean i() {
        m.h hVar;
        if (this.f11952d0) {
            C1421g c1421g = this.f11958k0;
            if ((c1421g == null || !c1421g.b()) && (hVar = this.f11944M) != null && this.f11948Z != null && this.f11960m0 == null) {
                hVar.i();
                if (!hVar.j.isEmpty()) {
                    K.h hVar2 = new K.h(this, new C1421g(this, this.f11943L, this.f11944M, this.f11949a0), 7, false);
                    this.f11960m0 = hVar2;
                    this.f11948Z.post(hVar2);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // m.n
    public final void j(m.m mVar) {
        throw null;
    }

    @Override // m.n
    public final boolean k(m.i iVar) {
        return false;
    }
}
