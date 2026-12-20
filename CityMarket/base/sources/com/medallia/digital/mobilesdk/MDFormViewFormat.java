package com.medallia.digital.mobilesdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class MDFormViewFormat {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final MDFormSelectionStyle f24007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final MDFormFormatType f24008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final Boolean f24009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final Integer f24010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Integer f24011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final MDFormAlternativeOrder f24012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final MDImageAlignment f24013g;

    public MDFormViewFormat() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MDFormViewFormat(@Nullable MDFormSelectionStyle mDFormSelectionStyle, @Nullable MDFormFormatType mDFormFormatType, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable MDFormAlternativeOrder mDFormAlternativeOrder, @Nullable MDImageAlignment mDImageAlignment) {
        this.f24007a = mDFormSelectionStyle;
        this.f24008b = mDFormFormatType;
        this.f24009c = bool;
        this.f24010d = num;
        this.f24011e = num2;
        this.f24012f = mDFormAlternativeOrder;
        this.f24013g = mDImageAlignment;
    }

    public /* synthetic */ MDFormViewFormat(MDFormSelectionStyle mDFormSelectionStyle, MDFormFormatType mDFormFormatType, Boolean bool, Integer num, Integer num2, MDFormAlternativeOrder mDFormAlternativeOrder, MDImageAlignment mDImageAlignment, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : mDFormSelectionStyle, (i10 & 2) != 0 ? null : mDFormFormatType, (i10 & 4) != 0 ? null : bool, (i10 & 8) != 0 ? null : num, (i10 & 16) != 0 ? null : num2, (i10 & 32) != 0 ? null : mDFormAlternativeOrder, (i10 & 64) != 0 ? null : mDImageAlignment);
    }

    public static /* synthetic */ MDFormViewFormat copy$default(MDFormViewFormat mDFormViewFormat, MDFormSelectionStyle mDFormSelectionStyle, MDFormFormatType mDFormFormatType, Boolean bool, Integer num, Integer num2, MDFormAlternativeOrder mDFormAlternativeOrder, MDImageAlignment mDImageAlignment, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            mDFormSelectionStyle = mDFormViewFormat.f24007a;
        }
        if ((i10 & 2) != 0) {
            mDFormFormatType = mDFormViewFormat.f24008b;
        }
        MDFormFormatType mDFormFormatType2 = mDFormFormatType;
        if ((i10 & 4) != 0) {
            bool = mDFormViewFormat.f24009c;
        }
        Boolean bool2 = bool;
        if ((i10 & 8) != 0) {
            num = mDFormViewFormat.f24010d;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            num2 = mDFormViewFormat.f24011e;
        }
        Integer num4 = num2;
        if ((i10 & 32) != 0) {
            mDFormAlternativeOrder = mDFormViewFormat.f24012f;
        }
        MDFormAlternativeOrder mDFormAlternativeOrder2 = mDFormAlternativeOrder;
        if ((i10 & 64) != 0) {
            mDImageAlignment = mDFormViewFormat.f24013g;
        }
        return mDFormViewFormat.copy(mDFormSelectionStyle, mDFormFormatType2, bool2, num3, num4, mDFormAlternativeOrder2, mDImageAlignment);
    }

    @Nullable
    public final MDFormSelectionStyle component1() {
        return this.f24007a;
    }

    @Nullable
    public final MDFormFormatType component2() {
        return this.f24008b;
    }

    @Nullable
    public final Boolean component3() {
        return this.f24009c;
    }

    @Nullable
    public final Integer component4() {
        return this.f24010d;
    }

    @Nullable
    public final Integer component5() {
        return this.f24011e;
    }

    @Nullable
    public final MDFormAlternativeOrder component6() {
        return this.f24012f;
    }

    @Nullable
    public final MDImageAlignment component7() {
        return this.f24013g;
    }

    @NotNull
    public final MDFormViewFormat copy(@Nullable MDFormSelectionStyle mDFormSelectionStyle, @Nullable MDFormFormatType mDFormFormatType, @Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable MDFormAlternativeOrder mDFormAlternativeOrder, @Nullable MDImageAlignment mDImageAlignment) {
        return new MDFormViewFormat(mDFormSelectionStyle, mDFormFormatType, bool, num, num2, mDFormAlternativeOrder, mDImageAlignment);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MDFormViewFormat)) {
            return false;
        }
        MDFormViewFormat mDFormViewFormat = (MDFormViewFormat) obj;
        return this.f24007a == mDFormViewFormat.f24007a && this.f24008b == mDFormViewFormat.f24008b && Intrinsics.a(this.f24009c, mDFormViewFormat.f24009c) && Intrinsics.a(this.f24010d, mDFormViewFormat.f24010d) && Intrinsics.a(this.f24011e, mDFormViewFormat.f24011e) && this.f24012f == mDFormViewFormat.f24012f && this.f24013g == mDFormViewFormat.f24013g;
    }

    @Nullable
    public final MDFormAlternativeOrder getAlternativesOrder() {
        return this.f24012f;
    }

    @Nullable
    public final MDFormFormatType getFormat() {
        return this.f24008b;
    }

    @Nullable
    public final MDImageAlignment getImageAlignment() {
        return this.f24013g;
    }

    @Nullable
    public final Integer getMaxLength() {
        return this.f24010d;
    }

    @Nullable
    public final Integer getNumberOfLines() {
        return this.f24011e;
    }

    @Nullable
    public final MDFormSelectionStyle getSelectionStyle() {
        return this.f24007a;
    }

    @Nullable
    public final Boolean getShowLabels() {
        return this.f24009c;
    }

    public final boolean hasNonNullValues$MedalliaDigitalSDK_release() {
        return (this.f24007a == null && this.f24008b == null && this.f24009c == null && this.f24010d == null && this.f24011e == null && this.f24012f == null && this.f24013g == null) ? false : true;
    }

    public int hashCode() {
        MDFormSelectionStyle mDFormSelectionStyle = this.f24007a;
        int iHashCode = (mDFormSelectionStyle == null ? 0 : mDFormSelectionStyle.hashCode()) * 31;
        MDFormFormatType mDFormFormatType = this.f24008b;
        int iHashCode2 = (iHashCode + (mDFormFormatType == null ? 0 : mDFormFormatType.hashCode())) * 31;
        Boolean bool = this.f24009c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.f24010d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f24011e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        MDFormAlternativeOrder mDFormAlternativeOrder = this.f24012f;
        int iHashCode6 = (iHashCode5 + (mDFormAlternativeOrder == null ? 0 : mDFormAlternativeOrder.hashCode())) * 31;
        MDImageAlignment mDImageAlignment = this.f24013g;
        return iHashCode6 + (mDImageAlignment != null ? mDImageAlignment.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MDFormViewFormat(selectionStyle=" + this.f24007a + ", format=" + this.f24008b + ", showLabels=" + this.f24009c + ", maxLength=" + this.f24010d + ", numberOfLines=" + this.f24011e + ", alternativesOrder=" + this.f24012f + ", imageAlignment=" + this.f24013g + ")";
    }
}
