package com.stripe.android.ui.core.elements;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionUI.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BD\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\nø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0019\u0010\u0018\u001a\u00020\u0003HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001a\u001a\u00020\u0003HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\u0019\u0010\u001d\u001a\u00020\bHÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u0016J\u0019\u0010\u001f\u001a\u00020\nHÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b \u0010\u000eJ\u0019\u0010!\u001a\u00020\nHÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\"\u0010\u000eJR\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001c\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u000b\u001a\u00020\nø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\t\u001a\u00020\nø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u001c\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Lcom/stripe/android/ui/core/elements/SectionTitle;", "", "light", "Landroidx/compose/ui/graphics/Color;", "dark", "fontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "paddingBottom", "Landroidx/compose/ui/unit/Dp;", "letterSpacing", "Landroidx/compose/ui/unit/TextUnit;", "fontSize", "(JJLandroidx/compose/ui/text/font/FontWeight;FJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDark-0d7_KjU", "()J", "J", "getFontSize-XSAIIZE", "getFontWeight", "()Landroidx/compose/ui/text/font/FontWeight;", "getLetterSpacing-XSAIIZE", "getLight-0d7_KjU", "getPaddingBottom-D9Ej5fM", "()F", "F", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component4", "component4-D9Ej5fM", "component5", "component5-XSAIIZE", "component6", "component6-XSAIIZE", "copy", "copy-RwOOn5U", "(JJLandroidx/compose/ui/text/font/FontWeight;FJJ)Lcom/stripe/android/ui/core/elements/SectionTitle;", "equals", "", "other", "hashCode", "", "toString", "", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SectionTitle {
    private final long dark;
    private final long fontSize;
    private final FontWeight fontWeight;
    private final long letterSpacing;
    private final long light;
    private final float paddingBottom;

    public /* synthetic */ SectionTitle(long j, long j2, FontWeight fontWeight, float f, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, fontWeight, f, j3, j4);
    }

    /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
    public final long getLight() {
        return this.light;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getDark() {
        return this.dark;
    }

    /* renamed from: component3, reason: from getter */
    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* renamed from: component4-D9Ej5fM, reason: not valid java name and from getter */
    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    /* renamed from: component5-XSAIIZE, reason: not valid java name and from getter */
    public final long getLetterSpacing() {
        return this.letterSpacing;
    }

    /* renamed from: component6-XSAIIZE, reason: not valid java name and from getter */
    public final long getFontSize() {
        return this.fontSize;
    }

    /* renamed from: copy-RwOOn5U, reason: not valid java name */
    public final SectionTitle m4673copyRwOOn5U(long light, long dark, FontWeight fontWeight, float paddingBottom, long letterSpacing, long fontSize) {
        Intrinsics.checkNotNullParameter(fontWeight, "fontWeight");
        return new SectionTitle(light, dark, fontWeight, paddingBottom, letterSpacing, fontSize, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SectionTitle)) {
            return false;
        }
        SectionTitle sectionTitle = (SectionTitle) other;
        return Color.m1470equalsimpl0(this.light, sectionTitle.light) && Color.m1470equalsimpl0(this.dark, sectionTitle.dark) && Intrinsics.areEqual(this.fontWeight, sectionTitle.fontWeight) && Dp.m3417equalsimpl0(this.paddingBottom, sectionTitle.paddingBottom) && TextUnit.m3590equalsimpl0(this.letterSpacing, sectionTitle.letterSpacing) && TextUnit.m3590equalsimpl0(this.fontSize, sectionTitle.fontSize);
    }

    public int hashCode() {
        return (((((((((Color.m1476hashCodeimpl(this.light) * 31) + Color.m1476hashCodeimpl(this.dark)) * 31) + this.fontWeight.hashCode()) * 31) + Dp.m3418hashCodeimpl(this.paddingBottom)) * 31) + TextUnit.m3594hashCodeimpl(this.letterSpacing)) * 31) + TextUnit.m3594hashCodeimpl(this.fontSize);
    }

    public String toString() {
        return "SectionTitle(light=" + ((Object) Color.m1477toStringimpl(this.light)) + ", dark=" + ((Object) Color.m1477toStringimpl(this.dark)) + ", fontWeight=" + this.fontWeight + ", paddingBottom=" + ((Object) Dp.m3423toStringimpl(this.paddingBottom)) + ", letterSpacing=" + ((Object) TextUnit.m3600toStringimpl(this.letterSpacing)) + ", fontSize=" + ((Object) TextUnit.m3600toStringimpl(this.fontSize)) + ')';
    }

    private SectionTitle(long j, long j2, FontWeight fontWeight, float f, long j3, long j4) {
        this.light = j;
        this.dark = j2;
        this.fontWeight = fontWeight;
        this.paddingBottom = f;
        this.letterSpacing = j3;
        this.fontSize = j4;
    }

    public /* synthetic */ SectionTitle(long j, long j2, FontWeight fontWeight, float f, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Color.INSTANCE.m1498getDarkGray0d7_KjU() : j, (i & 2) != 0 ? Color.INSTANCE.m1506getWhite0d7_KjU() : j2, (i & 4) != 0 ? FontWeight.INSTANCE.getBold() : fontWeight, (i & 8) != 0 ? Dp.m3412constructorimpl(4) : f, (i & 16) != 0 ? TextUnitKt.getSp(-0.01f) : j3, (i & 32) != 0 ? TextUnitKt.getSp(13) : j4, null);
    }

    /* renamed from: getLight-0d7_KjU, reason: not valid java name */
    public final long m4677getLight0d7_KjU() {
        return this.light;
    }

    /* renamed from: getDark-0d7_KjU, reason: not valid java name */
    public final long m4674getDark0d7_KjU() {
        return this.dark;
    }

    public final FontWeight getFontWeight() {
        return this.fontWeight;
    }

    /* renamed from: getPaddingBottom-D9Ej5fM, reason: not valid java name */
    public final float m4678getPaddingBottomD9Ej5fM() {
        return this.paddingBottom;
    }

    /* renamed from: getLetterSpacing-XSAIIZE, reason: not valid java name */
    public final long m4676getLetterSpacingXSAIIZE() {
        return this.letterSpacing;
    }

    /* renamed from: getFontSize-XSAIIZE, reason: not valid java name */
    public final long m4675getFontSizeXSAIIZE() {
        return this.fontSize;
    }
}
