package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import p253q.C3172q;
import p253q.C3180z;
import p253q.D;
import p253q.W;
import p253q.d0;
import p253q.f0;

/* JADX INFO: compiled from: ScrollingTabContainerView.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public W f11503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.appcompat.widget.b f11504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C3180z f11505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11506d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11507e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11509g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11510h;

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    public class a extends BaseAdapter {
        public a() {
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return c.this.f11504b.getChildCount();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i10) {
            return ((b) c.this.f11504b.getChildAt(i10)).f11512a;
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public final View getView(int i10, View view, ViewGroup viewGroup) {
            if (view != null) {
                b bVar = (b) view;
                bVar.f11512a = (k.a.c) getItem(i10);
                bVar.a();
                return view;
            }
            k.a.c cVar = (k.a.c) getItem(i10);
            c cVar2 = c.this;
            cVar2.getClass();
            b bVar2 = cVar2.new b(cVar2.getContext(), cVar, true);
            bVar2.setBackgroundDrawable(null);
            bVar2.setLayoutParams(new AbsListView.LayoutParams(-1, cVar2.f11509g));
            return bVar2;
        }
    }

    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    public class b extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public k.a.c f11512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public D f11513b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C3172q f11514c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public View f11515d;

        public b(Context context, k.a.c cVar, boolean z10) {
            super(context, null, R.attr.actionBarTabStyle);
            int[] iArr = {android.R.attr.background};
            this.f11512a = cVar;
            d0 d0VarG = d0.g(context, null, iArr, R.attr.actionBarTabStyle, 0);
            if (d0VarG.f34760b.hasValue(0)) {
                setBackgroundDrawable(d0VarG.b(0));
            }
            d0VarG.h();
            if (z10) {
                setGravity(8388627);
            }
            a();
        }

        public final void a() {
            k.a.c cVar = this.f11512a;
            View viewB = cVar.b();
            if (viewB != null) {
                ViewParent parent = viewB.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewB);
                    }
                    addView(viewB);
                }
                this.f11515d = viewB;
                D d10 = this.f11513b;
                if (d10 != null) {
                    d10.setVisibility(8);
                }
                C3172q c3172q = this.f11514c;
                if (c3172q != null) {
                    c3172q.setVisibility(8);
                    this.f11514c.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f11515d;
            if (view != null) {
                removeView(view);
                this.f11515d = null;
            }
            Drawable drawableC = cVar.c();
            CharSequence charSequenceD = cVar.d();
            if (drawableC != null) {
                if (this.f11514c == null) {
                    C3172q c3172q2 = new C3172q(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    c3172q2.setLayoutParams(layoutParams);
                    addView(c3172q2, 0);
                    this.f11514c = c3172q2;
                }
                this.f11514c.setImageDrawable(drawableC);
                this.f11514c.setVisibility(0);
            } else {
                C3172q c3172q3 = this.f11514c;
                if (c3172q3 != null) {
                    c3172q3.setVisibility(8);
                    this.f11514c.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceD);
            if (zIsEmpty) {
                D d11 = this.f11513b;
                if (d11 != null) {
                    d11.setVisibility(8);
                    this.f11513b.setText((CharSequence) null);
                }
            } else {
                if (this.f11513b == null) {
                    D d12 = new D(getContext(), null, R.attr.actionBarTabTextStyle);
                    d12.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    d12.setLayoutParams(layoutParams2);
                    addView(d12);
                    this.f11513b = d12;
                }
                this.f11513b.setText(charSequenceD);
                this.f11513b.setVisibility(0);
            }
            C3172q c3172q4 = this.f11514c;
            if (c3172q4 != null) {
                c3172q4.setContentDescription(cVar.a());
            }
            f0.a(this, zIsEmpty ? cVar.a() : null);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            c cVar = c.this;
            if (cVar.f11507e > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = cVar.f11507e;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public final void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ScrollingTabContainerView.java */
    public class C0158c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f11517a = false;

        public C0158c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f11517a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f11517a) {
                return;
            }
            c cVar = c.this;
            cVar.getClass();
            cVar.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            c.this.setVisibility(0);
            this.f11517a = false;
        }
    }

    static {
        new DecelerateInterpolator();
    }

    public c(@NonNull Context context) {
        super(context);
        new C0158c();
        setHorizontalScrollBarEnabled(false);
        p221o.a aVarA = p221o.a.a(context);
        setContentHeight(aVarA.c());
        this.f11508f = aVarA.f33758a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
        androidx.appcompat.widget.b bVar = new androidx.appcompat.widget.b(getContext(), null, R.attr.actionBarTabBarStyle);
        bVar.setMeasureWithLargestChildEnabled(true);
        bVar.setGravity(17);
        bVar.setLayoutParams(new androidx.appcompat.widget.b.a(-2, -1));
        this.f11504b = bVar;
        addView(bVar, new ViewGroup.LayoutParams(-2, -1));
    }

    public final void a() {
        C3180z c3180z = this.f11505c;
        if (c3180z != null && c3180z.getParent() == this) {
            removeView(this.f11505c);
            addView(this.f11504b, new ViewGroup.LayoutParams(-2, -1));
            setTabSelected(this.f11505c.getSelectedItemPosition());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        W w10 = this.f11503a;
        if (w10 != null) {
            post(w10);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        p221o.a aVarA = p221o.a.a(getContext());
        setContentHeight(aVarA.c());
        this.f11508f = aVarA.f33758a.getResources().getDimensionPixelSize(R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        W w10 = this.f11503a;
        if (w10 != null) {
            removeCallbacks(w10);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i10, long j10) {
        ((b) view).f11512a.e();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        androidx.appcompat.widget.b bVar = this.f11504b;
        int childCount = bVar.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f11507e = -1;
        } else {
            if (childCount > 2) {
                this.f11507e = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.f11507e = View.MeasureSpec.getSize(i10) / 2;
            }
            this.f11507e = Math.min(this.f11507e, this.f11508f);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f11509g, 1073741824);
        if (z10 || !this.f11506d) {
            a();
        } else {
            bVar.measure(0, iMakeMeasureSpec);
            if (bVar.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                C3180z c3180z = this.f11505c;
                if (c3180z == null || c3180z.getParent() != this) {
                    if (this.f11505c == null) {
                        C3180z c3180z2 = new C3180z(getContext(), null, R.attr.actionDropDownStyle);
                        c3180z2.setLayoutParams(new androidx.appcompat.widget.b.a(-2, -1));
                        c3180z2.setOnItemSelectedListener(this);
                        this.f11505c = c3180z2;
                    }
                    removeView(bVar);
                    addView(this.f11505c, new ViewGroup.LayoutParams(-2, -1));
                    if (this.f11505c.getAdapter() == null) {
                        this.f11505c.setAdapter((SpinnerAdapter) new a());
                    }
                    Runnable runnable = this.f11503a;
                    if (runnable != null) {
                        removeCallbacks(runnable);
                        this.f11503a = null;
                    }
                    this.f11505c.setSelection(this.f11510h);
                }
            } else {
                a();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f11510h);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }

    public void setAllowCollapse(boolean z10) {
        this.f11506d = z10;
    }

    public void setContentHeight(int i10) {
        this.f11509g = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.f11510h = i10;
        androidx.appcompat.widget.b bVar = this.f11504b;
        int childCount = bVar.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = bVar.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                View childAt2 = bVar.getChildAt(i10);
                Runnable runnable = this.f11503a;
                if (runnable != null) {
                    removeCallbacks(runnable);
                }
                W w10 = new W(this, childAt2);
                this.f11503a = w10;
                post(w10);
            }
            i11++;
        }
        C3180z c3180z = this.f11505c;
        if (c3180z == null || i10 < 0) {
            return;
        }
        c3180z.setSelection(i10);
    }
}
