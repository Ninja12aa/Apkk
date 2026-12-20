package p253q;

import E0.L;
import E0.V;
import E0.W;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.a;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: q.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbsActionBarView.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3156a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0439a f34730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f34731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f34732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f34733d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public V f34735f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34736g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f34737h;

    /* JADX INFO: renamed from: q.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbsActionBarView.java */
    public class C0439a implements W {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f34738a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f34739b;

        public C0439a() {
        }

        @Override // E0.W
        public final void a() {
            this.f34738a = true;
        }

        @Override // E0.W
        public final void b() {
            if (this.f34738a) {
                return;
            }
            AbstractC3156a abstractC3156a = AbstractC3156a.this;
            abstractC3156a.f34735f = null;
            AbstractC3156a.super.setVisibility(this.f34739b);
        }

        @Override // E0.W
        public final void c() {
            AbstractC3156a.super.setVisibility(0);
            this.f34738a = false;
        }
    }

    public AbstractC3156a(@NonNull Context context) {
        this(context, null);
    }

    public AbstractC3156a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AbstractC3156a(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f34730a = new C0439a();
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f34731b = context;
        } else {
            this.f34731b = new ContextThemeWrapper(context, typedValue.resourceId);
        }
    }

    public static int c(View view, int i10, int i11) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i10, Integer.MIN_VALUE), i11);
        return Math.max(0, i10 - view.getMeasuredWidth());
    }

    public static int d(View view, int i10, int i11, int i12, boolean z10) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i13 = ((i12 - measuredHeight) / 2) + i11;
        if (z10) {
            view.layout(i10 - measuredWidth, i13, i10, measuredHeight + i13);
        } else {
            view.layout(i10, i13, i10 + measuredWidth, measuredHeight + i13);
        }
        return z10 ? -measuredWidth : measuredWidth;
    }

    public final V e(int i10, long j10) {
        V v10 = this.f34735f;
        if (v10 != null) {
            v10.b();
        }
        C0439a c0439a = this.f34730a;
        if (i10 != 0) {
            V vA = L.a(this);
            vA.a(0.0f);
            vA.c(j10);
            AbstractC3156a.this.f34735f = vA;
            c0439a.f34739b = i10;
            vA.d(c0439a);
            return vA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        V vA2 = L.a(this);
        vA2.a(1.0f);
        vA2.c(j10);
        AbstractC3156a.this.f34735f = vA2;
        c0439a.f34739b = i10;
        vA2.d(c0439a);
        return vA2;
    }

    public int getAnimatedVisibility() {
        return this.f34735f != null ? this.f34730a.f34739b : getVisibility();
    }

    public int getContentHeight() {
        return this.f34734e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, p142j.a.f30487a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        a aVar = this.f34733d;
        if (aVar != null) {
            aVar.f11472p = p221o.a.a(aVar.f11049b).b();
            f fVar = aVar.f11050c;
            if (fVar != null) {
                fVar.p(true);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f34737h = false;
        }
        if (!this.f34737h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f34737h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f34737h = false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f34736g = false;
        }
        if (!this.f34736g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f34736g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f34736g = false;
        }
        return true;
    }

    public void setContentHeight(int i10) {
        this.f34734e = i10;
        requestLayout();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        if (i10 != getVisibility()) {
            V v10 = this.f34735f;
            if (v10 != null) {
                v10.b();
            }
            super.setVisibility(i10);
        }
    }
}
