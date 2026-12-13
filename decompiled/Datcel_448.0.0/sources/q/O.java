package q;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import j.AbstractC0847a;
import o4.C1035e;
import p.ViewTreeObserverOnGlobalLayoutListenerC1052d;
import w0.AbstractC1404c;

/* loaded from: classes.dex */
public final class O extends Spinner {

    /* renamed from: v, reason: collision with root package name */
    public static final int[] f15181v = {R.attr.spinnerMode};

    /* renamed from: a, reason: collision with root package name */
    public final D2.n f15182a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f15183b;

    /* renamed from: c, reason: collision with root package name */
    public final G f15184c;

    /* renamed from: d, reason: collision with root package name */
    public SpinnerAdapter f15185d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15186e;

    /* renamed from: f, reason: collision with root package name */
    public final N f15187f;

    /* renamed from: t, reason: collision with root package name */
    public int f15188t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f15189u;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        if (r7 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public O(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.linn.datcel.R.attr.spinnerStyle);
        TypedArray typedArray;
        this.f15189u = new Rect();
        R0.a(this, getContext());
        int[] iArr = AbstractC0847a.f13294u;
        C1035e z8 = C1035e.z(context, attributeSet, iArr, com.linn.datcel.R.attr.spinnerStyle);
        this.f15182a = new D2.n(this);
        TypedArray typedArray2 = (TypedArray) z8.f14638b;
        int resourceId = typedArray2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f15183b = new o.c(context, resourceId);
        } else {
            this.f15183b = context;
        }
        int i9 = -1;
        TypedArray typedArray3 = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, f15181v, com.linn.datcel.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArray.hasValue(0)) {
                        i9 = typedArray.getInt(0, 0);
                    }
                } catch (Exception e9) {
                    e = e9;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                }
            } catch (Throwable th) {
                th = th;
                typedArray3 = typedArray;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray3 != null) {
            }
            throw th;
        }
        typedArray.recycle();
        if (i9 == 0) {
            I i10 = new I(this);
            this.f15187f = i10;
            i10.f15157c = typedArray2.getString(2);
        } else if (i9 == 1) {
            L l = new L(this, this.f15183b, attributeSet);
            C1035e z9 = C1035e.z(this.f15183b, attributeSet, iArr, com.linn.datcel.R.attr.spinnerStyle);
            this.f15188t = ((TypedArray) z9.f14638b).getLayoutDimension(3, -2);
            l.h(z9.u(1));
            l.P = typedArray2.getString(2);
            z9.A();
            this.f15187f = l;
            this.f15184c = new G(this, this, l);
        }
        CharSequence[] textArray = typedArray2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.linn.datcel.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        z8.A();
        this.f15186e = true;
        SpinnerAdapter spinnerAdapter = this.f15185d;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f15185d = null;
        }
        this.f15182a.f(attributeSet, com.linn.datcel.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i9 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i10 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i9) {
                view = null;
                i9 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i10 = Math.max(i10, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i10;
        }
        Rect rect = this.f15189u;
        drawable.getPadding(rect);
        return rect.left + rect.right + i10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            nVar.b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        N n2 = this.f15187f;
        return n2 != null ? n2.a() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        N n2 = this.f15187f;
        return n2 != null ? n2.m() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f15187f != null ? this.f15188t : super.getDropDownWidth();
    }

    public final N getInternalPopup() {
        return this.f15187f;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        N n2 = this.f15187f;
        return n2 != null ? n2.e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f15183b;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        N n2 = this.f15187f;
        return n2 != null ? n2.n() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            return nVar.d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            return nVar.e();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        N n2 = this.f15187f;
        if (n2 == null || !n2.b()) {
            return;
        }
        n2.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        if (this.f15187f == null || View.MeasureSpec.getMode(i9) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i9)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        M m = (M) parcelable;
        super.onRestoreInstanceState(m.getSuperState());
        if (!m.f15172a || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1052d(this, 2));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        M m = new M(super.onSaveInstanceState());
        N n2 = this.f15187f;
        m.f15172a = n2 != null && n2.b();
        return m;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        G g2 = this.f15184c;
        if (g2 == null || !g2.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        N n2 = this.f15187f;
        if (n2 == null) {
            return super.performClick();
        }
        if (n2.b()) {
            return true;
        }
        this.f15187f.l(getTextDirection(), getTextAlignment());
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            nVar.g();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            nVar.h(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i9) {
        N n2 = this.f15187f;
        if (n2 == null) {
            super.setDropDownHorizontalOffset(i9);
        } else {
            n2.j(i9);
            n2.k(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i9) {
        N n2 = this.f15187f;
        if (n2 != null) {
            n2.i(i9);
        } else {
            super.setDropDownVerticalOffset(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i9) {
        if (this.f15187f != null) {
            this.f15188t = i9;
        } else {
            super.setDropDownWidth(i9);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        N n2 = this.f15187f;
        if (n2 != null) {
            n2.h(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i9) {
        setPopupBackgroundDrawable(AbstractC1404c.l(getPopupContext(), i9));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        N n2 = this.f15187f;
        if (n2 != null) {
            n2.g(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            nVar.l(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        D2.n nVar = this.f15182a;
        if (nVar != null) {
            nVar.m(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f15186e) {
            this.f15185d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        N n2 = this.f15187f;
        if (n2 != null) {
            Context context = this.f15183b;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            J j9 = new J();
            j9.f15159a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                j9.f15160b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                H.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            n2.p(j9);
        }
    }
}
