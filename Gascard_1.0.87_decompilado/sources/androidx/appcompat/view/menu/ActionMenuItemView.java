package androidx.appcompat.view.menu;

import O2.AbstractC0262k7;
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
import i.AbstractC1040a;
import m.ViewOnTouchListenerC1391a;
import m.b;
import m.g;
import m.h;
import m.i;
import m.o;
import n.C1407A;
import n.InterfaceC1429k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class ActionMenuItemView extends C1407A implements o, View.OnClickListener, InterfaceC1429k {

    /* renamed from: d0, reason: collision with root package name */
    public i f5557d0;

    /* renamed from: e0, reason: collision with root package name */
    public CharSequence f5558e0;

    /* renamed from: f0, reason: collision with root package name */
    public Drawable f5559f0;

    /* renamed from: g0, reason: collision with root package name */
    public g f5560g0;
    public ViewOnTouchListenerC1391a h0;

    /* renamed from: i0, reason: collision with root package name */
    public b f5561i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5562j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f5563k0;

    /* renamed from: l0, reason: collision with root package name */
    public final int f5564l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f5565m0;

    /* renamed from: n0, reason: collision with root package name */
    public final int f5566n0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f5562j0 = g();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1040a.f7684c, 0, 0);
        this.f5564l0 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f5566n0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f5565m0 = -1;
        setSaveEnabled(false);
    }

    @Override // m.o
    public final void a(i iVar) {
        int i6;
        this.f5557d0 = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitleCondensed());
        setId(iVar.f11645a);
        if (iVar.isVisible()) {
            i6 = 0;
        } else {
            i6 = 8;
        }
        setVisibility(i6);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.h0 == null) {
            this.h0 = new ViewOnTouchListenerC1391a(this);
        }
    }

    @Override // n.InterfaceC1429k
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // n.InterfaceC1429k
    public final boolean c() {
        if (!TextUtils.isEmpty(getText()) && this.f5557d0.getIcon() == null) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i6 = configuration.screenWidthDp;
        int i7 = configuration.screenHeightDp;
        if (i6 < 480) {
            if ((i6 < 640 || i7 < 480) && configuration.orientation != 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // m.o
    public i getItemData() {
        return this.f5557d0;
    }

    public final void h() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z3 = true;
        boolean z4 = !TextUtils.isEmpty(this.f5558e0);
        if (this.f5559f0 != null && ((this.f5557d0.f11668y & 4) != 4 || (!this.f5562j0 && !this.f5563k0))) {
            z3 = false;
        }
        boolean z6 = z4 & z3;
        CharSequence charSequence3 = null;
        if (z6) {
            charSequence = this.f5558e0;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.f5557d0.f11660q;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z6) {
                charSequence2 = null;
            } else {
                charSequence2 = this.f5557d0.f11649e;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.f5557d0.f11661r;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z6) {
                charSequence3 = this.f5557d0.f11649e;
            }
            AbstractC0262k7.a(this, charSequence3);
            return;
        }
        AbstractC0262k7.a(this, charSequence5);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g gVar = this.f5560g0;
        if (gVar != null) {
            gVar.a(this.f5557d0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5562j0 = g();
        h();
    }

    @Override // n.C1407A, android.widget.TextView, android.view.View
    public final void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i9 = this.f5565m0) >= 0) {
            super.setPadding(i9, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        int i10 = this.f5564l0;
        if (mode == Integer.MIN_VALUE) {
            i8 = Math.min(size, i10);
        } else {
            i8 = i10;
        }
        if (mode != 1073741824 && i10 > 0 && measuredWidth < i8) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
        }
        if (isEmpty && this.f5559f0 != null) {
            super.setPadding((getMeasuredWidth() - this.f5559f0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC1391a viewOnTouchListenerC1391a;
        if (this.f5557d0.hasSubMenu() && (viewOnTouchListenerC1391a = this.h0) != null && viewOnTouchListenerC1391a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f5563k0 != z3) {
            this.f5563k0 = z3;
            i iVar = this.f5557d0;
            if (iVar != null) {
                h hVar = iVar.f11657n;
                hVar.f11633k = true;
                hVar.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5559f0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f5566n0;
            if (intrinsicWidth > i6) {
                intrinsicHeight = (int) (intrinsicHeight * (i6 / intrinsicWidth));
                intrinsicWidth = i6;
            }
            if (intrinsicHeight > i6) {
                intrinsicWidth = (int) (intrinsicWidth * (i6 / intrinsicHeight));
            } else {
                i6 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i6);
        }
        setCompoundDrawables(drawable, null, null, null);
        h();
    }

    public void setItemInvoker(g gVar) {
        this.f5560g0 = gVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i6, int i7, int i8, int i9) {
        this.f5565m0 = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(b bVar) {
        this.f5561i0 = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f5558e0 = charSequence;
        h();
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }
}
