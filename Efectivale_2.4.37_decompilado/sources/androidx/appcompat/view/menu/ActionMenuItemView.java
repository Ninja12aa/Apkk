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
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.u0;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@RestrictTo
/* loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements MenuView.ItemView, View.OnClickListener, ActionMenuView.ActionMenuChildView {

    /* renamed from: k, reason: collision with root package name */
    g f912k;

    /* renamed from: l, reason: collision with root package name */
    private CharSequence f913l;

    /* renamed from: m, reason: collision with root package name */
    private Drawable f914m;

    /* renamed from: n, reason: collision with root package name */
    MenuBuilder.ItemInvoker f915n;

    /* renamed from: o, reason: collision with root package name */
    private e0 f916o;

    /* renamed from: p, reason: collision with root package name */
    b f917p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f918q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f919r;

    /* renamed from: s, reason: collision with root package name */
    private int f920s;

    /* renamed from: t, reason: collision with root package name */
    private int f921t;

    /* renamed from: u, reason: collision with root package name */
    private int f922u;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class a extends e0 {
        public a() {
            super(ActionMenuItemView.this);
        }

        @Override // androidx.appcompat.widget.e0
        public ShowableListMenu b() {
            b bVar = ActionMenuItemView.this.f917p;
            if (bVar != null) {
                return bVar.a();
            }
            return null;
        }

        @Override // androidx.appcompat.widget.e0
        protected boolean c() {
            ShowableListMenu b7;
            ActionMenuItemView actionMenuItemView = ActionMenuItemView.this;
            MenuBuilder.ItemInvoker itemInvoker = actionMenuItemView.f915n;
            if (itemInvoker == null || !itemInvoker.a(actionMenuItemView.f912k) || (b7 = b()) == null || !b7.a()) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class b {
        public abstract ShowableListMenu a();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private boolean s() {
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

    private void t() {
        CharSequence charSequence;
        CharSequence title;
        boolean z6 = true;
        boolean z7 = !TextUtils.isEmpty(this.f913l);
        if (this.f914m != null && (!this.f912k.B() || (!this.f918q && !this.f919r))) {
            z6 = false;
        }
        boolean z8 = z7 & z6;
        CharSequence charSequence2 = null;
        if (z8) {
            charSequence = this.f913l;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence contentDescription = this.f912k.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            if (z8) {
                title = null;
            } else {
                title = this.f912k.getTitle();
            }
            setContentDescription(title);
        } else {
            setContentDescription(contentDescription);
        }
        CharSequence tooltipText = this.f912k.getTooltipText();
        if (TextUtils.isEmpty(tooltipText)) {
            if (!z8) {
                charSequence2 = this.f912k.getTitle();
            }
            u0.a(this, charSequence2);
            return;
        }
        u0.a(this, tooltipText);
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public boolean a() {
        return r();
    }

    @Override // androidx.appcompat.widget.ActionMenuView.ActionMenuChildView
    public boolean b() {
        if (r() && this.f912k.getIcon() == null) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public boolean c() {
        return true;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public void d(g gVar, int i6) {
        int i7;
        this.f912k = gVar;
        setIcon(gVar.getIcon());
        setTitle(gVar.i(this));
        setId(gVar.getItemId());
        if (gVar.isVisible()) {
            i7 = 0;
        } else {
            i7 = 8;
        }
        setVisibility(i7);
        setEnabled(gVar.isEnabled());
        if (gVar.hasSubMenu() && this.f916o == null) {
            this.f916o = new a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public g getItemData() {
        return this.f912k;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MenuBuilder.ItemInvoker itemInvoker = this.f915n;
        if (itemInvoker != null) {
            itemInvoker.a(this.f912k);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f918q = s();
        t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int i6, int i7) {
        int i8;
        int i9;
        boolean r6 = r();
        if (r6 && (i9 = this.f921t) >= 0) {
            super.setPadding(i9, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i6, i7);
        int mode = View.MeasureSpec.getMode(i6);
        int size = View.MeasureSpec.getSize(i6);
        int measuredWidth = getMeasuredWidth();
        if (mode == Integer.MIN_VALUE) {
            i8 = Math.min(size, this.f920s);
        } else {
            i8 = this.f920s;
        }
        if (mode != 1073741824 && this.f920s > 0 && measuredWidth < i8) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i8, 1073741824), i7);
        }
        if (!r6 && this.f914m != null) {
            super.setPadding((getMeasuredWidth() - this.f914m.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        e0 e0Var;
        if (this.f912k.hasSubMenu() && (e0Var = this.f916o) != null && e0Var.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public boolean r() {
        return !TextUtils.isEmpty(getText());
    }

    public void setExpandedFormat(boolean z6) {
        if (this.f919r != z6) {
            this.f919r = z6;
            g gVar = this.f912k;
            if (gVar != null) {
                gVar.c();
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f914m = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i6 = this.f922u;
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
        t();
    }

    public void setItemInvoker(MenuBuilder.ItemInvoker itemInvoker) {
        this.f915n = itemInvoker;
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int i6, int i7, int i8, int i9) {
        this.f921t = i6;
        super.setPadding(i6, i7, i8, i9);
    }

    public void setPopupCallback(b bVar) {
        this.f917p = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f913l = charSequence;
        t();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        Resources resources = context.getResources();
        this.f918q = s();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.j.f5665v, i6, 0);
        this.f920s = obtainStyledAttributes.getDimensionPixelSize(c.j.f5670w, 0);
        obtainStyledAttributes.recycle();
        this.f922u = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f921t = -1;
        setSaveEnabled(false);
    }

    public void setCheckable(boolean z6) {
    }

    public void setChecked(boolean z6) {
    }
}
