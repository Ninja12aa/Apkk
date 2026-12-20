package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.c;

/* loaded from: classes.dex */
public class a0 extends Spinner {

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f1675i = {R.attr.spinnerMode};

    /* renamed from: a, reason: collision with root package name */
    private final androidx.appcompat.widget.f f1676a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f1677b;

    /* renamed from: c, reason: collision with root package name */
    private u0 f1678c;

    /* renamed from: d, reason: collision with root package name */
    private SpinnerAdapter f1679d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1680e;

    /* renamed from: f, reason: collision with root package name */
    private j f1681f;

    /* renamed from: g, reason: collision with root package name */
    int f1682g;

    /* renamed from: h, reason: collision with root package name */
    final Rect f1683h;

    class a extends u0 {

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ h f1684j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f1684j = hVar;
        }

        @Override // androidx.appcompat.widget.u0
        public androidx.appcompat.view.menu.p b() {
            return this.f1684j;
        }

        @Override // androidx.appcompat.widget.u0
        public boolean c() {
            if (a0.this.getInternalPopup().a()) {
                return true;
            }
            a0.this.h();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!a0.this.getInternalPopup().a()) {
                a0.this.h();
            }
            ViewTreeObserver viewTreeObserver = a0.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    private static final class c {
        static void a(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    private static final class d {
        static int a(View view) {
            return view.getTextAlignment();
        }

        static int b(View view) {
            return view.getTextDirection();
        }

        static void c(View view, int i10) {
            view.setTextAlignment(i10);
        }

        static void d(View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    private static final class e {
        static void a(ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (androidx.core.util.c.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    class f implements j, DialogInterface.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        androidx.appcompat.app.c f1687a;

        /* renamed from: b, reason: collision with root package name */
        private ListAdapter f1688b;

        /* renamed from: c, reason: collision with root package name */
        private CharSequence f1689c;

        f() {
        }

        @Override // androidx.appcompat.widget.a0.j
        public boolean a() {
            androidx.appcompat.app.c cVar = this.f1687a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.a0.j
        public int b() {
            return 0;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void d(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.a0.j
        public void dismiss() {
            androidx.appcompat.app.c cVar = this.f1687a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1687a = null;
            }
        }

        @Override // androidx.appcompat.widget.a0.j
        public CharSequence e() {
            return this.f1689c;
        }

        @Override // androidx.appcompat.widget.a0.j
        public Drawable g() {
            return null;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void i(CharSequence charSequence) {
            this.f1689c = charSequence;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void j(int i10) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.a0.j
        public void k(int i10) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.a0.j
        public void l(int i10, int i11) {
            if (this.f1688b == null) {
                return;
            }
            c.a aVar = new c.a(a0.this.getPopupContext());
            CharSequence charSequence = this.f1689c;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            androidx.appcompat.app.c create = aVar.setSingleChoiceItems(this.f1688b, a0.this.getSelectedItemPosition(), this).create();
            this.f1687a = create;
            ListView e10 = create.e();
            d.d(e10, i10);
            d.c(e10, i11);
            this.f1687a.show();
        }

        @Override // androidx.appcompat.widget.a0.j
        public int m() {
            return 0;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void n(ListAdapter listAdapter) {
            this.f1688b = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            a0.this.setSelection(i10);
            if (a0.this.getOnItemClickListener() != null) {
                a0.this.performItemClick(null, i10, this.f1688b.getItemId(i10));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.a0.j
        public void setBackgroundDrawable(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }
    }

    private static class g implements ListAdapter, SpinnerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private SpinnerAdapter f1691a;

        /* renamed from: b, reason: collision with root package name */
        private ListAdapter f1692b;

        public g(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f1691a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1692b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null || Build.VERSION.SDK_INT < 23 || !b0.a(spinnerAdapter)) {
                return;
            }
            e.a(c0.a(spinnerAdapter), theme);
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1692b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i10);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i10) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f1692b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1691a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    class h extends w0 implements j {
        private CharSequence J;
        ListAdapter K;
        private final Rect L;
        private int M;

        class a implements AdapterView.OnItemClickListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0 f1693a;

            a(a0 a0Var) {
                this.f1693a = a0Var;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
                a0.this.setSelection(i10);
                if (a0.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    a0.this.performItemClick(view, i10, hVar.K.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.S(a0.this)) {
                    h.this.dismiss();
                } else {
                    h.this.Q();
                    h.super.show();
                }
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1696a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1696a = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = a0.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1696a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            this.L = new Rect();
            B(a0.this);
            H(true);
            M(0);
            J(new a(a0.this));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x009a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void Q() {
            int i10;
            int i11;
            Drawable g10 = g();
            if (g10 != null) {
                g10.getPadding(a0.this.f1683h);
                i10 = u1.b(a0.this) ? a0.this.f1683h.right : -a0.this.f1683h.left;
            } else {
                Rect rect = a0.this.f1683h;
                rect.right = 0;
                rect.left = 0;
                i10 = 0;
            }
            int paddingLeft = a0.this.getPaddingLeft();
            int paddingRight = a0.this.getPaddingRight();
            int width = a0.this.getWidth();
            a0 a0Var = a0.this;
            int i12 = a0Var.f1682g;
            if (i12 == -2) {
                int f10 = a0Var.f((SpinnerAdapter) this.K, g());
                int i13 = a0.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = a0.this.f1683h;
                int i14 = (i13 - rect2.left) - rect2.right;
                if (f10 > i14) {
                    f10 = i14;
                }
                i11 = Math.max(f10, (width - paddingLeft) - paddingRight);
            } else {
                if (i12 != -1) {
                    D(i12);
                    d(!u1.b(a0.this) ? i10 + (((width - paddingRight) - x()) - R()) : i10 + paddingLeft + R());
                }
                i11 = (width - paddingLeft) - paddingRight;
            }
            D(i11);
            d(!u1.b(a0.this) ? i10 + (((width - paddingRight) - x()) - R()) : i10 + paddingLeft + R());
        }

        public int R() {
            return this.M;
        }

        boolean S(View view) {
            return androidx.core.view.k0.V(view) && view.getGlobalVisibleRect(this.L);
        }

        @Override // androidx.appcompat.widget.a0.j
        public CharSequence e() {
            return this.J;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void i(CharSequence charSequence) {
            this.J = charSequence;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void k(int i10) {
            this.M = i10;
        }

        @Override // androidx.appcompat.widget.a0.j
        public void l(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean a10 = a();
            Q();
            G(2);
            super.show();
            ListView h10 = h();
            h10.setChoiceMode(1);
            d.d(h10, i10);
            d.c(h10, i11);
            N(a0.this.getSelectedItemPosition());
            if (a10 || (viewTreeObserver = a0.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            I(new c(bVar));
        }

        @Override // androidx.appcompat.widget.w0, androidx.appcompat.widget.a0.j
        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.K = listAdapter;
        }
    }

    static class i extends View.BaseSavedState {
        public static final Parcelable.Creator<i> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        boolean f1698a;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public i createFromParcel(Parcel parcel) {
                return new i(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public i[] newArray(int i10) {
                return new i[i10];
            }
        }

        i(Parcel parcel) {
            super(parcel);
            this.f1698a = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f1698a ? (byte) 1 : (byte) 0);
        }

        i(Parcelable parcelable) {
            super(parcelable);
        }
    }

    interface j {
        boolean a();

        int b();

        void d(int i10);

        void dismiss();

        CharSequence e();

        Drawable g();

        void i(CharSequence charSequence);

        void j(int i10);

        void k(int i10);

        void l(int i10, int i11);

        int m();

        void n(ListAdapter listAdapter);

        void setBackgroundDrawable(Drawable drawable);
    }

    public a0(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            fVar.b();
        }
    }

    int f(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i11;
        }
        drawable.getPadding(this.f1683h);
        Rect rect = this.f1683h;
        return i11 + rect.left + rect.right;
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        j jVar = this.f1681f;
        return jVar != null ? jVar.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        j jVar = this.f1681f;
        return jVar != null ? jVar.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f1681f != null ? this.f1682g : super.getDropDownWidth();
    }

    final j getInternalPopup() {
        return this.f1681f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        j jVar = this.f1681f;
        return jVar != null ? jVar.g() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f1677b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        j jVar = this.f1681f;
        return jVar != null ? jVar.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            return fVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            return fVar.d();
        }
        return null;
    }

    void h() {
        this.f1681f.l(d.b(this), d.a(this));
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j jVar = this.f1681f;
        if (jVar == null || !jVar.a()) {
            return;
        }
        this.f1681f.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f1681f == null || View.MeasureSpec.getMode(i10) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), f(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        i iVar = (i) parcelable;
        super.onRestoreInstanceState(iVar.getSuperState());
        if (!iVar.f1698a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        i iVar = new i(super.onSaveInstanceState());
        j jVar = this.f1681f;
        iVar.f1698a = jVar != null && jVar.a();
        return iVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u0 u0Var = this.f1678c;
        if (u0Var == null || !u0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        j jVar = this.f1681f;
        if (jVar == null) {
            return super.performClick();
        }
        if (jVar.a()) {
            return true;
        }
        h();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            fVar.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            fVar.g(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i10) {
        j jVar = this.f1681f;
        if (jVar == null) {
            super.setDropDownHorizontalOffset(i10);
        } else {
            jVar.k(i10);
            this.f1681f.d(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i10) {
        j jVar = this.f1681f;
        if (jVar != null) {
            jVar.j(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i10) {
        if (this.f1681f != null) {
            this.f1682g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        j jVar = this.f1681f;
        if (jVar != null) {
            jVar.setBackgroundDrawable(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i10) {
        setPopupBackgroundDrawable(g.a.b(getPopupContext(), i10));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        j jVar = this.f1681f;
        if (jVar != null) {
            jVar.i(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            fVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.f fVar = this.f1676a;
        if (fVar != null) {
            fVar.j(mode);
        }
    }

    public a0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, f.a.M);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1680e) {
            this.f1679d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1681f != null) {
            Context context = this.f1677b;
            if (context == null) {
                context = getContext();
            }
            this.f1681f.n(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public a0(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public a0(Context context, AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        if (r11 == null) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.a0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a0(Context context, AttributeSet attributeSet, int i10, int i11, Resources.Theme theme) {
        super(context, attributeSet, i10);
        androidx.appcompat.view.d dVar;
        ?? r11;
        TypedArray typedArray;
        TypedArray typedArray2;
        CharSequence[] q10;
        SpinnerAdapter spinnerAdapter;
        this.f1683h = new Rect();
        g1.a(this, getContext());
        k1 v10 = k1.v(context, attributeSet, f.j.H2, i10, 0);
        this.f1676a = new androidx.appcompat.widget.f(this);
        try {
            if (theme != null) {
                dVar = new androidx.appcompat.view.d(context, theme);
            } else {
                int n10 = v10.n(f.j.M2, 0);
                if (n10 == 0) {
                    this.f1677b = context;
                    r11 = -1;
                    typedArray = null;
                    if (i11 == -1) {
                        try {
                            typedArray2 = context.obtainStyledAttributes(attributeSet, f1675i, i10, 0);
                            try {
                                boolean hasValue = typedArray2.hasValue(0);
                                r11 = typedArray2;
                                if (hasValue) {
                                    i11 = typedArray2.getInt(0, 0);
                                    r11 = typedArray2;
                                }
                            } catch (Exception e10) {
                                e = e10;
                                Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                                r11 = typedArray2;
                            }
                        } catch (Exception e11) {
                            e = e11;
                            typedArray2 = null;
                        } catch (Throwable th) {
                            th = th;
                            if (typedArray != null) {
                                typedArray.recycle();
                            }
                            throw th;
                        }
                        r11.recycle();
                    }
                    if (i11 != 0) {
                        f fVar = new f();
                        this.f1681f = fVar;
                        fVar.i(v10.o(f.j.K2));
                    } else if (i11 == 1) {
                        h hVar = new h(this.f1677b, attributeSet, i10);
                        k1 v11 = k1.v(this.f1677b, attributeSet, f.j.H2, i10, 0);
                        this.f1682g = v11.m(f.j.L2, -2);
                        hVar.setBackgroundDrawable(v11.g(f.j.J2));
                        hVar.i(v10.o(f.j.K2));
                        v11.w();
                        this.f1681f = hVar;
                        this.f1678c = new a(this, hVar);
                    }
                    q10 = v10.q(f.j.I2);
                    if (q10 != null) {
                        ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, q10);
                        arrayAdapter.setDropDownViewResource(f.g.f27573v);
                        setAdapter(arrayAdapter);
                    }
                    v10.w();
                    this.f1680e = true;
                    spinnerAdapter = this.f1679d;
                    if (spinnerAdapter != null) {
                        setAdapter(spinnerAdapter);
                        this.f1679d = null;
                    }
                    this.f1676a.e(attributeSet, i10);
                    return;
                }
                dVar = new androidx.appcompat.view.d(context, n10);
            }
            if (i11 == -1) {
            }
            if (i11 != 0) {
            }
            q10 = v10.q(f.j.I2);
            if (q10 != null) {
            }
            v10.w();
            this.f1680e = true;
            spinnerAdapter = this.f1679d;
            if (spinnerAdapter != null) {
            }
            this.f1676a.e(attributeSet, i10);
            return;
        } catch (Throwable th2) {
            th = th2;
            typedArray = r11;
        }
        this.f1677b = dVar;
        r11 = -1;
        typedArray = null;
    }
}
