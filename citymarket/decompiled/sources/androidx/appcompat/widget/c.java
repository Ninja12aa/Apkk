package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import java.util.ArrayList;

/* loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.b implements b.a {
    RunnableC0015c A;
    private b B;
    final f C;
    int D;

    /* renamed from: k, reason: collision with root package name */
    d f1711k;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f1712l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f1713m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f1714n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1715o;

    /* renamed from: p, reason: collision with root package name */
    private int f1716p;

    /* renamed from: q, reason: collision with root package name */
    private int f1717q;

    /* renamed from: r, reason: collision with root package name */
    private int f1718r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f1719s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f1720t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f1721u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1722v;

    /* renamed from: w, reason: collision with root package name */
    private int f1723w;

    /* renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f1724x;

    /* renamed from: y, reason: collision with root package name */
    e f1725y;

    /* renamed from: z, reason: collision with root package name */
    a f1726z;

    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, f.a.f27461j);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = c.this.f1711k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) c.this).f1342i : view2);
            }
            j(c.this.C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            c cVar = c.this;
            cVar.f1726z = null;
            cVar.D = 0;
            super.e();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = c.this.f1726z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0015c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private e f1729a;

        public RunnableC0015c(e eVar) {
            this.f1729a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) c.this).f1336c != null) {
                ((androidx.appcompat.view.menu.b) c.this).f1336c.changeMenuMode();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) c.this).f1342i;
            if (view != null && view.getWindowToken() != null && this.f1729a.m()) {
                c.this.f1725y = this.f1729a;
            }
            c.this.A = null;
        }
    }

    private class d extends s implements ActionMenuView.a {

        class a extends u0 {

            /* renamed from: j, reason: collision with root package name */
            final /* synthetic */ c f1732j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, c cVar) {
                super(view);
                this.f1732j = cVar;
            }

            @Override // androidx.appcompat.widget.u0
            public androidx.appcompat.view.menu.p b() {
                e eVar = c.this.f1725y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.u0
            public boolean c() {
                c.this.D();
                return true;
            }

            @Override // androidx.appcompat.widget.u0
            public boolean d() {
                c cVar = c.this;
                if (cVar.A != null) {
                    return false;
                }
                cVar.u();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, f.a.f27460i);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            o1.a(this, getContentDescription());
            setOnTouchListener(new a(this, c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean k() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean m() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.D();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, f.a.f27461j);
            h(8388613);
            j(c.this.C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) c.this).f1336c != null) {
                ((androidx.appcompat.view.menu.b) c.this).f1336c.close();
            }
            c.this.f1725y = null;
            super.e();
        }
    }

    private class f implements m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) c.this).f1336c) {
                return false;
            }
            c.this.D = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            m.a f10 = c.this.f();
            if (f10 != null) {
                return f10.a(gVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.getRootMenu().close(false);
            }
            m.a f10 = c.this.f();
            if (f10 != null) {
                f10.onCloseMenu(gVar, z10);
            }
        }
    }

    private static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f1736a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i10) {
                return new g[i10];
            }
        }

        g() {
        }

        g(Parcel parcel) {
            this.f1736a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f1736a);
        }
    }

    public c(Context context) {
        super(context, f.g.f27554c, f.g.f27553b);
        this.f1724x = new SparseBooleanArray();
        this.C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View s(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1342i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public void A(ActionMenuView actionMenuView) {
        this.f1342i = actionMenuView;
        actionMenuView.initialize(this.f1336c);
    }

    public void B(Drawable drawable) {
        d dVar = this.f1711k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f1713m = true;
            this.f1712l = drawable;
        }
    }

    public void C(boolean z10) {
        this.f1714n = z10;
        this.f1715o = true;
    }

    public boolean D() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f1714n || x() || (gVar = this.f1336c) == null || this.f1342i == null || this.A != null || gVar.getNonActionItems().isEmpty()) {
            return false;
        }
        RunnableC0015c runnableC0015c = new RunnableC0015c(new e(this.f1335b, this.f1336c, this.f1711k, true));
        this.A = runnableC0015c;
        ((View) this.f1342i).post(runnableC0015c);
        return true;
    }

    @Override // androidx.core.view.b.a
    public void a(boolean z10) {
        if (z10) {
            super.onSubMenuSelected(null);
            return;
        }
        androidx.appcompat.view.menu.g gVar = this.f1336c;
        if (gVar != null) {
            gVar.close(false);
        }
    }

    @Override // androidx.appcompat.view.menu.b
    public void c(androidx.appcompat.view.menu.i iVar, n.a aVar) {
        aVar.initialize(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1342i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean e(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f1711k) {
            return false;
        }
        return super.e(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean flagActionItems() {
        ArrayList<androidx.appcompat.view.menu.i> arrayList;
        int i10;
        int i11;
        int i12;
        int i13;
        c cVar = this;
        androidx.appcompat.view.menu.g gVar = cVar.f1336c;
        View view = null;
        int i14 = 0;
        if (gVar != null) {
            arrayList = gVar.getVisibleItems();
            i10 = arrayList.size();
        } else {
            arrayList = null;
            i10 = 0;
        }
        int i15 = cVar.f1718r;
        int i16 = cVar.f1717q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f1342i;
        boolean z10 = false;
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < i10; i19++) {
            androidx.appcompat.view.menu.i iVar = arrayList.get(i19);
            if (iVar.o()) {
                i17++;
            } else if (iVar.n()) {
                i18++;
            } else {
                z10 = true;
            }
            if (cVar.f1722v && iVar.isActionViewExpanded()) {
                i15 = 0;
            }
        }
        if (cVar.f1714n && (z10 || i18 + i17 > i15)) {
            i15--;
        }
        int i20 = i15 - i17;
        SparseBooleanArray sparseBooleanArray = cVar.f1724x;
        sparseBooleanArray.clear();
        if (cVar.f1720t) {
            int i21 = cVar.f1723w;
            i12 = i16 / i21;
            i11 = i21 + ((i16 % i21) / i12);
        } else {
            i11 = 0;
            i12 = 0;
        }
        int i22 = 0;
        int i23 = 0;
        while (i22 < i10) {
            androidx.appcompat.view.menu.i iVar2 = arrayList.get(i22);
            if (iVar2.o()) {
                View g10 = cVar.g(iVar2, view, viewGroup);
                if (cVar.f1720t) {
                    i12 -= ActionMenuView.L(g10, i11, i12, makeMeasureSpec, i14);
                } else {
                    g10.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = g10.getMeasuredWidth();
                i16 -= measuredWidth;
                if (i23 == 0) {
                    i23 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.u(true);
                i13 = i10;
            } else if (iVar2.n()) {
                int groupId2 = iVar2.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i20 > 0 || z11) && i16 > 0 && (!cVar.f1720t || i12 > 0);
                boolean z13 = z12;
                i13 = i10;
                if (z12) {
                    View g11 = cVar.g(iVar2, null, viewGroup);
                    if (cVar.f1720t) {
                        int L = ActionMenuView.L(g11, i11, i12, makeMeasureSpec, 0);
                        i12 -= L;
                        if (L == 0) {
                            z13 = false;
                        }
                    } else {
                        g11.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = g11.getMeasuredWidth();
                    i16 -= measuredWidth2;
                    if (i23 == 0) {
                        i23 = measuredWidth2;
                    }
                    z12 = z14 & (!cVar.f1720t ? i16 + i23 <= 0 : i16 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i24 = 0; i24 < i22; i24++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayList.get(i24);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.l()) {
                                i20++;
                            }
                            iVar3.u(false);
                        }
                    }
                }
                if (z12) {
                    i20--;
                }
                iVar2.u(z12);
            } else {
                i13 = i10;
                iVar2.u(false);
                i22++;
                view = null;
                cVar = this;
                i10 = i13;
                i14 = 0;
            }
            i22++;
            view = null;
            cVar = this;
            i10 = i13;
            i14 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public View g(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.g(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n h(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f1342i;
        androidx.appcompat.view.menu.n h10 = super.h(viewGroup);
        if (nVar != h10) {
            ((ActionMenuView) h10).setPresenter(this);
        }
        return h10;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void initForMenu(Context context, androidx.appcompat.view.menu.g gVar) {
        super.initForMenu(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        if (!this.f1715o) {
            this.f1714n = b10.f();
        }
        if (!this.f1721u) {
            this.f1716p = b10.c();
        }
        if (!this.f1719s) {
            this.f1718r = b10.d();
        }
        int i10 = this.f1716p;
        if (this.f1714n) {
            if (this.f1711k == null) {
                d dVar = new d(this.f1334a);
                this.f1711k = dVar;
                if (this.f1713m) {
                    dVar.setImageDrawable(this.f1712l);
                    this.f1712l = null;
                    this.f1713m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1711k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i10 -= this.f1711k.getMeasuredWidth();
        } else {
            this.f1711k = null;
        }
        this.f1717q = i10;
        this.f1723w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean j(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void onCloseMenu(androidx.appcompat.view.menu.g gVar, boolean z10) {
        r();
        super.onCloseMenu(gVar, z10);
    }

    @Override // androidx.appcompat.view.menu.m
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        MenuItem findItem;
        if ((parcelable instanceof g) && (i10 = ((g) parcelable).f1736a) > 0 && (findItem = this.f1336c.findItem(i10)) != null) {
            onSubMenuSelected((androidx.appcompat.view.menu.r) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable onSaveInstanceState() {
        g gVar = new g();
        gVar.f1736a = this.D;
        return gVar;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean onSubMenuSelected(androidx.appcompat.view.menu.r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.getParentMenu() != this.f1336c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.getParentMenu();
        }
        View s10 = s(rVar2.getItem());
        if (s10 == null) {
            return false;
        }
        this.D = rVar.getItem().getItemId();
        int size = rVar.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i10++;
        }
        a aVar = new a(this.f1335b, rVar, s10);
        this.f1726z = aVar;
        aVar.g(z10);
        this.f1726z.k();
        super.onSubMenuSelected(rVar);
        return true;
    }

    public boolean r() {
        return u() | v();
    }

    public Drawable t() {
        d dVar = this.f1711k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1713m) {
            return this.f1712l;
        }
        return null;
    }

    public boolean u() {
        Object obj;
        RunnableC0015c runnableC0015c = this.A;
        if (runnableC0015c != null && (obj = this.f1342i) != null) {
            ((View) obj).removeCallbacks(runnableC0015c);
            this.A = null;
            return true;
        }
        e eVar = this.f1725y;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void updateMenuView(boolean z10) {
        int size;
        super.updateMenuView(z10);
        ((View) this.f1342i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f1336c;
        if (gVar != null) {
            ArrayList<androidx.appcompat.view.menu.i> actionItems = gVar.getActionItems();
            int size2 = actionItems.size();
            for (int i10 = 0; i10 < size2; i10++) {
                androidx.core.view.b b10 = actionItems.get(i10).b();
                if (b10 != null) {
                    b10.i(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f1336c;
        ArrayList<androidx.appcompat.view.menu.i> nonActionItems = gVar2 != null ? gVar2.getNonActionItems() : null;
        if (!this.f1714n || nonActionItems == null || ((size = nonActionItems.size()) != 1 ? size <= 0 : !(!nonActionItems.get(0).isActionViewExpanded()))) {
            d dVar = this.f1711k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f1342i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1711k);
                }
            }
        } else {
            if (this.f1711k == null) {
                this.f1711k = new d(this.f1334a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1711k.getParent();
            if (viewGroup != this.f1342i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1711k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1342i;
                actionMenuView.addView(this.f1711k, actionMenuView.w());
            }
        }
        ((ActionMenuView) this.f1342i).setOverflowReserved(this.f1714n);
    }

    public boolean v() {
        a aVar = this.f1726z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean w() {
        return this.A != null || x();
    }

    public boolean x() {
        e eVar = this.f1725y;
        return eVar != null && eVar.d();
    }

    public void y(Configuration configuration) {
        if (!this.f1719s) {
            this.f1718r = androidx.appcompat.view.a.b(this.f1335b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f1336c;
        if (gVar != null) {
            gVar.onItemsChanged(true);
        }
    }

    public void z(boolean z10) {
        this.f1722v = z10;
    }
}
