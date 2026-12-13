package androidx.appcompat.view.menu;

import D3.c;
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
import j.AbstractC0847a;
import p.AbstractC1051c;
import p.C1050b;
import p.k;
import p.l;
import p.n;
import p.y;
import q.InterfaceC1122l;
import q.Z;

/* loaded from: classes.dex */
public class ActionMenuItemView extends Z implements y, View.OnClickListener, InterfaceC1122l {

    /* renamed from: A, reason: collision with root package name */
    public boolean f8552A;

    /* renamed from: B, reason: collision with root package name */
    public boolean f8553B;

    /* renamed from: C, reason: collision with root package name */
    public final int f8554C;

    /* renamed from: D, reason: collision with root package name */
    public int f8555D;

    /* renamed from: E, reason: collision with root package name */
    public final int f8556E;

    /* renamed from: u, reason: collision with root package name */
    public n f8557u;

    /* renamed from: v, reason: collision with root package name */
    public CharSequence f8558v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f8559w;

    /* renamed from: x, reason: collision with root package name */
    public k f8560x;

    /* renamed from: y, reason: collision with root package name */
    public C1050b f8561y;

    /* renamed from: z, reason: collision with root package name */
    public AbstractC1051c f8562z;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f8552A = h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0847a.f13278c, 0, 0);
        this.f8554C = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f8556E = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f8555D = -1;
        setSaveEnabled(false);
    }

    @Override // q.InterfaceC1122l
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // p.y
    public final void b(n nVar) {
        this.f8557u = nVar;
        setIcon(nVar.getIcon());
        setTitle(nVar.getTitleCondensed());
        setId(nVar.f14856a);
        setVisibility(nVar.isVisible() ? 0 : 8);
        setEnabled(nVar.isEnabled());
        if (nVar.hasSubMenu() && this.f8561y == null) {
            this.f8561y = new C1050b(this);
        }
    }

    @Override // q.InterfaceC1122l
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.f8557u.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // p.y
    public n getItemData() {
        return this.f8557u;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i9 = configuration.screenWidthDp;
        int i10 = configuration.screenHeightDp;
        if (i9 < 480) {
            return (i9 >= 640 && i10 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void i() {
        boolean z8 = true;
        boolean z9 = !TextUtils.isEmpty(this.f8558v);
        if (this.f8559w != null && ((this.f8557u.f14852L & 4) != 4 || (!this.f8552A && !this.f8553B))) {
            z8 = false;
        }
        boolean z10 = z9 & z8;
        setText(z10 ? this.f8558v : null);
        CharSequence charSequence = this.f8557u.f14844D;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z10 ? null : this.f8557u.f14860e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f8557u.f14845E;
        if (TextUtils.isEmpty(charSequence2)) {
            c.V(this, z10 ? null : this.f8557u.f14860e);
        } else {
            c.V(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k kVar = this.f8560x;
        if (kVar != null) {
            kVar.c(this.f8557u);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f8552A = h();
        i();
    }

    @Override // q.Z, android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int i11;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i11 = this.f8555D) >= 0) {
            super.setPadding(i11, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i9);
        int measuredWidth = getMeasuredWidth();
        int i12 = this.f8554C;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i12) : i12;
        if (mode != 1073741824 && i12 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i10);
        }
        if (!isEmpty || this.f8559w == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f8559w.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1050b c1050b;
        if (this.f8557u.hasSubMenu() && (c1050b = this.f8561y) != null && c1050b.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z8) {
    }

    public void setChecked(boolean z8) {
    }

    public void setExpandedFormat(boolean z8) {
        if (this.f8553B != z8) {
            this.f8553B = z8;
            n nVar = this.f8557u;
            if (nVar != null) {
                l lVar = nVar.f14841A;
                lVar.f14835x = true;
                lVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f8559w = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i9 = this.f8556E;
            if (intrinsicWidth > i9) {
                intrinsicHeight = (int) (intrinsicHeight * (i9 / intrinsicWidth));
                intrinsicWidth = i9;
            }
            if (intrinsicHeight > i9) {
                intrinsicWidth = (int) (intrinsicWidth * (i9 / intrinsicHeight));
            } else {
                i9 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i9);
        }
        setCompoundDrawables(drawable, null, null, null);
        i();
    }

    public void setItemInvoker(k kVar) {
        this.f8560x = kVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i9, int i10, int i11, int i12) {
        this.f8555D = i9;
        super.setPadding(i9, i10, i11, i12);
    }

    public void setPopupCallback(AbstractC1051c abstractC1051c) {
        this.f8562z = abstractC1051c;
    }

    public void setTitle(CharSequence charSequence) {
        this.f8558v = charSequence;
        i();
    }
}
