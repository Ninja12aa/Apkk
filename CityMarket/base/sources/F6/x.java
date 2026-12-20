package F6;

import E0.L;
import E0.V;
import android.annotation.SuppressLint;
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
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;
import p253q.D;
import p253q.d0;

/* JADX INFO: compiled from: StartCompoundLayout.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class x extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f2099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f2100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f2101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f2102d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f2103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PorterDuff.Mode f2104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NonNull
    public ImageView.ScaleType f2106h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View.OnLongClickListener f2107i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2108j;

    public x(TextInputLayout textInputLayout, d0 d0Var) {
        CharSequence text;
        super(textInputLayout.getContext());
        this.f2099a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(R.layout.design_text_input_start_icon, (ViewGroup) this, false);
        this.f2102d = checkableImageButton;
        D d10 = new D(getContext());
        this.f2100b = d10;
        if (p371x6.c.d(getContext())) {
            ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).setMarginEnd(0);
        }
        View.OnLongClickListener onLongClickListener = this.f2107i;
        checkableImageButton.setOnClickListener(null);
        r.d(checkableImageButton, onLongClickListener);
        this.f2107i = null;
        checkableImageButton.setOnLongClickListener(null);
        r.d(checkableImageButton, null);
        if (d0Var.f34760b.hasValue(69)) {
            this.f2103e = p371x6.c.b(getContext(), d0Var, 69);
        }
        TypedArray typedArray = d0Var.f34760b;
        if (typedArray.hasValue(70)) {
            this.f2104f = p308t6.v.d(typedArray.getInt(70, -1), null);
        }
        if (typedArray.hasValue(66)) {
            b(d0Var.b(66));
            if (typedArray.hasValue(65) && checkableImageButton.getContentDescription() != (text = typedArray.getText(65))) {
                checkableImageButton.setContentDescription(text);
            }
            checkableImageButton.setCheckable(typedArray.getBoolean(64, true));
        }
        int dimensionPixelSize = typedArray.getDimensionPixelSize(67, getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size));
        if (dimensionPixelSize < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (dimensionPixelSize != this.f2105g) {
            this.f2105g = dimensionPixelSize;
            checkableImageButton.setMinimumWidth(dimensionPixelSize);
            checkableImageButton.setMinimumHeight(dimensionPixelSize);
        }
        if (typedArray.hasValue(68)) {
            ImageView.ScaleType scaleTypeB = r.b(typedArray.getInt(68, -1));
            this.f2106h = scaleTypeB;
            checkableImageButton.setScaleType(scaleTypeB);
        }
        d10.setVisibility(8);
        d10.setId(R.id.textinput_prefix_text);
        d10.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        d10.setAccessibilityLiveRegion(1);
        d10.setTextAppearance(typedArray.getResourceId(60, 0));
        if (typedArray.hasValue(61)) {
            d10.setTextColor(d0Var.a(61));
        }
        CharSequence text2 = typedArray.getText(59);
        this.f2101c = TextUtils.isEmpty(text2) ? null : text2;
        d10.setText(text2);
        e();
        addView(checkableImageButton);
        addView(d10);
    }

    public final int a() {
        int marginEnd;
        CheckableImageButton checkableImageButton = this.f2102d;
        if (checkableImageButton.getVisibility() == 0) {
            marginEnd = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginEnd() + checkableImageButton.getMeasuredWidth();
        } else {
            marginEnd = 0;
        }
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        return this.f2100b.getPaddingStart() + getPaddingStart() + marginEnd;
    }

    public final void b(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.f2102d;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            ColorStateList colorStateList = this.f2103e;
            PorterDuff.Mode mode = this.f2104f;
            TextInputLayout textInputLayout = this.f2099a;
            r.a(textInputLayout, checkableImageButton, colorStateList, mode);
            c(true);
            r.c(textInputLayout, checkableImageButton, this.f2103e);
            return;
        }
        c(false);
        View.OnLongClickListener onLongClickListener = this.f2107i;
        checkableImageButton.setOnClickListener(null);
        r.d(checkableImageButton, onLongClickListener);
        this.f2107i = null;
        checkableImageButton.setOnLongClickListener(null);
        r.d(checkableImageButton, null);
        if (checkableImageButton.getContentDescription() != null) {
            checkableImageButton.setContentDescription(null);
        }
    }

    public final void c(boolean z10) {
        CheckableImageButton checkableImageButton = this.f2102d;
        if ((checkableImageButton.getVisibility() == 0) != z10) {
            checkableImageButton.setVisibility(z10 ? 0 : 8);
            d();
            e();
        }
    }

    public final void d() {
        int paddingStart;
        EditText editText = this.f2099a.f20343d;
        if (editText == null) {
            return;
        }
        if (this.f2102d.getVisibility() == 0) {
            paddingStart = 0;
        } else {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            paddingStart = editText.getPaddingStart();
        }
        int compoundPaddingTop = editText.getCompoundPaddingTop();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.material_input_text_to_prefix_suffix_padding);
        int compoundPaddingBottom = editText.getCompoundPaddingBottom();
        WeakHashMap<View, V> weakHashMap2 = L.f1469a;
        this.f2100b.setPaddingRelative(paddingStart, compoundPaddingTop, dimensionPixelSize, compoundPaddingBottom);
    }

    public final void e() {
        int i10 = (this.f2101c == null || this.f2108j) ? 8 : 0;
        setVisibility((this.f2102d.getVisibility() == 0 || i10 == 0) ? 0 : 8);
        this.f2100b.setVisibility(i10);
        this.f2099a.q();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        d();
    }
}
