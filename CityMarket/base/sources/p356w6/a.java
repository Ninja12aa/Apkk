package p356w6;

import K0.b;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import p253q.C3175u;
import p308t6.s;
import p371x6.c;

/* JADX INFO: compiled from: MaterialRadioButton.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends C3175u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[][] f36804g = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorStateList f36805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f36806f;

    public a(@NonNull Context context) {
        this(context, null);
    }

    public a(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.radioButtonStyle);
    }

    public a(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(H6.a.a(context, attributeSet, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_CompoundButton_RadioButton), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayD = s.d(context2, attributeSet, p006a6.a.f10575y, i10, com.citymarket.nuevaapp.R.style.Widget_MaterialComponents_CompoundButton_RadioButton, new int[0]);
        if (typedArrayD.hasValue(0)) {
            b.c(this, c.a(context2, typedArrayD, 0));
        }
        this.f36806f = typedArrayD.getBoolean(1, false);
        typedArrayD.recycle();
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f36805e == null) {
            int iA = p212n6.a.a(com.citymarket.nuevaapp.R.attr.colorControlActivated, this);
            int iA2 = p212n6.a.a(com.citymarket.nuevaapp.R.attr.colorOnSurface, this);
            int iA3 = p212n6.a.a(com.citymarket.nuevaapp.R.attr.colorSurface, this);
            this.f36805e = new ColorStateList(f36804g, new int[]{p212n6.a.d(iA3, iA, 1.0f), p212n6.a.d(iA3, iA2, 0.54f), p212n6.a.d(iA3, iA2, 0.38f), p212n6.a.d(iA3, iA2, 0.38f)});
        }
        return this.f36805e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f36806f && b.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.f36806f = z10;
        if (z10) {
            b.c(this, getMaterialThemeColorsTintList());
        } else {
            b.c(this, null);
        }
    }
}
