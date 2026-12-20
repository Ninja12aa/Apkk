package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    final f f1552a;

    /* renamed from: b, reason: collision with root package name */
    private final g f1553b;

    /* renamed from: c, reason: collision with root package name */
    private final View f1554c;

    /* renamed from: d, reason: collision with root package name */
    private final Drawable f1555d;

    /* renamed from: e, reason: collision with root package name */
    final FrameLayout f1556e;

    /* renamed from: f, reason: collision with root package name */
    private final ImageView f1557f;

    /* renamed from: g, reason: collision with root package name */
    final FrameLayout f1558g;

    /* renamed from: h, reason: collision with root package name */
    private final ImageView f1559h;

    /* renamed from: i, reason: collision with root package name */
    private final int f1560i;

    /* renamed from: j, reason: collision with root package name */
    androidx.core.view.b f1561j;

    /* renamed from: k, reason: collision with root package name */
    final DataSetObserver f1562k;

    /* renamed from: l, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f1563l;

    /* renamed from: m, reason: collision with root package name */
    private w0 f1564m;

    /* renamed from: n, reason: collision with root package name */
    PopupWindow.OnDismissListener f1565n;

    /* renamed from: o, reason: collision with root package name */
    boolean f1566o;

    /* renamed from: p, reason: collision with root package name */
    int f1567p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f1568q;

    /* renamed from: r, reason: collision with root package name */
    private int f1569r;

    public static class InnerLayout extends LinearLayout {

        /* renamed from: a, reason: collision with root package name */
        private static final int[] f1570a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            k1 u10 = k1.u(context, attributeSet, f1570a);
            setBackgroundDrawable(u10.g(0));
            u10.w();
        }
    }

    class a extends DataSetObserver {
        a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.f1552a.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.f1552a.notifyDataSetInvalidated();
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.b()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().show();
                androidx.core.view.b bVar = ActivityChooserView.this.f1561j;
                if (bVar != null) {
                    bVar.k(true);
                }
            }
        }
    }

    class c extends View.AccessibilityDelegate {
        c() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            androidx.core.view.accessibility.g0.H0(accessibilityNodeInfo).Z(true);
        }
    }

    class d extends u0 {
        d(View view) {
            super(view);
        }

        @Override // androidx.appcompat.widget.u0
        public androidx.appcompat.view.menu.p b() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // androidx.appcompat.widget.u0
        protected boolean c() {
            ActivityChooserView.this.c();
            return true;
        }

        @Override // androidx.appcompat.widget.u0
        protected boolean d() {
            ActivityChooserView.this.a();
            return true;
        }
    }

    class e extends DataSetObserver {
        e() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.e();
        }
    }

    private class f extends BaseAdapter {

        /* renamed from: a, reason: collision with root package name */
        private androidx.appcompat.widget.d f1576a;

        /* renamed from: b, reason: collision with root package name */
        private int f1577b = 4;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1578c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f1579d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f1580e;

        f() {
        }

        public int a() {
            return this.f1576a.f();
        }

        public androidx.appcompat.widget.d b() {
            return this.f1576a;
        }

        public ResolveInfo c() {
            return this.f1576a.h();
        }

        public int d() {
            return this.f1576a.i();
        }

        public boolean e() {
            return this.f1578c;
        }

        public int f() {
            int i10 = this.f1577b;
            this.f1577b = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            View view = null;
            int i11 = 0;
            for (int i12 = 0; i12 < count; i12++) {
                view = getView(i12, view, null);
                view.measure(makeMeasureSpec, makeMeasureSpec2);
                i11 = Math.max(i11, view.getMeasuredWidth());
            }
            this.f1577b = i10;
            return i11;
        }

        public void g(androidx.appcompat.widget.d dVar) {
            androidx.appcompat.widget.d b10 = ActivityChooserView.this.f1552a.b();
            if (b10 != null && ActivityChooserView.this.isShown()) {
                b10.unregisterObserver(ActivityChooserView.this.f1562k);
            }
            this.f1576a = dVar;
            if (dVar != null && ActivityChooserView.this.isShown()) {
                dVar.registerObserver(ActivityChooserView.this.f1562k);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int f10 = this.f1576a.f();
            if (!this.f1578c && this.f1576a.h() != null) {
                f10--;
            }
            int min = Math.min(f10, this.f1577b);
            return this.f1580e ? min + 1 : min;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.f1578c && this.f1576a.h() != null) {
                i10++;
            }
            return this.f1576a.e(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i10) {
            return (this.f1580e && i10 == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View inflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(f.g.f27557f, viewGroup, false);
                inflate.setId(1);
                ((TextView) inflate.findViewById(f.f.S)).setText(ActivityChooserView.this.getContext().getString(f.h.f27575b));
                return inflate;
            }
            if (view == null || view.getId() != f.f.f27549x) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(f.g.f27557f, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(f.f.f27547v);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i10);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(f.f.S)).setText(resolveInfo.loadLabel(packageManager));
            if (this.f1578c && i10 == 0 && this.f1579d) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }

        public void h(int i10) {
            if (this.f1577b != i10) {
                this.f1577b = i10;
                notifyDataSetChanged();
            }
        }

        public void i(boolean z10, boolean z11) {
            if (this.f1578c == z10 && this.f1579d == z11) {
                return;
            }
            this.f1578c = z10;
            this.f1579d = z11;
            notifyDataSetChanged();
        }

        public void j(boolean z10) {
            if (this.f1580e != z10) {
                this.f1580e = z10;
                notifyDataSetChanged();
            }
        }
    }

    private class g implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        g() {
        }

        private void a() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.f1565n;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1558g) {
                if (view != activityChooserView.f1556e) {
                    throw new IllegalArgumentException();
                }
                activityChooserView.f1566o = false;
                activityChooserView.d(activityChooserView.f1567p);
                return;
            }
            activityChooserView.a();
            Intent b10 = ActivityChooserView.this.f1552a.b().b(ActivityChooserView.this.f1552a.b().g(ActivityChooserView.this.f1552a.c()));
            if (b10 != null) {
                b10.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(b10);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            a();
            androidx.core.view.b bVar = ActivityChooserView.this.f1561j;
            if (bVar != null) {
                bVar.k(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
            int itemViewType = ((f) adapterView.getAdapter()).getItemViewType(i10);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.d(Api.BaseClientBuilder.API_PRIORITY_OTHER);
                return;
            }
            ActivityChooserView.this.a();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (activityChooserView.f1566o) {
                if (i10 > 0) {
                    activityChooserView.f1552a.b().o(i10);
                    return;
                }
                return;
            }
            if (!activityChooserView.f1552a.e()) {
                i10++;
            }
            Intent b10 = ActivityChooserView.this.f1552a.b().b(i10);
            if (b10 != null) {
                b10.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(b10);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.f1558g) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.f1552a.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.f1566o = true;
                activityChooserView2.d(activityChooserView2.f1567p);
            }
            return true;
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public boolean a() {
        if (!b()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.f1563l);
        return true;
    }

    public boolean b() {
        return getListPopupWindow().a();
    }

    public boolean c() {
        if (b() || !this.f1568q) {
            return false;
        }
        this.f1566o = false;
        d(this.f1567p);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    void d(int i10) {
        f fVar;
        if (this.f1552a.b() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.f1563l);
        ?? r02 = this.f1558g.getVisibility() == 0 ? 1 : 0;
        int a10 = this.f1552a.a();
        if (i10 == Integer.MAX_VALUE || a10 <= i10 + r02) {
            this.f1552a.j(false);
            fVar = this.f1552a;
        } else {
            this.f1552a.j(true);
            fVar = this.f1552a;
            i10--;
        }
        fVar.h(i10);
        w0 listPopupWindow = getListPopupWindow();
        if (listPopupWindow.a()) {
            return;
        }
        if (this.f1566o || r02 == 0) {
            this.f1552a.i(true, r02);
        } else {
            this.f1552a.i(false, false);
        }
        listPopupWindow.D(Math.min(this.f1552a.f(), this.f1560i));
        listPopupWindow.show();
        androidx.core.view.b bVar = this.f1561j;
        if (bVar != null) {
            bVar.k(true);
        }
        listPopupWindow.h().setContentDescription(getContext().getString(f.h.f27576c));
        listPopupWindow.h().setSelector(new ColorDrawable(0));
    }

    void e() {
        View view;
        Drawable drawable;
        if (this.f1552a.getCount() > 0) {
            this.f1556e.setEnabled(true);
        } else {
            this.f1556e.setEnabled(false);
        }
        int a10 = this.f1552a.a();
        int d10 = this.f1552a.d();
        if (a10 == 1 || (a10 > 1 && d10 > 0)) {
            this.f1558g.setVisibility(0);
            ResolveInfo c10 = this.f1552a.c();
            PackageManager packageManager = getContext().getPackageManager();
            this.f1559h.setImageDrawable(c10.loadIcon(packageManager));
            if (this.f1569r != 0) {
                this.f1558g.setContentDescription(getContext().getString(this.f1569r, c10.loadLabel(packageManager)));
            }
        } else {
            this.f1558g.setVisibility(8);
        }
        if (this.f1558g.getVisibility() == 0) {
            view = this.f1554c;
            drawable = this.f1555d;
        } else {
            view = this.f1554c;
            drawable = null;
        }
        view.setBackgroundDrawable(drawable);
    }

    public androidx.appcompat.widget.d getDataModel() {
        return this.f1552a.b();
    }

    w0 getListPopupWindow() {
        if (this.f1564m == null) {
            w0 w0Var = new w0(getContext());
            this.f1564m = w0Var;
            w0Var.n(this.f1552a);
            this.f1564m.B(this);
            this.f1564m.H(true);
            this.f1564m.J(this.f1553b);
            this.f1564m.I(this.f1553b);
        }
        return this.f1564m;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.appcompat.widget.d b10 = this.f1552a.b();
        if (b10 != null) {
            b10.registerObserver(this.f1562k);
        }
        this.f1568q = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.d b10 = this.f1552a.b();
        if (b10 != null) {
            b10.unregisterObserver(this.f1562k);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f1563l);
        }
        if (b()) {
            a();
        }
        this.f1568q = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f1554c.layout(0, 0, i12 - i10, i13 - i11);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        View view = this.f1554c;
        if (this.f1558g.getVisibility() != 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i11), Ints.MAX_POWER_OF_TWO);
        }
        measureChild(view, i10, i11);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(androidx.appcompat.widget.d dVar) {
        this.f1552a.g(dVar);
        if (b()) {
            a();
            c();
        }
    }

    public void setDefaultActionButtonContentDescription(int i10) {
        this.f1569r = i10;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i10) {
        this.f1557f.setContentDescription(getContext().getString(i10));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f1557f.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i10) {
        this.f1567p = i10;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f1565n = onDismissListener;
    }

    public void setProvider(androidx.core.view.b bVar) {
        this.f1561j = bVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1562k = new a();
        this.f1563l = new b();
        this.f1567p = 4;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.E, i10, 0);
        androidx.core.view.k0.q0(this, context, f.j.E, attributeSet, obtainStyledAttributes, i10, 0);
        this.f1567p = obtainStyledAttributes.getInt(f.j.G, 4);
        Drawable drawable = obtainStyledAttributes.getDrawable(f.j.F);
        obtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(f.g.f27556e, (ViewGroup) this, true);
        g gVar = new g();
        this.f1553b = gVar;
        View findViewById = findViewById(f.f.f27535j);
        this.f1554c = findViewById;
        this.f1555d = findViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(f.f.f27543r);
        this.f1558g = frameLayout;
        frameLayout.setOnClickListener(gVar);
        frameLayout.setOnLongClickListener(gVar);
        this.f1559h = (ImageView) frameLayout.findViewById(f.f.f27548w);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(f.f.f27545t);
        frameLayout2.setOnClickListener(gVar);
        frameLayout2.setAccessibilityDelegate(new c());
        frameLayout2.setOnTouchListener(new d(frameLayout2));
        this.f1556e = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(f.f.f27548w);
        this.f1557f = imageView;
        imageView.setImageDrawable(drawable);
        f fVar = new f();
        this.f1552a = fVar;
        fVar.registerDataSetObserver(new e());
        Resources resources = context.getResources();
        this.f1560i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(f.d.f27488b));
    }
}
