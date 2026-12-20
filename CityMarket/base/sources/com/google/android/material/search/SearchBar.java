package com.google.android.material.search;

import B6.g;
import B6.i;
import B6.l;
import E0.L;
import E0.V;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.citymarket.nuevaapp.R;
import com.google.android.material.appbar.AppBarLayout;
import java.util.WeakHashMap;
import p308t6.s;
import p308t6.t;

/* JADX INFO: loaded from: classes.dex */
public class SearchBar extends Toolbar {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f20151m0 = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final TextView f20152U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final boolean f20153V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final boolean f20154W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final p403z6.b f20155a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Drawable f20156b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f20157c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final boolean f20158d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public View f20159e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Integer f20160f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Drawable f20161g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f20162h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f20163i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final g f20164j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final AccessibilityManager f20165k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final p277r7.a f20166l0;

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f20167g;

        public ScrollingViewBehavior() {
            this.f20167g = false;
        }

        public ScrollingViewBehavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f20167g = false;
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            super.h(coordinatorLayout, view, view2);
            if (!this.f20167g && (view2 instanceof AppBarLayout)) {
                this.f20167g = true;
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                appBarLayout.setBackgroundColor(0);
                appBarLayout.setTargetElevation(0.0f);
            }
            return false;
        }
    }

    public static class a extends M0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0229a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f20168c;

        /* JADX INFO: renamed from: com.google.android.material.search.SearchBar$a$a, reason: collision with other inner class name */
        public class C0229a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a(Parcel parcel) {
            this(parcel, null);
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f20168c = parcel.readString();
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // M0.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f20168c);
        }
    }

    public SearchBar(@NonNull Context context) {
        this(context, null);
    }

    public SearchBar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchBarStyle);
    }

    public SearchBar(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, R.style.Widget_Material3_SearchBar), attributeSet, i10);
        this.f20162h0 = -1;
        this.f20166l0 = new p277r7.a(this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
            }
        }
        Drawable drawableA = p175l.a.a(context2, getDefaultNavigationIconResource());
        this.f20156b0 = drawableA;
        this.f20155a0 = new p403z6.b();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10542F, i10, R.style.Widget_Material3_SearchBar, new int[0]);
        l lVarA = l.b(context2, attributeSet, i10, R.style.Widget_Material3_SearchBar).a();
        int color = typedArrayD.getColor(3, 0);
        float dimension = typedArrayD.getDimension(6, 0.0f);
        this.f20154W = typedArrayD.getBoolean(4, true);
        this.f20163i0 = typedArrayD.getBoolean(5, true);
        boolean z10 = typedArrayD.getBoolean(8, false);
        this.f20158d0 = typedArrayD.getBoolean(7, false);
        this.f20157c0 = typedArrayD.getBoolean(12, true);
        if (typedArrayD.hasValue(9)) {
            this.f20160f0 = Integer.valueOf(typedArrayD.getColor(9, -1));
        }
        int resourceId = typedArrayD.getResourceId(0, -1);
        String string = typedArrayD.getString(1);
        String string2 = typedArrayD.getString(2);
        float dimension2 = typedArrayD.getDimension(11, -1.0f);
        int color2 = typedArrayD.getColor(10, 0);
        typedArrayD.recycle();
        if (!z10) {
            setNavigationIcon(getNavigationIcon() != null ? getNavigationIcon() : drawableA);
            setNavigationIconDecorative(true);
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_bar, this);
        this.f20153V = true;
        TextView textView = (TextView) findViewById(R.id.open_search_bar_text_view);
        this.f20152U = textView;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        L.d.s(this, dimension);
        if (resourceId != -1) {
            textView.setTextAppearance(resourceId);
        }
        setText(string);
        setHint(string2);
        if (getNavigationIcon() == null) {
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMarginStart(getResources().getDimensionPixelSize(R.dimen.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        g gVar = new g(lVarA);
        this.f20164j0 = gVar;
        gVar.k(getContext());
        this.f20164j0.m(dimension);
        if (dimension2 >= 0.0f) {
            g gVar2 = this.f20164j0;
            gVar2.f370a.f403j = dimension2;
            gVar2.invalidateSelf();
            gVar2.t(ColorStateList.valueOf(color2));
        }
        int iA = p212n6.a.a(R.attr.colorControlHighlight, this);
        this.f20164j0.n(ColorStateList.valueOf(color));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iA);
        g gVar3 = this.f20164j0;
        setBackground(new RippleDrawable(colorStateListValueOf, gVar3, gVar3));
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f20165k0 = accessibilityManager;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new p403z6.a(this));
        }
    }

    private void setNavigationIconDecorative(boolean z10) {
        ImageButton imageButtonB = t.b(this);
        if (imageButtonB == null) {
            return;
        }
        imageButtonB.setClickable(!z10);
        imageButtonB.setFocusable(!z10);
        Drawable background = imageButtonB.getBackground();
        if (background != null) {
            this.f20161g0 = background;
        }
        imageButtonB.setBackgroundDrawable(z10 ? null : this.f20161g0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.f20153V && this.f20159e0 == null && !(view instanceof ActionMenuView)) {
            this.f20159e0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i10, layoutParams);
    }

    public View getCenterView() {
        return this.f20159e0;
    }

    public float getCompatElevation() {
        g gVar = this.f20164j0;
        if (gVar != null) {
            return gVar.f370a.f406m;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return L.d.i(this);
    }

    public float getCornerSize() {
        return this.f20164j0.i();
    }

    public int getDefaultMarginVerticalResource() {
        return R.dimen.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return R.drawable.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.f20152U.getHint();
    }

    public int getMenuResId() {
        return this.f20162h0;
    }

    public int getStrokeColor() {
        return this.f20164j0.f370a.f397d.getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.f20164j0.f370a.f403j;
    }

    @NonNull
    public CharSequence getText() {
        return this.f20152U.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f20152U;
    }

    @Override // androidx.appcompat.widget.Toolbar
    public final void l(int i10) {
        Menu menu = getMenu();
        boolean z10 = menu instanceof f;
        if (z10) {
            ((f) menu).w();
        }
        super.l(i10);
        this.f20162h0 = i10;
        if (z10) {
            ((f) menu).v();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        i.b(this, this.f20164j0);
        if (this.f20154W && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.m3_searchbar_margin_horizontal);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            int i10 = marginLayoutParams.leftMargin;
            if (i10 == 0) {
                i10 = dimensionPixelSize;
            }
            marginLayoutParams.leftMargin = i10;
            int i11 = marginLayoutParams.topMargin;
            if (i11 == 0) {
                i11 = dimensionPixelSize2;
            }
            marginLayoutParams.topMargin = i11;
            int i12 = marginLayoutParams.rightMargin;
            if (i12 != 0) {
                dimensionPixelSize = i12;
            }
            marginLayoutParams.rightMargin = dimensionPixelSize;
            int i13 = marginLayoutParams.bottomMargin;
            if (i13 != 0) {
                dimensionPixelSize2 = i13;
            }
            marginLayoutParams.bottomMargin = dimensionPixelSize2;
        }
        v();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        accessibilityNodeInfo.setHintText(getHint());
        accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        View view = this.f20159e0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i14 = measuredWidth + measuredWidth2;
        int measuredHeight = this.f20159e0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        int i15 = measuredHeight + measuredHeight2;
        View view2 = this.f20159e0;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        if (getLayoutDirection() == 1) {
            view2.layout(getMeasuredWidth() - i14, measuredHeight2, getMeasuredWidth() - measuredWidth2, i15);
        } else {
            view2.layout(measuredWidth2, measuredHeight2, i14, i15);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        View view = this.f20159e0;
        if (view != null) {
            view.measure(i10, i11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f4648a);
        setText(aVar.f20168c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        CharSequence text = getText();
        aVar.f20168c = text == null ? null : text.toString();
        return aVar;
    }

    public void setCenterView(View view) {
        View view2 = this.f20159e0;
        if (view2 != null) {
            removeView(view2);
            this.f20159e0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z10) {
        this.f20163i0 = z10;
        v();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        g gVar = this.f20164j0;
        if (gVar != null) {
            gVar.m(f10);
        }
    }

    public void setHint(int i10) {
        this.f20152U.setHint(i10);
    }

    public void setHint(CharSequence charSequence) {
        this.f20152U.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        int iA;
        if (this.f20157c0 && drawable != null) {
            Integer num = this.f20160f0;
            if (num != null) {
                iA = num.intValue();
            } else {
                iA = p212n6.a.a(drawable == this.f20156b0 ? R.attr.colorOnSurfaceVariant : R.attr.colorOnSurface, this);
            }
            drawable = drawable.mutate();
            p334v0.a.C0478a.g(drawable, iA);
        }
        super.setNavigationIcon(drawable);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f20158d0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z10) {
        this.f20155a0.getClass();
    }

    public void setStrokeColor(int i10) {
        if (getStrokeColor() != i10) {
            this.f20164j0.t(ColorStateList.valueOf(i10));
        }
    }

    public void setStrokeWidth(float f10) {
        if (getStrokeWidth() != f10) {
            g gVar = this.f20164j0;
            gVar.f370a.f403j = f10;
            gVar.invalidateSelf();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(int i10) {
        this.f20152U.setText(i10);
    }

    public void setText(CharSequence charSequence) {
        this.f20152U.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    public final void v() {
        if (getLayoutParams() instanceof AppBarLayout.d) {
            AppBarLayout.d dVar = (AppBarLayout.d) getLayoutParams();
            if (this.f20163i0) {
                if (dVar.f19545a == 0) {
                    dVar.f19545a = 53;
                }
            } else if (dVar.f19545a == 53) {
                dVar.f19545a = 0;
            }
        }
    }
}
