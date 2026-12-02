package androidx.cardview.widget;

import V0.a;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import m4.C1402a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* renamed from: b0 */
    public static final int[] f5783b0 = {R.attr.colorBackground};

    /* renamed from: c0 */
    public static final C1402a f5784c0 = new Object();

    /* renamed from: H */
    public boolean f5785H;

    /* renamed from: L */
    public boolean f5786L;

    /* renamed from: M */
    public final Rect f5787M;

    /* renamed from: Q */
    public final Rect f5788Q;

    /* renamed from: a0 */
    public final a f5789a0;

    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.github.dart_lang.jni.R.attr.cardViewStyle);
        int color;
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.f5787M = rect;
        this.f5788Q = new Rect();
        a aVar = new a(3, this);
        this.f5789a0 = aVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, W.a.f4783a, com.github.dart_lang.jni.R.attr.cardViewStyle, com.github.dart_lang.jni.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(f5783b0);
            int color2 = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(com.github.dart_lang.jni.R.color.cardview_light_background);
            } else {
                color = getResources().getColor(com.github.dart_lang.jni.R.color.cardview_dark_background);
            }
            valueOf = ColorStateList.valueOf(color);
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.f5785H = obtainStyledAttributes.getBoolean(7, false);
        this.f5786L = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        X.a aVar2 = new X.a(valueOf, dimension);
        aVar.f4558L = aVar2;
        setBackgroundDrawable(aVar2);
        setClipToOutline(true);
        setElevation(dimension2);
        f5784c0.q(aVar, dimension3);
    }

    public static /* synthetic */ void a(CardView cardView, int i6, int i7, int i8, int i9) {
        super.setPadding(i6, i7, i8, i9);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((X.a) ((Drawable) this.f5789a0.f4558L)).f5034h;
    }

    public float getCardElevation() {
        return ((CardView) this.f5789a0.f4559M).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f5787M.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f5787M.left;
    }

    public int getContentPaddingRight() {
        return this.f5787M.right;
    }

    public int getContentPaddingTop() {
        return this.f5787M.top;
    }

    public float getMaxCardElevation() {
        return ((X.a) ((Drawable) this.f5789a0.f4558L)).f5031e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f5786L;
    }

    public float getRadius() {
        return ((X.a) ((Drawable) this.f5789a0.f4558L)).f5027a;
    }

    public boolean getUseCompatPadding() {
        return this.f5785H;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
    }

    public void setCardBackgroundColor(int i6) {
        ColorStateList valueOf = ColorStateList.valueOf(i6);
        X.a aVar = (X.a) ((Drawable) this.f5789a0.f4558L);
        if (valueOf == null) {
            aVar.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        aVar.f5034h = valueOf;
        aVar.f5028b.setColor(valueOf.getColorForState(aVar.getState(), aVar.f5034h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f2) {
        ((CardView) this.f5789a0.f4559M).setElevation(f2);
    }

    public void setMaxCardElevation(float f2) {
        f5784c0.q(this.f5789a0, f2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i6) {
        super.setMinimumHeight(i6);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i6) {
        super.setMinimumWidth(i6);
    }

    public void setPreventCornerOverlap(boolean z3) {
        if (z3 != this.f5786L) {
            this.f5786L = z3;
            a aVar = this.f5789a0;
            f5784c0.q(aVar, ((X.a) ((Drawable) aVar.f4558L)).f5031e);
        }
    }

    public void setRadius(float f2) {
        X.a aVar = (X.a) ((Drawable) this.f5789a0.f4558L);
        if (f2 == aVar.f5027a) {
            return;
        }
        aVar.f5027a = f2;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z3) {
        if (this.f5785H != z3) {
            this.f5785H = z3;
            a aVar = this.f5789a0;
            f5784c0.q(aVar, ((X.a) ((Drawable) aVar.f4558L)).f5031e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        X.a aVar = (X.a) ((Drawable) this.f5789a0.f4558L);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f5034h = colorStateList;
        aVar.f5028b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f5034h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i6, int i7, int i8, int i9) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i6, int i7, int i8, int i9) {
    }
}
