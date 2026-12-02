package androidx.appcompat.widget;

import android.annotation.SuppressLint;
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
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.ActionProvider;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements ActionProvider.SubUiVisibilityListener {
    private final SparseBooleanArray A;
    e B;
    a C;
    c D;
    private b E;
    final f F;
    int G;

    /* renamed from: n, reason: collision with root package name */
    d f1184n;

    /* renamed from: o, reason: collision with root package name */
    private Drawable f1185o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1186p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1187q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f1188r;

    /* renamed from: s, reason: collision with root package name */
    private int f1189s;

    /* renamed from: t, reason: collision with root package name */
    private int f1190t;

    /* renamed from: u, reason: collision with root package name */
    private int f1191u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f1192v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f1193w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f1194x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f1195y;

    /* renamed from: z, reason: collision with root package name */
    private int f1196z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @SuppressLint({"BanParcelableUsage"})
    /* loaded from: classes.dex */
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: b, reason: collision with root package name */
        public int f1197b;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i6) {
                return new SavedState[i6];
            }
        }

        SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeInt(this.f1197b);
        }

        SavedState(Parcel parcel) {
            this.f1197b = parcel.readInt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a extends androidx.appcompat.view.menu.j {
        public a(Context context, androidx.appcompat.view.menu.m mVar, View view) {
            super(context, mVar, view, false, c.a.f5432i);
            if (!((androidx.appcompat.view.menu.g) mVar.getItem()).l()) {
                View view2 = ActionMenuPresenter.this.f1184n;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1030l : view2);
            }
            j(ActionMenuPresenter.this.F);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.C = null;
            actionMenuPresenter.G = 0;
            super.e();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public ShowableListMenu a() {
            a aVar = ActionMenuPresenter.this.C;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private e f1200b;

        public c(e eVar) {
            this.f1200b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1024f != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1024f.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1030l;
            if (view != null && view.getWindowToken() != null && this.f1200b.m()) {
                ActionMenuPresenter.this.B = this.f1200b;
            }
            ActionMenuPresenter.this.D = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends AppCompatImageView implements ActionMenuView.ActionMenuChildView {

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a extends e0 {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f1203m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f1203m = actionMenuPresenter;
            }

            @Override // androidx.appcompat.widget.e0
            public ShowableListMenu b() {
                e eVar = ActionMenuPresenter.this.B;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.e0
            public boolean c() {
                ActionMenuPresenter.this.M();
                return true;
            }

            @Override // androidx.appcompat.widget.e0
            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.D != null) {
                    return false;
                }
                actionMenuPresenter.D();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, c.a.f5431h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            u0.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.M();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i6, int i7, int i8, int i9) {
            boolean frame = super.setFrame(i6, i7, i8, i9);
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

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e extends androidx.appcompat.view.menu.j {
        public e(Context context, MenuBuilder menuBuilder, View view, boolean z6) {
            super(context, menuBuilder, view, z6, c.a.f5432i);
            h(8388613);
            j(ActionMenuPresenter.this.F);
        }

        @Override // androidx.appcompat.view.menu.j
        protected void e() {
            if (((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1024f != null) {
                ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1024f.close();
            }
            ActionMenuPresenter.this.B = null;
            super.e();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class f implements MenuPresenter.Callback {
        f() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public void b(MenuBuilder menuBuilder, boolean z6) {
            if (menuBuilder instanceof androidx.appcompat.view.menu.m) {
                menuBuilder.F().e(false);
            }
            MenuPresenter.Callback o6 = ActionMenuPresenter.this.o();
            if (o6 != null) {
                o6.b(menuBuilder, z6);
            }
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        public boolean c(MenuBuilder menuBuilder) {
            if (menuBuilder == ((androidx.appcompat.view.menu.b) ActionMenuPresenter.this).f1024f) {
                return false;
            }
            ActionMenuPresenter.this.G = ((androidx.appcompat.view.menu.m) menuBuilder).getItem().getItemId();
            MenuPresenter.Callback o6 = ActionMenuPresenter.this.o();
            if (o6 == null) {
                return false;
            }
            return o6.c(menuBuilder);
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, c.g.f5526c, c.g.f5525b);
        this.A = new SparseBooleanArray();
        this.F = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View B(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f1030l;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof MenuView.ItemView) && ((MenuView.ItemView) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean A() {
        return D() | E();
    }

    public Drawable C() {
        d dVar = this.f1184n;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f1186p) {
            return this.f1185o;
        }
        return null;
    }

    public boolean D() {
        Object obj;
        c cVar = this.D;
        if (cVar != null && (obj = this.f1030l) != null) {
            ((View) obj).removeCallbacks(cVar);
            this.D = null;
            return true;
        }
        e eVar = this.B;
        if (eVar != null) {
            eVar.b();
            return true;
        }
        return false;
    }

    public boolean E() {
        a aVar = this.C;
        if (aVar != null) {
            aVar.b();
            return true;
        }
        return false;
    }

    public boolean F() {
        if (this.D == null && !G()) {
            return false;
        }
        return true;
    }

    public boolean G() {
        e eVar = this.B;
        if (eVar != null && eVar.d()) {
            return true;
        }
        return false;
    }

    public void H(Configuration configuration) {
        if (!this.f1192v) {
            this.f1191u = androidx.appcompat.view.a.b(this.f1023e).d();
        }
        MenuBuilder menuBuilder = this.f1024f;
        if (menuBuilder != null) {
            menuBuilder.M(true);
        }
    }

    public void I(boolean z6) {
        this.f1195y = z6;
    }

    public void J(ActionMenuView actionMenuView) {
        this.f1030l = actionMenuView;
        actionMenuView.b(this.f1024f);
    }

    public void K(Drawable drawable) {
        d dVar = this.f1184n;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f1186p = true;
            this.f1185o = drawable;
        }
    }

    public void L(boolean z6) {
        this.f1187q = z6;
        this.f1188r = true;
    }

    public boolean M() {
        MenuBuilder menuBuilder;
        if (this.f1187q && !G() && (menuBuilder = this.f1024f) != null && this.f1030l != null && this.D == null && !menuBuilder.B().isEmpty()) {
            c cVar = new c(new e(this.f1023e, this.f1024f, this.f1184n, true));
            this.D = cVar;
            ((View) this.f1030l).post(cVar);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.MenuPresenter
    public void b(MenuBuilder menuBuilder, boolean z6) {
        A();
        super.b(menuBuilder, z6);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.MenuPresenter
    public void c(boolean z6) {
        ArrayList arrayList;
        super.c(z6);
        ((View) this.f1030l).requestLayout();
        MenuBuilder menuBuilder = this.f1024f;
        boolean z7 = false;
        if (menuBuilder != null) {
            ArrayList u6 = menuBuilder.u();
            int size = u6.size();
            for (int i6 = 0; i6 < size; i6++) {
                ActionProvider b7 = ((androidx.appcompat.view.menu.g) u6.get(i6)).b();
                if (b7 != null) {
                    b7.h(this);
                }
            }
        }
        MenuBuilder menuBuilder2 = this.f1024f;
        if (menuBuilder2 != null) {
            arrayList = menuBuilder2.B();
        } else {
            arrayList = null;
        }
        if (this.f1187q && arrayList != null) {
            int size2 = arrayList.size();
            if (size2 == 1) {
                z7 = !((androidx.appcompat.view.menu.g) arrayList.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z7 = true;
            }
        }
        if (z7) {
            if (this.f1184n == null) {
                this.f1184n = new d(this.f1022b);
            }
            ViewGroup viewGroup = (ViewGroup) this.f1184n.getParent();
            if (viewGroup != this.f1030l) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f1184n);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f1030l;
                actionMenuView.addView(this.f1184n, actionMenuView.D());
            }
        } else {
            d dVar = this.f1184n;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f1030l;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f1184n);
                }
            }
        }
        ((ActionMenuView) this.f1030l).setOverflowReserved(this.f1187q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.MenuPresenter
    public boolean d() {
        ArrayList arrayList;
        int i6;
        int i7;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        boolean z8;
        ActionMenuPresenter actionMenuPresenter = this;
        MenuBuilder menuBuilder = actionMenuPresenter.f1024f;
        View view = null;
        ?? r32 = 0;
        if (menuBuilder != null) {
            arrayList = menuBuilder.G();
            i6 = arrayList.size();
        } else {
            arrayList = null;
            i6 = 0;
        }
        int i10 = actionMenuPresenter.f1191u;
        int i11 = actionMenuPresenter.f1190t;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f1030l;
        boolean z9 = false;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i6; i14++) {
            androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) arrayList.get(i14);
            if (gVar.o()) {
                i12++;
            } else if (gVar.n()) {
                i13++;
            } else {
                z9 = true;
            }
            if (actionMenuPresenter.f1195y && gVar.isActionViewExpanded()) {
                i10 = 0;
            }
        }
        if (actionMenuPresenter.f1187q && (z9 || i13 + i12 > i10)) {
            i10--;
        }
        int i15 = i10 - i12;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.A;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f1193w) {
            int i16 = actionMenuPresenter.f1196z;
            i8 = i11 / i16;
            i7 = i16 + ((i11 % i16) / i8);
        } else {
            i7 = 0;
            i8 = 0;
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < i6) {
            androidx.appcompat.view.menu.g gVar2 = (androidx.appcompat.view.menu.g) arrayList.get(i17);
            if (gVar2.o()) {
                View p6 = actionMenuPresenter.p(gVar2, view, viewGroup);
                if (actionMenuPresenter.f1193w) {
                    i8 -= ActionMenuView.J(p6, i7, i8, makeMeasureSpec, r32);
                } else {
                    p6.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = p6.getMeasuredWidth();
                i11 -= measuredWidth;
                if (i18 == 0) {
                    i18 = measuredWidth;
                }
                int groupId = gVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                gVar2.u(true);
                z6 = r32;
                i9 = i6;
            } else if (gVar2.n()) {
                int groupId2 = gVar2.getGroupId();
                boolean z10 = sparseBooleanArray.get(groupId2);
                if ((i15 > 0 || z10) && i11 > 0 && (!actionMenuPresenter.f1193w || i8 > 0)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z11 = z7;
                i9 = i6;
                if (z7) {
                    View p7 = actionMenuPresenter.p(gVar2, null, viewGroup);
                    if (actionMenuPresenter.f1193w) {
                        int J = ActionMenuView.J(p7, i7, i8, makeMeasureSpec, 0);
                        i8 -= J;
                        if (J == 0) {
                            z11 = false;
                        }
                    } else {
                        p7.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z12 = z11;
                    int measuredWidth2 = p7.getMeasuredWidth();
                    i11 -= measuredWidth2;
                    if (i18 == 0) {
                        i18 = measuredWidth2;
                    }
                    if (!actionMenuPresenter.f1193w ? i11 + i18 > 0 : i11 >= 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z7 = z12 & z8;
                }
                if (z7 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z10) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i19 = 0; i19 < i17; i19++) {
                        androidx.appcompat.view.menu.g gVar3 = (androidx.appcompat.view.menu.g) arrayList.get(i19);
                        if (gVar3.getGroupId() == groupId2) {
                            if (gVar3.l()) {
                                i15++;
                            }
                            gVar3.u(false);
                        }
                    }
                }
                if (z7) {
                    i15--;
                }
                gVar2.u(z7);
                z6 = false;
            } else {
                z6 = r32;
                i9 = i6;
                gVar2.u(z6);
            }
            i17++;
            r32 = z6;
            i6 = i9;
            view = null;
            actionMenuPresenter = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b
    public void h(androidx.appcompat.view.menu.g gVar, MenuView.ItemView itemView) {
        itemView.d(gVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) itemView;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f1030l);
        if (this.E == null) {
            this.E = new b();
        }
        actionMenuItemView.setPopupCallback(this.E);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.MenuPresenter
    public void i(Context context, MenuBuilder menuBuilder) {
        super.i(context, menuBuilder);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b7 = androidx.appcompat.view.a.b(context);
        if (!this.f1188r) {
            this.f1187q = b7.f();
        }
        if (!this.f1194x) {
            this.f1189s = b7.c();
        }
        if (!this.f1192v) {
            this.f1191u = b7.d();
        }
        int i6 = this.f1189s;
        if (this.f1187q) {
            if (this.f1184n == null) {
                d dVar = new d(this.f1022b);
                this.f1184n = dVar;
                if (this.f1186p) {
                    dVar.setImageDrawable(this.f1185o);
                    this.f1185o = null;
                    this.f1186p = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f1184n.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i6 -= this.f1184n.getMeasuredWidth();
        } else {
            this.f1184n = null;
        }
        this.f1190t = i6;
        this.f1196z = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public void j(Parcelable parcelable) {
        int i6;
        MenuItem findItem;
        if ((parcelable instanceof SavedState) && (i6 = ((SavedState) parcelable).f1197b) > 0 && (findItem = this.f1024f.findItem(i6)) != null) {
            l((androidx.appcompat.view.menu.m) findItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.MenuPresenter
    public boolean l(androidx.appcompat.view.menu.m mVar) {
        boolean z6 = false;
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.m mVar2 = mVar;
        while (mVar2.i0() != this.f1024f) {
            mVar2 = (androidx.appcompat.view.menu.m) mVar2.i0();
        }
        View B = B(mVar2.getItem());
        if (B == null) {
            return false;
        }
        this.G = mVar.getItem().getItemId();
        int size = mVar.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                break;
            }
            MenuItem item = mVar.getItem(i6);
            if (item.isVisible() && item.getIcon() != null) {
                z6 = true;
                break;
            }
            i6++;
        }
        a aVar = new a(this.f1023e, mVar, B);
        this.C = aVar;
        aVar.g(z6);
        this.C.k();
        super.l(mVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable m() {
        SavedState savedState = new SavedState();
        savedState.f1197b = this.G;
        return savedState;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean n(ViewGroup viewGroup, int i6) {
        if (viewGroup.getChildAt(i6) == this.f1184n) {
            return false;
        }
        return super.n(viewGroup, i6);
    }

    @Override // androidx.appcompat.view.menu.b
    public View p(androidx.appcompat.view.menu.g gVar, View view, ViewGroup viewGroup) {
        int i6;
        View actionView = gVar.getActionView();
        if (actionView == null || gVar.j()) {
            actionView = super.p(gVar, view, viewGroup);
        }
        if (gVar.isActionViewExpanded()) {
            i6 = 8;
        } else {
            i6 = 0;
        }
        actionView.setVisibility(i6);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public MenuView q(ViewGroup viewGroup) {
        MenuView menuView = this.f1030l;
        MenuView q6 = super.q(viewGroup);
        if (menuView != q6) {
            ((ActionMenuView) q6).setPresenter(this);
        }
        return q6;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean s(int i6, androidx.appcompat.view.menu.g gVar) {
        return gVar.l();
    }
}
