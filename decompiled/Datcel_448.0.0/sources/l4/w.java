package l4;

import U.L;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import c4.AbstractC0530k;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.linn.datcel.R;
import java.util.WeakHashMap;
import o4.C1035e;
import q.Z;

/* loaded from: classes.dex */
public final class w extends LinearLayout {

    /* renamed from: a, reason: collision with root package name */
    public final TextInputLayout f14149a;

    /* renamed from: b, reason: collision with root package name */
    public final Z f14150b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f14151c;

    /* renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f14152d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f14153e;

    /* renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f14154f;

    /* renamed from: t, reason: collision with root package name */
    public int f14155t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView.ScaleType f14156u;

    /* renamed from: v, reason: collision with root package name */
    public View.OnLongClickListener f14157v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f14158w;

    public w(TextInputLayout textInputLayout, C1035e c1035e) {
        super(textInputLayout.getContext());
        CharSequence text;
        this.f14149a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f14152d = checkableImageButton;
        Z z8 = new Z(getContext(), null);
        this.f14150b = z8;
        if (D3.c.O(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f14157v;
        checkableImageButton.setOnClickListener(null);
        P7.i.v(checkableImageButton, onLongClickListener);
        this.f14157v = null;
        checkableImageButton.setOnLongClickListener(null);
        P7.i.v(checkableImageButton, null);
        TypedArray typedArray = (TypedArray) c1035e.f14638b;
        if (typedArray.hasValue(69)) {
            this.f14153e = D3.c.F(getContext(), c1035e, 69);
        }
        if (typedArray.hasValue(70)) {
            this.f14154f = AbstractC0530k.g(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(c1035e.u(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f14155t) {
            this.f14155t = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType e9 = P7.i.e(typedArray.getInt(68, -1));
            this.f14156u = e9;
            checkableImageButton.setScaleType(e9);
        }
        z8.setVisibility(8);
        z8.setId(R.id.textinput_prefix_text);
        z8.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap weakHashMap = L.f6624a;
        z8.setAccessibilityLiveRegion(1);
        z8.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            z8.setTextColor(c1035e.t(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f14151c = TextUtils.isEmpty(text2) ? null : text2;
        z8.setText(text2);
        e();
        addView(checkableImageButton);
        addView(z8);
    }

    public final int a() {
        int i9;
        CheckableImageButton checkableImageButton = this.f14152d;
        if (checkableImageButton.getVisibility() == 0) {
            i9 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            i9 = 0;
        }
        WeakHashMap weakHashMap = L.f6624a;
        return this.f14150b.getPaddingStart() + getPaddingStart() + i9;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f14152d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f14153e;
            PorterDuff.Mode mode = this.f14154f;
            TextInputLayout textInputLayout = this.f14149a;
            P7.i.c(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            P7.i.r(textInputLayout, checkableImageButton, this.f14153e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f14157v;
        checkableImageButton.setOnClickListener(null);
        P7.i.v(checkableImageButton, onLongClickListener);
        this.f14157v = null;
        checkableImageButton.setOnLongClickListener(null);
        P7.i.v(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z8) {
        CheckableImageButton checkableImageButton = this.f14152d;
        if ((checkableImageButton.getVisibility() == 0) != z8) {
            checkableImageButton.setVisibility(z8 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f14149a.f10536d;
        if (editText == null) {
            return;
        }
        if (this.f14152d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap weakHashMap = L.f6624a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap weakHashMap2 = L.f6624a;
        this.f14150b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i9 = (this.f14151c == null || this.f14158w) ? 8 : 0;
        setVisibility((this.f14152d.getVisibility() == 0 || i9 == 0) ? 0 : 8);
        this.f14150b.setVisibility(i9);
        this.f14149a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        d();
    }
}
