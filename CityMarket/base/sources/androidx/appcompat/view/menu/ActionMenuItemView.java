package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.ActionMenuView;
import p253q.D;
import p253q.M;
import p253q.f0;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends D implements k.a, View.OnClickListener, ActionMenuView.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h f11017h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f11018i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f11019j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f.b f11020k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public a f11021l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public b f11022m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11023n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11024o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11025p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f11026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f11027r;

    public class a extends M {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // p253q.M
        public final p237p.f b() {
            b bVar = ActionMenuItemView.this.f11022m;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // p253q.M
        public final boolean c() {
            p237p.f fVarB;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            f.b bVar = actionMenuItemView.f11020k;
            return bVar != null && bVar.a(actionMenuItemView.f11017h) && (fVarB = b()) != null && fVarB.a();
        }
    }

    public static abstract class b {
        public abstract p237p.d a();
    }

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f11023n = h();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p142j.a.f30489c, i10, 0);
        this.f11025p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f11027r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f11026q = -1;
        setSaveEnabled(false);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public final boolean b() {
        return !TextUtils.isEmpty(getText()) && this.f11017h.getIcon() == null;
    }

    @Override // androidx.appcompat.view.menu.k.a
    public final void d(h hVar) {
        this.f11017h = hVar;
        setIcon(hVar.getIcon());
        setTitle(hVar.getTitleCondensed());
        setId(hVar.f11139a);
        setVisibility(hVar.isVisible() ? 0 : 8);
        setEnabled(hVar.isEnabled());
        if (hVar.hasSubMenu() && this.f11021l == null) {
            this.f11021l = new a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.k.a
    public h getItemData() {
        return this.f11017h;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        return i10 >= 480 || (i10 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    public final void i() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f11018i);
        if (this.f11019j != null && ((this.f11017h.f11163y & 4) != 4 || (!this.f11023n && !this.f11024o))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f11018i : null);
        CharSequence charSequence = this.f11017h.f11155q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z12 ? null : this.f11017h.f11143e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f11017h.f11156r;
        if (TextUtils.isEmpty(charSequence2)) {
            f0.a(this, z12 ? null : this.f11017h.f11143e);
        } else {
            f0.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        f.b bVar = this.f11020k;
        if (bVar != null) {
            bVar.a(this.f11017h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f11023n = h();
        i();
    }

    @Override // p253q.D, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i12 = this.f11026q) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i13 = this.f11025p;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i13) : i13;
        if (mode != 1073741824 && i13 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i11);
        }
        if (!zIsEmpty || this.f11019j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f11019j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.f11017h.hasSubMenu() && (aVar = this.f11021l) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f11024o != z10) {
            this.f11024o = z10;
            h hVar = this.f11017h;
            if (hVar != null) {
                f fVar = hVar.f11152n;
                fVar.f11119k = true;
                fVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f11019j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f11027r;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        i();
    }

    public void setItemInvoker(f.b bVar) {
        this.f11020k = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f11026q = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f11022m = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f11018i = charSequence;
        i();
    }
}
