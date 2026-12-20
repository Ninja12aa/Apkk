package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import p064e0.b;
import p064e0.c;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f14007f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p064e0.a f14008g = new p064e0.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f14011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f14012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f14013e;

    public class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Drawable f14014a;

        public a() {
        }

        public final void a(int i10, int i11, int i12, int i13) {
            CardView cardView = CardView.this;
            cardView.f14012d.set(i10, i11, i12, i13);
            Rect rect = cardView.f14011c;
            CardView.super.setPadding(i10 + rect.left, i11 + rect.top, i12 + rect.right, i13 + rect.bottom);
        }
    }

    public CardView(@NonNull Context context) {
        this(context, null);
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.citymarket.nuevaapp.R.attr.cardViewStyle);
    }

    public CardView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i10);
        Rect rect = new Rect();
        this.f14011c = rect;
        this.f14012d = new Rect();
        a aVar = new a();
        this.f14013e = aVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p048d0.a.f26375a, i10, com.citymarket.nuevaapp.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f14007f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.citymarket.nuevaapp.R.color.cardview_light_background) : getResources().getColor(com.citymarket.nuevaapp.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f14009a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f14010b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        p064e0.a aVar2 = f14008g;
        aVar2.getClass();
        c cVar = new c(colorStateListValueOf, dimension);
        aVar.f14014a = cVar;
        CardView cardView = CardView.this;
        cardView.setBackgroundDrawable(cVar);
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        aVar2.b(aVar, dimension3);
    }

    @NonNull
    public ColorStateList getCardBackgroundColor() {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        return ((c) aVar2.f14014a).f26628h;
    }

    public float getCardElevation() {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        return CardView.this.getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f14011c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f14011c.left;
    }

    public int getContentPaddingRight() {
        return this.f14011c.right;
    }

    public int getContentPaddingTop() {
        return this.f14011c.top;
    }

    public float getMaxCardElevation() {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        return ((c) aVar2.f14014a).f26625e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f14010b;
    }

    public float getRadius() {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        return ((c) aVar2.f14014a).f26621a;
    }

    public boolean getUseCompatPadding() {
        return this.f14009a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        p064e0.a aVar = f14008g;
        if (aVar != null) {
            super.onMeasure(i10, i11);
            return;
        }
        int mode = View.MeasureSpec.getMode(i10);
        a aVar2 = this.f14013e;
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            aVar.getClass();
            i10 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(((c) aVar2.f14014a).f26621a * 2.0f), View.MeasureSpec.getSize(i10)), mode);
        }
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            aVar.getClass();
            i11 = View.MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(((c) aVar2.f14014a).f26621a * 2.0f), View.MeasureSpec.getSize(i11)), mode2);
        }
        super.onMeasure(i10, i11);
    }

    public void setCardBackgroundColor(int i10) {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i10);
        aVar.getClass();
        c cVarA = p064e0.a.a(aVar2);
        if (colorStateListValueOf == null) {
            cVarA.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        cVarA.f26628h = colorStateListValueOf;
        cVarA.f26622b.setColor(colorStateListValueOf.getColorForState(cVarA.getState(), cVarA.f26628h.getDefaultColor()));
        cVarA.invalidateSelf();
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        c cVarA = p064e0.a.a(aVar2);
        if (colorStateList == null) {
            cVarA.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        cVarA.f26628h = colorStateList;
        cVarA.f26622b.setColor(colorStateList.getColorForState(cVarA.getState(), cVarA.f26628h.getDefaultColor()));
        cVarA.invalidateSelf();
    }

    public void setCardElevation(float f10) {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        CardView.this.setElevation(f10);
    }

    public void setMaxCardElevation(float f10) {
        f14008g.b(this.f14013e, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i10) {
        super.setMinimumHeight(i10);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i10) {
        super.setMinimumWidth(i10);
    }

    @Override // android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i10, int i11, int i12, int i13) {
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f14010b) {
            this.f14010b = z10;
            p064e0.a aVar = f14008g;
            a aVar2 = this.f14013e;
            aVar.getClass();
            aVar.b(aVar2, ((c) aVar2.f14014a).f26625e);
        }
    }

    public void setRadius(float f10) {
        p064e0.a aVar = f14008g;
        a aVar2 = this.f14013e;
        aVar.getClass();
        c cVar = (c) aVar2.f14014a;
        if (f10 == cVar.f26621a) {
            return;
        }
        cVar.f26621a = f10;
        cVar.b(null);
        cVar.invalidateSelf();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setUseCompatPadding(boolean z10) {
        if (this.f14009a != z10) {
            this.f14009a = z10;
            p064e0.a aVar = f14008g;
            a aVar2 = this.f14013e;
            aVar.getClass();
            aVar.b(aVar2, ((c) aVar2.f14014a).f26625e);
        }
    }
}
