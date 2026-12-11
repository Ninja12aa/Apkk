package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import i.AbstractC1449a;
import java.lang.ref.WeakReference;
import n.G0;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: S, reason: collision with root package name */
    public int f5503S;

    /* renamed from: T, reason: collision with root package name */
    public int f5504T;

    /* renamed from: U, reason: collision with root package name */
    public WeakReference f5505U;

    /* renamed from: V, reason: collision with root package name */
    public LayoutInflater f5506V;

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f5503S = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9977u, 0, 0);
        this.f5504T = obtainStyledAttributes.getResourceId(2, -1);
        this.f5503S = obtainStyledAttributes.getResourceId(1, 0);
        setId(obtainStyledAttributes.getResourceId(0, -1));
        obtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.f5504T;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f5506V;
    }

    public int getLayoutResource() {
        return this.f5503S;
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i5) {
        this.f5504T = i5;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f5506V = layoutInflater;
    }

    public void setLayoutResource(int i5) {
        this.f5503S = i5;
    }

    @Override // android.view.View
    public void setVisibility(int i5) {
        WeakReference weakReference = this.f5505U;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i5);
            return;
        }
        super.setVisibility(i5);
        if (i5 == 0 || i5 == 4) {
            ViewParent parent = getParent();
            if (!(parent instanceof ViewGroup)) {
                throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
            }
            if (this.f5503S == 0) {
                throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            LayoutInflater layoutInflater = this.f5506V;
            if (layoutInflater == null) {
                layoutInflater = LayoutInflater.from(getContext());
            }
            View inflate = layoutInflater.inflate(this.f5503S, viewGroup, false);
            int i6 = this.f5504T;
            if (i6 != -1) {
                inflate.setId(i6);
            }
            int indexOfChild = viewGroup.indexOfChild(this);
            viewGroup.removeViewInLayout(this);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams != null) {
                viewGroup.addView(inflate, indexOfChild, layoutParams);
            } else {
                viewGroup.addView(inflate, indexOfChild);
            }
            this.f5505U = new WeakReference(inflate);
        }
    }

    public void setOnInflateListener(G0 g02) {
    }
}
