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
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListener;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a extends ViewGroup {

    /* renamed from: b, reason: collision with root package name */
    protected final C0011a f1388b;

    /* renamed from: e, reason: collision with root package name */
    protected final Context f1389e;

    /* renamed from: f, reason: collision with root package name */
    protected ActionMenuView f1390f;

    /* renamed from: g, reason: collision with root package name */
    protected ActionMenuPresenter f1391g;

    /* renamed from: h, reason: collision with root package name */
    protected int f1392h;

    /* renamed from: i, reason: collision with root package name */
    protected androidx.core.view.u f1393i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f1394j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f1395k;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    protected class C0011a implements ViewPropertyAnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1396a = false;

        /* renamed from: b, reason: collision with root package name */
        int f1397b;

        protected C0011a() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void a(View view) {
            this.f1396a = true;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void b(View view) {
            if (this.f1396a) {
                return;
            }
            a aVar = a.this;
            aVar.f1393i = null;
            a.super.setVisibility(this.f1397b);
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public void c(View view) {
            a.super.setVisibility(0);
            this.f1396a = false;
        }

        public C0011a d(androidx.core.view.u uVar, int i6) {
            a.this.f1393i = uVar;
            this.f1397b = i6;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1388b = new C0011a();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(c.a.f5424a, typedValue, true) && typedValue.resourceId != 0) {
            this.f1389e = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f1389e = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int d(int i6, int i7, boolean z6) {
        if (z6) {
            return i6 - i7;
        }
        return i6 + i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(View view, int i6, int i7, int i8) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE), i7);
        return Math.max(0, (i6 - view.getMeasuredWidth()) - i8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int e(View view, int i6, int i7, int i8, boolean z6) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i9 = i7 + ((i8 - measuredHeight) / 2);
        if (z6) {
            view.layout(i6 - measuredWidth, i9, i6, measuredHeight + i9);
        } else {
            view.layout(i6, i9, i6 + measuredWidth, measuredHeight + i9);
        }
        if (z6) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    public androidx.core.view.u f(int i6, long j6) {
        androidx.core.view.u uVar = this.f1393i;
        if (uVar != null) {
            uVar.c();
        }
        if (i6 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            androidx.core.view.u b7 = ViewCompat.e(this).b(1.0f);
            b7.e(j6);
            b7.g(this.f1388b.d(b7, i6));
            return b7;
        }
        androidx.core.view.u b8 = ViewCompat.e(this).b(0.0f);
        b8.e(j6);
        b8.g(this.f1388b.d(b8, i6));
        return b8;
    }

    public int getAnimatedVisibility() {
        if (this.f1393i != null) {
            return this.f1388b.f1397b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f1392h;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(null, c.j.f5560a, c.a.f5426c, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(c.j.f5605j, 0));
        obtainStyledAttributes.recycle();
        ActionMenuPresenter actionMenuPresenter = this.f1391g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.H(configuration);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f1395k = false;
        }
        if (!this.f1395k) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f1395k = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f1395k = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f1394j = false;
        }
        if (!this.f1394j) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f1394j = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f1394j = false;
        }
        return true;
    }

    public abstract void setContentHeight(int i6);

    @Override // android.view.View
    public void setVisibility(int i6) {
        if (i6 != getVisibility()) {
            androidx.core.view.u uVar = this.f1393i;
            if (uVar != null) {
                uVar.c();
            }
            super.setVisibility(i6);
        }
    }
}
