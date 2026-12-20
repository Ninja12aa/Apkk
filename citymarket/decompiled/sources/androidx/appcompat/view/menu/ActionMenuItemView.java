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
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.o1;
import androidx.appcompat.widget.u0;
import com.google.common.primitives.Ints;

/* loaded from: classes.dex */
public class ActionMenuItemView extends f0 implements n.a, View.OnClickListener, ActionMenuView.a {

    /* renamed from: a, reason: collision with root package name */
    i f1282a;

    /* renamed from: b, reason: collision with root package name */
    private CharSequence f1283b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f1284c;

    /* renamed from: d, reason: collision with root package name */
    g.b f1285d;

    /* renamed from: e, reason: collision with root package name */
    private u0 f1286e;

    /* renamed from: f, reason: collision with root package name */
    b f1287f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1288g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1289h;

    /* renamed from: i, reason: collision with root package name */
    private int f1290i;

    /* renamed from: j, reason: collision with root package name */
    private int f1291j;

    /* renamed from: k, reason: collision with root package name */
    private int f1292k;

    private class a extends u0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.u0
        public p b() {
            b bVar = ActionMenuItemView.this.f1287f;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.u0
        protected boolean c() {
            p b10;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            g.b bVar = actionMenuItemView.f1285d;
            return bVar != null && bVar.f(actionMenuItemView.f1282a) && (b10 = b()) != null && b10.a();
        }
    }

    public static abstract class b {
        public abstract p a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean s() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        return i10 >= 480 || (i10 >= 640 && configuration.screenHeightDp >= 480) || configuration.orientation == 2;
    }

    private void y() {
        boolean z10 = true;
        boolean z11 = !TextUtils.isEmpty(this.f1283b);
        if (this.f1284c != null && (!this.f1282a.B() || (!this.f1288g && !this.f1289h))) {
            z10 = false;
        }
        boolean z12 = z11 & z10;
        setText(z12 ? this.f1283b : null);
        CharSequence contentDescription = this.f1282a.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            contentDescription = z12 ? null : this.f1282a.getTitle();
        }
        setContentDescription(contentDescription);
        CharSequence tooltipText = this.f1282a.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            o1.a(this, z12 ? null : this.f1282a.getTitle());
        } else {
            o1.a(this, tooltipText);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.f1282a;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void initialize(i iVar, int i10) {
        this.f1282a = iVar;
        setIcon(iVar.getIcon());
        setTitle(iVar.i(this));
        setId(iVar.getItemId());
        setVisibility(iVar.isVisible() ? 0 : 8);
        setEnabled(iVar.isEnabled());
        if (iVar.hasSubMenu() && this.f1286e == null) {
            this.f1286e = new a();
        }
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean k() {
        return r();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.a
    public boolean m() {
        return r() && this.f1282a.getIcon() == null;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        g.b bVar = this.f1285d;
        if (bVar != null) {
            bVar.f(this.f1282a);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1288g = s();
        y();
    }

    @Override // androidx.appcompat.widget.f0, android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        boolean r10 = r();
        if (r10 && (i12 = this.f1291j) >= 0) {
            super.setPadding(i12, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int min = mode == Integer.MIN_VALUE ? Math.min(size, this.f1290i) : this.f1290i;
        if (mode != 1073741824 && this.f1290i > 0 && measuredWidth < min) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, Ints.MAX_POWER_OF_TWO), i11);
        }
        if (r10 || this.f1284c == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f1284c.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        u0 u0Var;
        if (this.f1282a.hasSubMenu() && (u0Var = this.f1286e) != null && u0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public boolean prefersCondensedTitle() {
        return true;
    }

    public boolean r() {
        return !TextUtils.isEmpty(getText());
    }

    public void setCheckable(boolean z10) {
    }

    public void setChecked(boolean z10) {
    }

    public void setExpandedFormat(boolean z10) {
        if (this.f1289h != z10) {
            this.f1289h = z10;
            i iVar = this.f1282a;
            if (iVar != null) {
                iVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f1284c = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f1292k;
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
        y();
    }

    public void setItemInvoker(g.b bVar) {
        this.f1285d = bVar;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        this.f1291j = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f1287f = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f1283b = charSequence;
        y();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Resources resources = context.getResources();
        this.f1288g = s();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.j.f27707v, i10, 0);
        this.f1290i = obtainStyledAttributes.getDimensionPixelSize(f.j.f27712w, 0);
        obtainStyledAttributes.recycle();
        this.f1292k = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f1291j = -1;
        setSaveEnabled(false);
    }
}
