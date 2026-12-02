package com.stripe.android.ui.core.elements;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: SectionUI.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B8\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÂ\u0003J\u0019\u0010\u0014\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\fJ\u0019\u0010\u0016\u001a\u00020\u0007HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0019\u0010\u0018\u001a\u00020\u0007HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0019\u0010\u001a\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\fJH\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001c\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\b\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u001c\u0010\t\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, d2 = {"Lcom/stripe/android/ui/core/elements/CardStyle;", "", "isDarkTheme", "", "cardBorderColor", "Landroidx/compose/ui/graphics/Color;", "cardBorderWidth", "Landroidx/compose/ui/unit/Dp;", "cardElevation", "cardStyleBackground", "(ZJFFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getCardBorderColor-0d7_KjU", "()J", "J", "getCardBorderWidth-D9Ej5fM", "()F", "F", "getCardElevation-D9Ej5fM", "getCardStyleBackground-0d7_KjU", "component1", "component2", "component2-0d7_KjU", "component3", "component3-D9Ej5fM", "component4", "component4-D9Ej5fM", "component5", "component5-0d7_KjU", "copy", "copy-D_Ou-18", "(ZJFFJ)Lcom/stripe/android/ui/core/elements/CardStyle;", "equals", "other", "hashCode", "", "toString", "", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CardStyle {
    private final long cardBorderColor;
    private final float cardBorderWidth;
    private final float cardElevation;
    private final long cardStyleBackground;
    private final boolean isDarkTheme;

    public /* synthetic */ CardStyle(boolean z, long j, float f, float f2, long j2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, j, f, f2, j2);
    }

    /* renamed from: component1, reason: from getter */
    private final boolean getIsDarkTheme() {
        return this.isDarkTheme;
    }

    /* renamed from: copy-D_Ou-18$default, reason: not valid java name */
    public static /* synthetic */ CardStyle m4646copyD_Ou18$default(CardStyle cardStyle, boolean z, long j, float f, float f2, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = cardStyle.isDarkTheme;
        }
        if ((i & 2) != 0) {
            j = cardStyle.cardBorderColor;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            f = cardStyle.cardBorderWidth;
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = cardStyle.cardElevation;
        }
        float f4 = f2;
        if ((i & 16) != 0) {
            j2 = cardStyle.cardStyleBackground;
        }
        return cardStyle.m4651copyD_Ou18(z, j3, f3, f4, j2);
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    public final long getCardBorderColor() {
        return this.cardBorderColor;
    }

    /* renamed from: component3-D9Ej5fM, reason: not valid java name and from getter */
    public final float getCardBorderWidth() {
        return this.cardBorderWidth;
    }

    /* renamed from: component4-D9Ej5fM, reason: not valid java name and from getter */
    public final float getCardElevation() {
        return this.cardElevation;
    }

    /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getCardStyleBackground() {
        return this.cardStyleBackground;
    }

    /* renamed from: copy-D_Ou-18, reason: not valid java name */
    public final CardStyle m4651copyD_Ou18(boolean isDarkTheme, long cardBorderColor, float cardBorderWidth, float cardElevation, long cardStyleBackground) {
        return new CardStyle(isDarkTheme, cardBorderColor, cardBorderWidth, cardElevation, cardStyleBackground, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardStyle)) {
            return false;
        }
        CardStyle cardStyle = (CardStyle) other;
        return this.isDarkTheme == cardStyle.isDarkTheme && Color.m1470equalsimpl0(this.cardBorderColor, cardStyle.cardBorderColor) && Dp.m3417equalsimpl0(this.cardBorderWidth, cardStyle.cardBorderWidth) && Dp.m3417equalsimpl0(this.cardElevation, cardStyle.cardElevation) && Color.m1470equalsimpl0(this.cardStyleBackground, cardStyle.cardStyleBackground);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.isDarkTheme;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((((((r0 * 31) + Color.m1476hashCodeimpl(this.cardBorderColor)) * 31) + Dp.m3418hashCodeimpl(this.cardBorderWidth)) * 31) + Dp.m3418hashCodeimpl(this.cardElevation)) * 31) + Color.m1476hashCodeimpl(this.cardStyleBackground);
    }

    public String toString() {
        return "CardStyle(isDarkTheme=" + this.isDarkTheme + ", cardBorderColor=" + ((Object) Color.m1477toStringimpl(this.cardBorderColor)) + ", cardBorderWidth=" + ((Object) Dp.m3423toStringimpl(this.cardBorderWidth)) + ", cardElevation=" + ((Object) Dp.m3423toStringimpl(this.cardElevation)) + ", cardStyleBackground=" + ((Object) Color.m1477toStringimpl(this.cardStyleBackground)) + ')';
    }

    private CardStyle(boolean z, long j, float f, float f2, long j2) {
        this.isDarkTheme = z;
        this.cardBorderColor = j;
        this.cardBorderWidth = f;
        this.cardElevation = f2;
        this.cardStyleBackground = j2;
    }

    /* renamed from: getCardBorderColor-0d7_KjU, reason: not valid java name */
    public final long m4652getCardBorderColor0d7_KjU() {
        return this.cardBorderColor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ CardStyle(boolean z, long j, float f, float f2, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, r3, (i & 4) != 0 ? Dp.m3412constructorimpl(1) : f, (i & 8) != 0 ? Dp.m3412constructorimpl(0) : f2, (i & 16) != 0 ? ColorKt.Color(553648127) : j2, null);
        long j3;
        long Color;
        if ((i & 2) != 0) {
            if (z) {
                Color = ColorKt.Color(4286085248L);
            } else {
                Color = ColorKt.Color(335544320);
            }
            j3 = Color;
        } else {
            j3 = j;
        }
    }

    /* renamed from: getCardBorderWidth-D9Ej5fM, reason: not valid java name */
    public final float m4653getCardBorderWidthD9Ej5fM() {
        return this.cardBorderWidth;
    }

    /* renamed from: getCardElevation-D9Ej5fM, reason: not valid java name */
    public final float m4654getCardElevationD9Ej5fM() {
        return this.cardElevation;
    }

    /* renamed from: getCardStyleBackground-0d7_KjU, reason: not valid java name */
    public final long m4655getCardStyleBackground0d7_KjU() {
        return this.cardStyleBackground;
    }
}
