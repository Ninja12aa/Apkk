package androidx.appcompat.view.menu;

import Y2.P;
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
import i.AbstractC1449a;
import m.AbstractC1563b;
import m.InterfaceC1569h;
import m.InterfaceC1577p;
import m.MenuC1570i;
import m.MenuItemC1571j;
import m.ViewOnTouchListenerC1562a;
import n.C1583A;
import n.InterfaceC1606j;

/* loaded from: classes.dex */
public class ActionMenuItemView extends C1583A implements InterfaceC1577p, View.OnClickListener, InterfaceC1606j {

    /* renamed from: c0, reason: collision with root package name */
    public MenuItemC1571j f5326c0;

    /* renamed from: d0, reason: collision with root package name */
    public CharSequence f5327d0;

    /* renamed from: e0, reason: collision with root package name */
    public Drawable f5328e0;

    /* renamed from: f0, reason: collision with root package name */
    public InterfaceC1569h f5329f0;

    /* renamed from: g0, reason: collision with root package name */
    public ViewOnTouchListenerC1562a f5330g0;

    /* renamed from: h0, reason: collision with root package name */
    public AbstractC1563b f5331h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f5332i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5333j0;

    /* renamed from: k0, reason: collision with root package name */
    public final int f5334k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f5335l0;
    public final int m0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f5332i0 = h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1449a.f9960c, 0, 0);
        this.f5334k0 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.m0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f5335l0 = -1;
        setSaveEnabled(false);
    }

    @Override // m.InterfaceC1577p
    public final void a(MenuItemC1571j menuItemC1571j) {
        this.f5326c0 = menuItemC1571j;
        setIcon(menuItemC1571j.getIcon());
        setTitle(menuItemC1571j.getTitleCondensed());
        setId(menuItemC1571j.f10805a);
        setVisibility(menuItemC1571j.isVisible() ? 0 : 8);
        setEnabled(menuItemC1571j.isEnabled());
        if (menuItemC1571j.hasSubMenu() && this.f5330g0 == null) {
            this.f5330g0 = new ViewOnTouchListenerC1562a(this);
        }
    }

    @Override // n.InterfaceC1606j
    public final boolean b() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // n.InterfaceC1606j
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.f5326c0.getIcon() == null;
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // m.InterfaceC1577p
    public MenuItemC1571j getItemData() {
        return this.f5326c0;
    }

    public final boolean h() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i5 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (i5 < 480) {
            return (i5 >= 640 && i6 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void i() {
        boolean z2 = true;
        boolean z6 = !TextUtils.isEmpty(this.f5327d0);
        if (this.f5328e0 != null && ((this.f5326c0.f10828y & 4) != 4 || (!this.f5332i0 && !this.f5333j0))) {
            z2 = false;
        }
        boolean z7 = z6 & z2;
        setText(z7 ? this.f5327d0 : null);
        CharSequence charSequence = this.f5326c0.f10820q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z7 ? null : this.f5326c0.f10809e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f5326c0.f10821r;
        if (TextUtils.isEmpty(charSequence2)) {
            P.a(this, z7 ? null : this.f5326c0.f10809e);
        } else {
            P.a(this, charSequence2);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC1569h interfaceC1569h = this.f5329f0;
        if (interfaceC1569h != null) {
            interfaceC1569h.a(this.f5326c0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f5332i0 = h();
        i();
    }

    @Override // n.C1583A, android.widget.TextView, android.view.View
    public final void onMeasure(int i5, int i6) {
        int i7;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i7 = this.f5335l0) >= 0) {
            super.setPadding(i7, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i5, i6);
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        int measuredWidth = getMeasuredWidth();
        int i8 = this.f5334k0;
        int min = mode == Integer.MIN_VALUE ? Math.min(size, i8) : i8;
        if (mode != 1073741824 && i8 > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), i6);
        }
        if (!isEmpty || this.f5328e0 == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f5328e0.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC1562a viewOnTouchListenerC1562a;
        if (this.f5326c0.hasSubMenu() && (viewOnTouchListenerC1562a = this.f5330g0) != null && viewOnTouchListenerC1562a.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z2) {
    }

    public void setChecked(boolean z2) {
    }

    public void setExpandedFormat(boolean z2) {
        if (this.f5333j0 != z2) {
            this.f5333j0 = z2;
            MenuItemC1571j menuItemC1571j = this.f5326c0;
            if (menuItemC1571j != null) {
                MenuC1570i menuC1570i = menuItemC1571j.f10817n;
                menuC1570i.f10793k = true;
                menuC1570i.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f5328e0 = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i5 = this.m0;
            if (intrinsicWidth > i5) {
                intrinsicHeight = (int) (intrinsicHeight * (i5 / intrinsicWidth));
                intrinsicWidth = i5;
            }
            if (intrinsicHeight > i5) {
                intrinsicWidth = (int) (intrinsicWidth * (i5 / intrinsicHeight));
            } else {
                i5 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i5);
        }
        setCompoundDrawables(drawable, null, null, null);
        i();
    }

    public void setItemInvoker(InterfaceC1569h interfaceC1569h) {
        this.f5329f0 = interfaceC1569h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i5, int i6, int i7, int i8) {
        this.f5335l0 = i5;
        super.setPadding(i5, i6, i7, i8);
    }

    public void setPopupCallback(AbstractC1563b abstractC1563b) {
        this.f5331h0 = abstractC1563b;
    }

    public void setTitle(CharSequence charSequence) {
        this.f5327d0 = charSequence;
        i();
    }
}
