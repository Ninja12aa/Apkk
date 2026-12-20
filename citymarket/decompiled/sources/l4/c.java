package l4;

import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.f0;
import androidx.viewpager.widget.b;
import i2.t;

/* loaded from: classes.dex */
public abstract class c extends HorizontalScrollView {

    /* renamed from: a, reason: collision with root package name */
    private int f30516a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f30517b;

    /* renamed from: c, reason: collision with root package name */
    private androidx.viewpager.widget.b f30518c;

    /* renamed from: d, reason: collision with root package name */
    private b.j f30519d;

    /* renamed from: e, reason: collision with root package name */
    private final l4.d f30520e;

    private class b implements b.j {

        /* renamed from: a, reason: collision with root package name */
        private int f30521a;

        private b() {
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrollStateChanged(int i10) {
            this.f30521a = i10;
            if (c.this.f30519d != null) {
                c.this.f30519d.onPageScrollStateChanged(i10);
            }
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageScrolled(int i10, float f10, int i11) {
            int childCount = c.this.f30520e.getChildCount();
            if (childCount == 0 || i10 < 0 || i10 >= childCount) {
                return;
            }
            c.this.f30520e.b(i10, f10);
            c.this.k(i10, c.this.f30520e.getChildAt(i10) != null ? (int) (r0.getWidth() * f10) : 0);
            if (c.this.f30519d != null) {
                c.this.f30519d.onPageScrolled(i10, f10, i11);
            }
        }

        @Override // androidx.viewpager.widget.b.j
        public void onPageSelected(int i10) {
            if (this.f30521a == 0) {
                c.this.f30520e.b(i10, 0.0f);
                c.this.k(i10, 0);
            }
            if (c.this.f30519d != null) {
                c.this.f30519d.onPageSelected(i10);
            }
        }
    }

    /* renamed from: l4.c$c, reason: collision with other inner class name */
    private class ViewOnClickListenerC0255c implements View.OnClickListener {
        private ViewOnClickListenerC0255c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            for (int i10 = 0; i10 < c.this.f30520e.getChildCount(); i10++) {
                if (view == c.this.f30520e.getChildAt(i10)) {
                    c.this.f30518c.setCurrentItem(i10);
                    return;
                }
            }
        }
    }

    public interface d {
        int a(int i10);

        int b(int i10);
    }

    public c(Context context) {
        this(context, null);
    }

    private void e(TextView textView) {
        textView.setGravity(17);
        textView.setTextSize(2, 14.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setAllCaps(true);
    }

    private void j() {
        androidx.viewpager.widget.a adapter = this.f30518c.getAdapter();
        ViewOnClickListenerC0255c viewOnClickListenerC0255c = new ViewOnClickListenerC0255c();
        for (int i10 = 0; i10 < adapter.f(); i10++) {
            View i11 = i(adapter, i10);
            i11.setOnClickListener(viewOnClickListenerC0255c);
            this.f30520e.addView(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(int i10, int i11) {
        View childAt;
        int childCount = this.f30520e.getChildCount();
        if (childCount == 0 || i10 < 0 || i10 >= childCount || (childAt = this.f30520e.getChildAt(i10)) == null) {
            return;
        }
        int left = childAt.getLeft() + i11;
        if (i10 > 0 || i11 > 0) {
            left -= this.f30516a;
        }
        scrollTo(left, 0);
    }

    protected void f(LinearLayout linearLayout, TextView textView) {
        e(textView);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        int i10 = (int) (getResources().getDisplayMetrics().density * 12.0f);
        linearLayout.setPadding(i10, i10, i10, i10);
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
        linearLayout.setBackgroundResource(typedValue.resourceId);
        linearLayout.setGravity(17);
        if (this.f30517b) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        }
    }

    protected void g(l4.b bVar) {
        f(bVar, bVar.c());
    }

    protected LinearLayout h(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        TextView f0Var = new f0(context);
        f0Var.setId(t.f29097h0);
        linearLayout.addView(f0Var);
        f(linearLayout, f0Var);
        return linearLayout;
    }

    protected abstract View i(androidx.viewpager.widget.a aVar, int i10);

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.viewpager.widget.b bVar = this.f30518c;
        if (bVar != null) {
            k(bVar.getCurrentItem(), 0);
        }
    }

    public void setCustomTabColorizer(d dVar) {
        this.f30520e.d(dVar);
    }

    public void setDistributeEvenly(boolean z10) {
        this.f30517b = z10;
    }

    public void setDividerColors(int... iArr) {
        this.f30520e.e(iArr);
    }

    public void setOnPageChangeListener(b.j jVar) {
        this.f30519d = jVar;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        this.f30520e.f(iArr);
    }

    public void setViewPager(androidx.viewpager.widget.b bVar) {
        this.f30520e.removeAllViews();
        this.f30518c = bVar;
        if (bVar != null) {
            bVar.setOnPageChangeListener(new b());
            j();
        }
    }

    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public c(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setHorizontalScrollBarEnabled(false);
        setFillViewport(true);
        this.f30516a = (int) (getResources().getDisplayMetrics().density * 24.0f);
        l4.d dVar = new l4.d(context);
        this.f30520e = dVar;
        addView(dVar, -1, -2);
    }
}
