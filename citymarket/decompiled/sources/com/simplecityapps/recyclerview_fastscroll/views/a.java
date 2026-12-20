package com.simplecityapps.recyclerview_fastscroll.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public abstract class a extends RecyclerView implements RecyclerView.s {

    /* renamed from: a, reason: collision with root package name */
    private FastScroller f25803a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f25804b;

    /* renamed from: c, reason: collision with root package name */
    private c f25805c;

    /* renamed from: d, reason: collision with root package name */
    private int f25806d;

    /* renamed from: e, reason: collision with root package name */
    private int f25807e;

    /* renamed from: f, reason: collision with root package name */
    private int f25808f;

    /* renamed from: g, reason: collision with root package name */
    private SparseIntArray f25809g;

    /* renamed from: h, reason: collision with root package name */
    private b f25810h;

    private class b extends RecyclerView.i {
        private b() {
        }

        private void a() {
            a.this.f25809g.clear();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onChanged() {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeChanged(int i10, int i11, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeInserted(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeMoved(int i10, int i11, int i12) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.i
        public void onItemRangeRemoved(int i10, int i11) {
            a();
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        int f25812a;

        /* renamed from: b, reason: collision with root package name */
        int f25813b;

        /* renamed from: c, reason: collision with root package name */
        int f25814c;
    }

    public interface d {
        String a(int i10);
    }

    public a(Context context) {
        this(context, null);
    }

    private float r0(float f10) {
        getAdapter();
        return getAdapter().getItemCount() * f10;
    }

    private void t0(c cVar) {
        cVar.f25812a = -1;
        cVar.f25813b = -1;
        cVar.f25814c = -1;
        if (getAdapter().getItemCount() == 0 || getChildCount() == 0) {
            return;
        }
        View childAt = getChildAt(0);
        cVar.f25812a = getChildAdapterPosition(childAt);
        if (getLayoutManager() instanceof GridLayoutManager) {
            cVar.f25812a /= ((GridLayoutManager) getLayoutManager()).U();
        }
        getAdapter();
        cVar.f25813b = getLayoutManager().getDecoratedTop(childAt);
        cVar.f25814c = childAt.getHeight() + getLayoutManager().getTopDecorationHeight(childAt) + getLayoutManager().getBottomDecorationHeight(childAt);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != 3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean u0(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.f25808f = y10;
                    this.f25803a.k(motionEvent, this.f25806d, this.f25807e, y10, null);
                }
            }
            this.f25803a.k(motionEvent, this.f25806d, this.f25807e, this.f25808f, null);
        } else {
            this.f25806d = x10;
            this.f25808f = y10;
            this.f25807e = y10;
            this.f25803a.k(motionEvent, x10, y10, y10, null);
        }
        return this.f25803a.l();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void G(boolean z10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f25804b) {
            w0();
            this.f25803a.g(canvas);
        }
    }

    protected int getAvailableScrollBarHeight() {
        return ((getHeight() - getPaddingTop()) - getPaddingBottom()) - this.f25803a.i();
    }

    public int getScrollBarThumbHeight() {
        return this.f25803a.i();
    }

    public int getScrollBarWidth() {
        return this.f25803a.j();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void m(RecyclerView recyclerView, MotionEvent motionEvent) {
        u0(motionEvent);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        addOnItemTouchListener(this);
    }

    public void q0(boolean z10) {
        this.f25803a.h(z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean s(RecyclerView recyclerView, MotionEvent motionEvent) {
        return u0(motionEvent);
    }

    protected int s0(int i10, int i11) {
        return (((getPaddingTop() + i11) + i10) + getPaddingBottom()) - getHeight();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.g gVar) {
        if (getAdapter() != null) {
            getAdapter().unregisterAdapterDataObserver(this.f25810h);
        }
        if (gVar != null) {
            gVar.registerAdapterDataObserver(this.f25810h);
        }
        super.setAdapter(gVar);
    }

    public void setAutoHideDelay(int i10) {
        this.f25803a.o(i10);
    }

    public void setAutoHideEnabled(boolean z10) {
        this.f25803a.p(z10);
    }

    public void setFastScrollEnabled(boolean z10) {
        this.f25804b = z10;
    }

    public void setOnFastScrollStateChangeListener(s7.a aVar) {
    }

    public void setPopUpTypeface(Typeface typeface) {
        this.f25803a.v(typeface);
    }

    public void setPopupBgColor(int i10) {
        this.f25803a.r(i10);
    }

    public void setPopupPosition(int i10) {
        this.f25803a.s(i10);
    }

    public void setPopupTextColor(int i10) {
        this.f25803a.t(i10);
    }

    public void setPopupTextSize(int i10) {
        this.f25803a.u(i10);
    }

    @Deprecated
    public void setStateChangeListener(s7.a aVar) {
        setOnFastScrollStateChangeListener(aVar);
    }

    public void setThumbColor(int i10) {
        this.f25803a.w(i10);
    }

    @Deprecated
    public void setThumbEnabled(boolean z10) {
        setFastScrollEnabled(z10);
    }

    public void setThumbInactiveColor(int i10) {
        this.f25803a.x(i10);
    }

    public void setTrackColor(int i10) {
        this.f25803a.z(i10);
    }

    protected boolean v0() {
        if (getLayoutManager() instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) getLayoutManager()).getReverseLayout();
        }
        return false;
    }

    public void w0() {
        if (getAdapter() == null) {
            return;
        }
        int itemCount = getAdapter().getItemCount();
        if (getLayoutManager() instanceof GridLayoutManager) {
            itemCount = (int) Math.ceil(itemCount / ((GridLayoutManager) getLayoutManager()).U());
        }
        if (itemCount != 0) {
            t0(this.f25805c);
            c cVar = this.f25805c;
            if (cVar.f25812a >= 0) {
                y0(cVar, itemCount);
                return;
            }
        }
        this.f25803a.y(-1, -1);
    }

    public String x0(float f10) {
        int i10;
        int itemCount = getAdapter().getItemCount();
        if (itemCount == 0) {
            return "";
        }
        if (getLayoutManager() instanceof GridLayoutManager) {
            i10 = ((GridLayoutManager) getLayoutManager()).U();
            itemCount = (int) Math.ceil(itemCount / i10);
        } else {
            i10 = 1;
        }
        stopScroll();
        t0(this.f25805c);
        getAdapter();
        float r02 = r0(f10);
        int s02 = (int) (s0(itemCount * this.f25805c.f25814c, 0) * f10);
        int i11 = this.f25805c.f25814c;
        ((LinearLayoutManager) getLayoutManager()).scrollToPositionWithOffset((i10 * s02) / i11, -(s02 % i11));
        if (!(getAdapter() instanceof d)) {
            return "";
        }
        if (f10 == 1.0f) {
            r02 = getAdapter().getItemCount() - 1;
        }
        return ((d) getAdapter()).a((int) r02);
    }

    protected void y0(c cVar, int i10) {
        getAdapter();
        int s02 = s0(i10 * cVar.f25814c, 0);
        int i11 = cVar.f25812a * cVar.f25814c;
        int availableScrollBarHeight = getAvailableScrollBarHeight();
        if (s02 <= 0) {
            this.f25803a.y(-1, -1);
            return;
        }
        int min = Math.min(s02, getPaddingTop() + i11);
        boolean v02 = v0();
        int i12 = cVar.f25813b;
        int i13 = (int) (((v02 ? (min + i12) - availableScrollBarHeight : min - i12) / s02) * availableScrollBarHeight);
        this.f25803a.y(t7.a.a(getResources()) ? 0 : getWidth() - this.f25803a.j(), v0() ? (availableScrollBarHeight - i13) + getPaddingBottom() : i13 + getPaddingTop());
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public void setThumbInactiveColor(boolean z10) {
        q0(z10);
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f25804b = true;
        this.f25805c = new c();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r7.a.f33469t, 0, 0);
        try {
            this.f25804b = obtainStyledAttributes.getBoolean(r7.a.E, true);
            obtainStyledAttributes.recycle();
            this.f25803a = new FastScroller(context, this, attributeSet);
            this.f25810h = new b();
            this.f25809g = new SparseIntArray();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
