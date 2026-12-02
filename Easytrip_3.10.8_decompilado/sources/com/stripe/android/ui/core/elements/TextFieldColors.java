package com.stripe.android.ui.core.elements;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: TextFieldUI.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001BT\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0002\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÂ\u0003J\u0019\u0010\u0016\u001a\u00020\u0005HÂ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0019\u0010\u0018\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u0019\u0010\u000eJ\u0019\u0010\u001a\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u000eJ\u0019\u0010\u001c\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001d\u0010\u000eJ\u0019\u0010\u001e\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010\u000eJ\u0019\u0010 \u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b!\u0010\u000eJ\u0019\u0010\"\u001a\u00020\u0005HÆ\u0003ø\u0001\u0000ø\u0001\u0002ø\u0001\u0001¢\u0006\u0004\b#\u0010\u000eJf\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020*HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001c\u0010\b\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\n\u0002\u0010\u000fR\u001c\u0010\u000b\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u001c\u0010\t\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0011\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u001c\u0010\n\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\u000e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006-"}, d2 = {"Lcom/stripe/android/ui/core/elements/TextFieldColors;", "", "isDarkMode", "", "defaultTextColor", "Landroidx/compose/ui/graphics/Color;", "textColor", "placeholderColor", "backgroundColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "(ZJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBackgroundColor-0d7_KjU", "()J", "J", "getDisabledIndicatorColor-0d7_KjU", "getFocusedIndicatorColor-0d7_KjU", "getPlaceholderColor-0d7_KjU", "getTextColor-0d7_KjU", "getUnfocusedIndicatorColor-0d7_KjU", "component1", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "copy", "copy-zoLT1gQ", "(ZJJJJJJJ)Lcom/stripe/android/ui/core/elements/TextFieldColors;", "equals", "other", "hashCode", "", "toString", "", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TextFieldColors {
    private final long backgroundColor;
    private final long defaultTextColor;
    private final long disabledIndicatorColor;
    private final long focusedIndicatorColor;
    private final boolean isDarkMode;
    private final long placeholderColor;
    private final long textColor;
    private final long unfocusedIndicatorColor;

    public /* synthetic */ TextFieldColors(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, j, j2, j3, j4, j5, j6, j7);
    }

    /* renamed from: component1, reason: from getter */
    private final boolean getIsDarkMode() {
        return this.isDarkMode;
    }

    /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
    private final long getDefaultTextColor() {
        return this.defaultTextColor;
    }

    /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
    public final long getPlaceholderColor() {
        return this.placeholderColor;
    }

    /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
    public final long getFocusedIndicatorColor() {
        return this.focusedIndicatorColor;
    }

    /* renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
    public final long getUnfocusedIndicatorColor() {
        return this.unfocusedIndicatorColor;
    }

    /* renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
    public final long getDisabledIndicatorColor() {
        return this.disabledIndicatorColor;
    }

    /* renamed from: copy-zoLT1gQ, reason: not valid java name */
    public final TextFieldColors m4693copyzoLT1gQ(boolean isDarkMode, long defaultTextColor, long textColor, long placeholderColor, long backgroundColor, long focusedIndicatorColor, long unfocusedIndicatorColor, long disabledIndicatorColor) {
        return new TextFieldColors(isDarkMode, defaultTextColor, textColor, placeholderColor, backgroundColor, focusedIndicatorColor, unfocusedIndicatorColor, disabledIndicatorColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TextFieldColors)) {
            return false;
        }
        TextFieldColors textFieldColors = (TextFieldColors) other;
        return this.isDarkMode == textFieldColors.isDarkMode && Color.m1470equalsimpl0(this.defaultTextColor, textFieldColors.defaultTextColor) && Color.m1470equalsimpl0(this.textColor, textFieldColors.textColor) && Color.m1470equalsimpl0(this.placeholderColor, textFieldColors.placeholderColor) && Color.m1470equalsimpl0(this.backgroundColor, textFieldColors.backgroundColor) && Color.m1470equalsimpl0(this.focusedIndicatorColor, textFieldColors.focusedIndicatorColor) && Color.m1470equalsimpl0(this.unfocusedIndicatorColor, textFieldColors.unfocusedIndicatorColor) && Color.m1470equalsimpl0(this.disabledIndicatorColor, textFieldColors.disabledIndicatorColor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public int hashCode() {
        boolean z = this.isDarkMode;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((((((((((((r0 * 31) + Color.m1476hashCodeimpl(this.defaultTextColor)) * 31) + Color.m1476hashCodeimpl(this.textColor)) * 31) + Color.m1476hashCodeimpl(this.placeholderColor)) * 31) + Color.m1476hashCodeimpl(this.backgroundColor)) * 31) + Color.m1476hashCodeimpl(this.focusedIndicatorColor)) * 31) + Color.m1476hashCodeimpl(this.unfocusedIndicatorColor)) * 31) + Color.m1476hashCodeimpl(this.disabledIndicatorColor);
    }

    public String toString() {
        return "TextFieldColors(isDarkMode=" + this.isDarkMode + ", defaultTextColor=" + ((Object) Color.m1477toStringimpl(this.defaultTextColor)) + ", textColor=" + ((Object) Color.m1477toStringimpl(this.textColor)) + ", placeholderColor=" + ((Object) Color.m1477toStringimpl(this.placeholderColor)) + ", backgroundColor=" + ((Object) Color.m1477toStringimpl(this.backgroundColor)) + ", focusedIndicatorColor=" + ((Object) Color.m1477toStringimpl(this.focusedIndicatorColor)) + ", unfocusedIndicatorColor=" + ((Object) Color.m1477toStringimpl(this.unfocusedIndicatorColor)) + ", disabledIndicatorColor=" + ((Object) Color.m1477toStringimpl(this.disabledIndicatorColor)) + ')';
    }

    private TextFieldColors(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.isDarkMode = z;
        this.defaultTextColor = j;
        this.textColor = j2;
        this.placeholderColor = j3;
        this.backgroundColor = j4;
        this.focusedIndicatorColor = j5;
        this.unfocusedIndicatorColor = j6;
        this.disabledIndicatorColor = j7;
    }

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    public final long m4698getTextColor0d7_KjU() {
        return this.textColor;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ TextFieldColors(boolean z, long j, long j2, long j3, long j4, long j5, long j6, long j7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, j, r6, (i & 8) != 0 ? ColorKt.Color(335544320) : j3, (i & 16) != 0 ? Color.INSTANCE.m1504getTransparent0d7_KjU() : j4, (i & 32) != 0 ? Color.INSTANCE.m1504getTransparent0d7_KjU() : j5, (i & 64) != 0 ? Color.INSTANCE.m1504getTransparent0d7_KjU() : j6, (i & 128) != 0 ? Color.INSTANCE.m1504getTransparent0d7_KjU() : j7, null);
        long j8;
        if ((i & 4) != 0) {
            j8 = z ? Color.INSTANCE.m1506getWhite0d7_KjU() : j;
        } else {
            j8 = j2;
        }
    }

    /* renamed from: getPlaceholderColor-0d7_KjU, reason: not valid java name */
    public final long m4697getPlaceholderColor0d7_KjU() {
        return this.placeholderColor;
    }

    /* renamed from: getBackgroundColor-0d7_KjU, reason: not valid java name */
    public final long m4694getBackgroundColor0d7_KjU() {
        return this.backgroundColor;
    }

    /* renamed from: getFocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m4696getFocusedIndicatorColor0d7_KjU() {
        return this.focusedIndicatorColor;
    }

    /* renamed from: getUnfocusedIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m4699getUnfocusedIndicatorColor0d7_KjU() {
        return this.unfocusedIndicatorColor;
    }

    /* renamed from: getDisabledIndicatorColor-0d7_KjU, reason: not valid java name */
    public final long m4695getDisabledIndicatorColor0d7_KjU() {
        return this.disabledIndicatorColor;
    }
}
