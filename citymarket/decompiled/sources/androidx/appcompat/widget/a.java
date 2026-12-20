package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
abstract class a extends ViewGroup {

    /* renamed from: a, reason: collision with root package name */
    protected final C0014a f1664a;

    /* renamed from: b, reason: collision with root package name */
    protected final Context f1665b;

    /* renamed from: c, reason: collision with root package name */
    protected ActionMenuView f1666c;

    /* renamed from: d, reason: collision with root package name */
    protected c f1667d;

    /* renamed from: e, reason: collision with root package name */
    protected int f1668e;

    /* renamed from: f, reason: collision with root package name */
    protected androidx.core.view.q0 f1669f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1670g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1671h;

    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0014a implements androidx.core.view.r0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1672a = false;

        /* renamed from: b, reason: collision with root package name */
        int f1673b;

        protected C0014a() {
        }

        @Override // androidx.core.view.r0
        public void a(View view) {
            this.f1672a = true;
        }

        @Override // androidx.core.view.r0
        public void b(View view) {
            if (this.f1672a) {
                return;
            }
            a aVar = a.this;
            aVar.f1669f = null;
            a.super.setVisibility(this.f1673b);
        }

        @Override // androidx.core.view.r0
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1672a = false;
        }

        public C0014a d(androidx.core.view.q0 q0Var, int i10) {
            a.this.f1669f = q0Var;
            this.f1673b = i10;
            return this;
        }
    }

    a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f1664a = new C0014a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(f.a.f27452a, typedValue, true) || typedValue.resourceId == 0) {
            this.f1665b = context;
        } else {
            this.f1665b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    protected static int d(int i10, int i11, boolean z10) {
        return z10 ? i10 - i11 : i10 + i11;
    }

    protected int c(View view, int i10, int i11, int i12) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, (i10 - view.getMeasuredWidth()) - i12);
    }

    protected int e(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = i11 + ((i12 - measuredHeight) / 2);
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public androidx.core.view.q0 f(int i10, long j10) {
        androidx.core.view.q0 b10;
        androidx.core.view.q0 q0Var = this.f1669f;
        if (q0Var != null) {
            q0Var.c();
        }
        if (i10 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            b10 = androidx.core.view.k0.e(this).b(1.0f);
        } else {
            b10 = androidx.core.view.k0.e(this).b(0.0f);
        }
        b10.f(j10);
        b10.h(this.f1664a.d(b10, i10));
        return b10;
    }

    public int getAnimatedVisibility() {
        return this.f1669f != null ? this.f1664a.f1673b : getVisibility();
    }

    public int getContentHeight() {
        return this.f1668e;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, f.j.f27598a, f.a.f27454c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(f.j.f27647j, 0));
        obtainStyledAttributes.recycle();
        c cVar = this.f1667d;
        if (cVar != null) {
            cVar.y(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1671h = false;
        }
        if (!this.f1671h) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1671h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1671h = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1670g = false;
        }
        if (!this.f1670g) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1670g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1670g = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i10);

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            androidx.core.view.q0 q0Var = this.f1669f;
            if (q0Var != null) {
                q0Var.c();
            }
            super.setVisibility(i10);
        }
    }
}
