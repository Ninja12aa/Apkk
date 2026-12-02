package com.stripe.android.view;

import com.stripe.android.view.CardInputWidget;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardInputWidgetPlacement.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\bZ\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0080\b\u0018\u0000 w2\u00020\u0001:\u0001wB¥\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\u000e\u0010<\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b?J\u000e\u0010@\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bAJ\u000e\u0010B\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bCJ\u000e\u0010D\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bEJ\u000e\u0010F\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bGJ\u000e\u0010H\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bIJ\u000e\u0010J\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bKJ\u000e\u0010L\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bMJ\u000e\u0010N\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bOJ\u000e\u0010P\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bQJ\u000e\u0010R\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bSJ\u000e\u0010T\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bUJ\u000e\u0010V\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bWJ\u000e\u0010X\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\bYJ\u000e\u0010Z\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b[J©\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0015\u0010`\u001a\u00020\u00032\u0006\u0010a\u001a\u00020^H\u0000¢\u0006\u0002\bbJ\u0015\u0010c\u001a\u00020\u00032\u0006\u0010a\u001a\u00020^H\u0000¢\u0006\u0002\bdJ/\u0010e\u001a\u0004\u0018\u00010f2\u0006\u0010g\u001a\u00020\u00032\u0006\u0010h\u001a\u00020\u00032\u0006\u0010i\u001a\u00020^2\u0006\u0010j\u001a\u00020^H\u0000¢\u0006\u0002\bkJ\u0015\u0010l\u001a\u00020\u00032\u0006\u0010a\u001a\u00020^H\u0000¢\u0006\u0002\bmJ\t\u0010n\u001a\u00020\u0003HÖ\u0001J\u0010\u0010o\u001a\u00020\u00032\u0006\u0010p\u001a\u00020\u0003H\u0002J\b\u0010q\u001a\u00020rH\u0016J-\u0010s\u001a\u00020t2\u0006\u0010i\u001a\u00020^2\u0006\u0010j\u001a\u00020^2\u0006\u0010h\u001a\u00020\u00032\u0006\u0010u\u001a\u00020\u0003H\u0000¢\u0006\u0002\bvR\u001a\u0010\u0007\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001c\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u001a\u0010\r\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017R\u001a\u0010\u0012\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0015\"\u0004\b7\u0010\u0017R\u001a\u0010\f\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0015\"\u0004\b9\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0015\"\u0004\b;\u0010\u0017¨\u0006x"}, d2 = {"Lcom/stripe/android/view/CardInputWidgetPlacement;", "", "totalLengthInPixels", "", "cardWidth", "hiddenCardWidth", "peekCardWidth", "cardDateSeparation", "dateWidth", "dateCvcSeparation", "cvcWidth", "cvcPostalCodeSeparation", "postalCodeWidth", "cardTouchBufferLimit", "dateStartPosition", "dateEndTouchBufferLimit", "cvcStartPosition", "cvcEndTouchBufferLimit", "postalCodeStartPosition", "(IIIIIIIIIIIIIIII)V", "getCardDateSeparation$payments_core_release", "()I", "setCardDateSeparation$payments_core_release", "(I)V", "cardPeekCvcStartMargin", "getCardPeekCvcStartMargin", "cardPeekDateStartMargin", "getCardPeekDateStartMargin", "cardPeekPostalCodeStartMargin", "getCardPeekPostalCodeStartMargin", "getCardTouchBufferLimit$payments_core_release", "setCardTouchBufferLimit$payments_core_release", "getCardWidth$payments_core_release", "setCardWidth$payments_core_release", "getCvcEndTouchBufferLimit$payments_core_release", "setCvcEndTouchBufferLimit$payments_core_release", "getCvcPostalCodeSeparation$payments_core_release", "setCvcPostalCodeSeparation$payments_core_release", "getCvcStartPosition$payments_core_release", "setCvcStartPosition$payments_core_release", "getCvcWidth$payments_core_release", "setCvcWidth$payments_core_release", "getDateCvcSeparation$payments_core_release", "setDateCvcSeparation$payments_core_release", "getDateEndTouchBufferLimit$payments_core_release", "setDateEndTouchBufferLimit$payments_core_release", "getDateStartPosition$payments_core_release", "setDateStartPosition$payments_core_release", "getDateWidth$payments_core_release", "setDateWidth$payments_core_release", "getHiddenCardWidth$payments_core_release", "setHiddenCardWidth$payments_core_release", "getPeekCardWidth$payments_core_release", "setPeekCardWidth$payments_core_release", "getPostalCodeStartPosition$payments_core_release", "setPostalCodeStartPosition$payments_core_release", "getPostalCodeWidth$payments_core_release", "setPostalCodeWidth$payments_core_release", "getTotalLengthInPixels$payments_core_release", "setTotalLengthInPixels$payments_core_release", "component1", "component1$payments_core_release", "component10", "component10$payments_core_release", "component11", "component11$payments_core_release", "component12", "component12$payments_core_release", "component13", "component13$payments_core_release", "component14", "component14$payments_core_release", "component15", "component15$payments_core_release", "component16", "component16$payments_core_release", "component2", "component2$payments_core_release", "component3", "component3$payments_core_release", "component4", "component4$payments_core_release", "component5", "component5$payments_core_release", "component6", "component6$payments_core_release", "component7", "component7$payments_core_release", "component8", "component8$payments_core_release", "component9", "component9$payments_core_release", "copy", "equals", "", "other", "getCvcStartMargin", "isFullCard", "getCvcStartMargin$payments_core_release", "getDateStartMargin", "getDateStartMargin$payments_core_release", "getFocusField", "Lcom/stripe/android/view/CardInputWidget$Field;", "touchX", "frameStart", "isShowingFullCard", "postalCodeEnabled", "getFocusField$payments_core_release", "getPostalCodeStartMargin", "getPostalCodeStartMargin$payments_core_release", "hashCode", "toMinimalValueIfNegative", "value", "toString", "", "updateSpacing", "", "frameWidth", "updateSpacing$payments_core_release", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CardInputWidgetPlacement {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MIN_SEPARATION_IN_PX = 10;
    private int cardDateSeparation;
    private int cardTouchBufferLimit;
    private int cardWidth;
    private int cvcEndTouchBufferLimit;
    private int cvcPostalCodeSeparation;
    private int cvcStartPosition;
    private int cvcWidth;
    private int dateCvcSeparation;
    private int dateEndTouchBufferLimit;
    private int dateStartPosition;
    private int dateWidth;
    private int hiddenCardWidth;
    private int peekCardWidth;
    private int postalCodeStartPosition;
    private int postalCodeWidth;
    private int totalLengthInPixels;

    public CardInputWidgetPlacement() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 65535, null);
    }

    private final int toMinimalValueIfNegative(int value) {
        if (value >= 0) {
            return value;
        }
        return 10;
    }

    /* renamed from: component1$payments_core_release, reason: from getter */
    public final int getTotalLengthInPixels() {
        return this.totalLengthInPixels;
    }

    /* renamed from: component10$payments_core_release, reason: from getter */
    public final int getPostalCodeWidth() {
        return this.postalCodeWidth;
    }

    /* renamed from: component11$payments_core_release, reason: from getter */
    public final int getCardTouchBufferLimit() {
        return this.cardTouchBufferLimit;
    }

    /* renamed from: component12$payments_core_release, reason: from getter */
    public final int getDateStartPosition() {
        return this.dateStartPosition;
    }

    /* renamed from: component13$payments_core_release, reason: from getter */
    public final int getDateEndTouchBufferLimit() {
        return this.dateEndTouchBufferLimit;
    }

    /* renamed from: component14$payments_core_release, reason: from getter */
    public final int getCvcStartPosition() {
        return this.cvcStartPosition;
    }

    /* renamed from: component15$payments_core_release, reason: from getter */
    public final int getCvcEndTouchBufferLimit() {
        return this.cvcEndTouchBufferLimit;
    }

    /* renamed from: component16$payments_core_release, reason: from getter */
    public final int getPostalCodeStartPosition() {
        return this.postalCodeStartPosition;
    }

    /* renamed from: component2$payments_core_release, reason: from getter */
    public final int getCardWidth() {
        return this.cardWidth;
    }

    /* renamed from: component3$payments_core_release, reason: from getter */
    public final int getHiddenCardWidth() {
        return this.hiddenCardWidth;
    }

    /* renamed from: component4$payments_core_release, reason: from getter */
    public final int getPeekCardWidth() {
        return this.peekCardWidth;
    }

    /* renamed from: component5$payments_core_release, reason: from getter */
    public final int getCardDateSeparation() {
        return this.cardDateSeparation;
    }

    /* renamed from: component6$payments_core_release, reason: from getter */
    public final int getDateWidth() {
        return this.dateWidth;
    }

    /* renamed from: component7$payments_core_release, reason: from getter */
    public final int getDateCvcSeparation() {
        return this.dateCvcSeparation;
    }

    /* renamed from: component8$payments_core_release, reason: from getter */
    public final int getCvcWidth() {
        return this.cvcWidth;
    }

    /* renamed from: component9$payments_core_release, reason: from getter */
    public final int getCvcPostalCodeSeparation() {
        return this.cvcPostalCodeSeparation;
    }

    public final CardInputWidgetPlacement copy(int totalLengthInPixels, int cardWidth, int hiddenCardWidth, int peekCardWidth, int cardDateSeparation, int dateWidth, int dateCvcSeparation, int cvcWidth, int cvcPostalCodeSeparation, int postalCodeWidth, int cardTouchBufferLimit, int dateStartPosition, int dateEndTouchBufferLimit, int cvcStartPosition, int cvcEndTouchBufferLimit, int postalCodeStartPosition) {
        return new CardInputWidgetPlacement(totalLengthInPixels, cardWidth, hiddenCardWidth, peekCardWidth, cardDateSeparation, dateWidth, dateCvcSeparation, cvcWidth, cvcPostalCodeSeparation, postalCodeWidth, cardTouchBufferLimit, dateStartPosition, dateEndTouchBufferLimit, cvcStartPosition, cvcEndTouchBufferLimit, postalCodeStartPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CardInputWidgetPlacement)) {
            return false;
        }
        CardInputWidgetPlacement cardInputWidgetPlacement = (CardInputWidgetPlacement) other;
        return this.totalLengthInPixels == cardInputWidgetPlacement.totalLengthInPixels && this.cardWidth == cardInputWidgetPlacement.cardWidth && this.hiddenCardWidth == cardInputWidgetPlacement.hiddenCardWidth && this.peekCardWidth == cardInputWidgetPlacement.peekCardWidth && this.cardDateSeparation == cardInputWidgetPlacement.cardDateSeparation && this.dateWidth == cardInputWidgetPlacement.dateWidth && this.dateCvcSeparation == cardInputWidgetPlacement.dateCvcSeparation && this.cvcWidth == cardInputWidgetPlacement.cvcWidth && this.cvcPostalCodeSeparation == cardInputWidgetPlacement.cvcPostalCodeSeparation && this.postalCodeWidth == cardInputWidgetPlacement.postalCodeWidth && this.cardTouchBufferLimit == cardInputWidgetPlacement.cardTouchBufferLimit && this.dateStartPosition == cardInputWidgetPlacement.dateStartPosition && this.dateEndTouchBufferLimit == cardInputWidgetPlacement.dateEndTouchBufferLimit && this.cvcStartPosition == cardInputWidgetPlacement.cvcStartPosition && this.cvcEndTouchBufferLimit == cardInputWidgetPlacement.cvcEndTouchBufferLimit && this.postalCodeStartPosition == cardInputWidgetPlacement.postalCodeStartPosition;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.totalLengthInPixels * 31) + this.cardWidth) * 31) + this.hiddenCardWidth) * 31) + this.peekCardWidth) * 31) + this.cardDateSeparation) * 31) + this.dateWidth) * 31) + this.dateCvcSeparation) * 31) + this.cvcWidth) * 31) + this.cvcPostalCodeSeparation) * 31) + this.postalCodeWidth) * 31) + this.cardTouchBufferLimit) * 31) + this.dateStartPosition) * 31) + this.dateEndTouchBufferLimit) * 31) + this.cvcStartPosition) * 31) + this.cvcEndTouchBufferLimit) * 31) + this.postalCodeStartPosition;
    }

    public CardInputWidgetPlacement(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.totalLengthInPixels = i;
        this.cardWidth = i2;
        this.hiddenCardWidth = i3;
        this.peekCardWidth = i4;
        this.cardDateSeparation = i5;
        this.dateWidth = i6;
        this.dateCvcSeparation = i7;
        this.cvcWidth = i8;
        this.cvcPostalCodeSeparation = i9;
        this.postalCodeWidth = i10;
        this.cardTouchBufferLimit = i11;
        this.dateStartPosition = i12;
        this.dateEndTouchBufferLimit = i13;
        this.cvcStartPosition = i14;
        this.cvcEndTouchBufferLimit = i15;
        this.postalCodeStartPosition = i16;
    }

    public /* synthetic */ CardInputWidgetPlacement(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this((i17 & 1) != 0 ? 0 : i, (i17 & 2) != 0 ? 0 : i2, (i17 & 4) != 0 ? 0 : i3, (i17 & 8) != 0 ? 0 : i4, (i17 & 16) != 0 ? 0 : i5, (i17 & 32) != 0 ? 0 : i6, (i17 & 64) != 0 ? 0 : i7, (i17 & 128) != 0 ? 0 : i8, (i17 & 256) != 0 ? 0 : i9, (i17 & 512) != 0 ? 0 : i10, (i17 & 1024) != 0 ? 0 : i11, (i17 & 2048) != 0 ? 0 : i12, (i17 & 4096) != 0 ? 0 : i13, (i17 & 8192) != 0 ? 0 : i14, (i17 & 16384) != 0 ? 0 : i15, (i17 & 32768) != 0 ? 0 : i16);
    }

    public final int getTotalLengthInPixels$payments_core_release() {
        return this.totalLengthInPixels;
    }

    public final void setTotalLengthInPixels$payments_core_release(int i) {
        this.totalLengthInPixels = i;
    }

    public final int getCardWidth$payments_core_release() {
        return this.cardWidth;
    }

    public final void setCardWidth$payments_core_release(int i) {
        this.cardWidth = i;
    }

    public final int getHiddenCardWidth$payments_core_release() {
        return this.hiddenCardWidth;
    }

    public final void setHiddenCardWidth$payments_core_release(int i) {
        this.hiddenCardWidth = i;
    }

    public final int getPeekCardWidth$payments_core_release() {
        return this.peekCardWidth;
    }

    public final void setPeekCardWidth$payments_core_release(int i) {
        this.peekCardWidth = i;
    }

    public final int getCardDateSeparation$payments_core_release() {
        return this.cardDateSeparation;
    }

    public final void setCardDateSeparation$payments_core_release(int i) {
        this.cardDateSeparation = i;
    }

    public final int getDateWidth$payments_core_release() {
        return this.dateWidth;
    }

    public final void setDateWidth$payments_core_release(int i) {
        this.dateWidth = i;
    }

    public final int getDateCvcSeparation$payments_core_release() {
        return this.dateCvcSeparation;
    }

    public final void setDateCvcSeparation$payments_core_release(int i) {
        this.dateCvcSeparation = i;
    }

    public final int getCvcWidth$payments_core_release() {
        return this.cvcWidth;
    }

    public final void setCvcWidth$payments_core_release(int i) {
        this.cvcWidth = i;
    }

    public final int getCvcPostalCodeSeparation$payments_core_release() {
        return this.cvcPostalCodeSeparation;
    }

    public final void setCvcPostalCodeSeparation$payments_core_release(int i) {
        this.cvcPostalCodeSeparation = i;
    }

    public final int getPostalCodeWidth$payments_core_release() {
        return this.postalCodeWidth;
    }

    public final void setPostalCodeWidth$payments_core_release(int i) {
        this.postalCodeWidth = i;
    }

    public final int getCardTouchBufferLimit$payments_core_release() {
        return this.cardTouchBufferLimit;
    }

    public final void setCardTouchBufferLimit$payments_core_release(int i) {
        this.cardTouchBufferLimit = i;
    }

    public final int getDateStartPosition$payments_core_release() {
        return this.dateStartPosition;
    }

    public final void setDateStartPosition$payments_core_release(int i) {
        this.dateStartPosition = i;
    }

    public final int getDateEndTouchBufferLimit$payments_core_release() {
        return this.dateEndTouchBufferLimit;
    }

    public final void setDateEndTouchBufferLimit$payments_core_release(int i) {
        this.dateEndTouchBufferLimit = i;
    }

    public final int getCvcStartPosition$payments_core_release() {
        return this.cvcStartPosition;
    }

    public final void setCvcStartPosition$payments_core_release(int i) {
        this.cvcStartPosition = i;
    }

    public final int getCvcEndTouchBufferLimit$payments_core_release() {
        return this.cvcEndTouchBufferLimit;
    }

    public final void setCvcEndTouchBufferLimit$payments_core_release(int i) {
        this.cvcEndTouchBufferLimit = i;
    }

    public final int getPostalCodeStartPosition$payments_core_release() {
        return this.postalCodeStartPosition;
    }

    public final void setPostalCodeStartPosition$payments_core_release(int i) {
        this.postalCodeStartPosition = i;
    }

    private final /* synthetic */ int getCardPeekDateStartMargin() {
        return this.peekCardWidth + this.cardDateSeparation;
    }

    private final /* synthetic */ int getCardPeekCvcStartMargin() {
        return getCardPeekDateStartMargin() + this.dateWidth + this.dateCvcSeparation;
    }

    private final /* synthetic */ int getCardPeekPostalCodeStartMargin() {
        return getCardPeekCvcStartMargin() + this.cvcWidth + this.cvcPostalCodeSeparation;
    }

    public final /* synthetic */ int getDateStartMargin$payments_core_release(boolean isFullCard) {
        if (isFullCard) {
            return this.cardWidth + this.cardDateSeparation;
        }
        return getCardPeekDateStartMargin();
    }

    public final /* synthetic */ int getCvcStartMargin$payments_core_release(boolean isFullCard) {
        if (isFullCard) {
            return this.totalLengthInPixels;
        }
        return getCardPeekCvcStartMargin();
    }

    public final /* synthetic */ int getPostalCodeStartMargin$payments_core_release(boolean isFullCard) {
        if (isFullCard) {
            return this.totalLengthInPixels;
        }
        return getCardPeekPostalCodeStartMargin();
    }

    public final /* synthetic */ void updateSpacing$payments_core_release(boolean isShowingFullCard, boolean postalCodeEnabled, int frameStart, int frameWidth) {
        if (isShowingFullCard) {
            int minimalValueIfNegative = toMinimalValueIfNegative((frameWidth - this.cardWidth) - this.dateWidth);
            this.cardDateSeparation = minimalValueIfNegative;
            int i = this.cardWidth;
            this.cardTouchBufferLimit = frameStart + i + (minimalValueIfNegative / 2);
            this.dateStartPosition = frameStart + i + minimalValueIfNegative;
            return;
        }
        if (postalCodeEnabled) {
            int i2 = frameWidth * 3;
            int minimalValueIfNegative2 = toMinimalValueIfNegative(((i2 / 10) - this.peekCardWidth) - (this.dateWidth / 4));
            this.cardDateSeparation = minimalValueIfNegative2;
            int minimalValueIfNegative3 = toMinimalValueIfNegative(((((i2 / 5) - this.peekCardWidth) - minimalValueIfNegative2) - this.dateWidth) - this.cvcWidth);
            this.dateCvcSeparation = minimalValueIfNegative3;
            int minimalValueIfNegative4 = toMinimalValueIfNegative((((((frameWidth - this.peekCardWidth) - this.cardDateSeparation) - this.dateWidth) - this.cvcWidth) - minimalValueIfNegative3) - this.postalCodeWidth);
            this.cvcPostalCodeSeparation = minimalValueIfNegative4;
            int i3 = frameStart + this.peekCardWidth + this.cardDateSeparation;
            this.cardTouchBufferLimit = i3 / 3;
            this.dateStartPosition = i3;
            int i4 = i3 + this.dateWidth + this.dateCvcSeparation;
            this.dateEndTouchBufferLimit = i4 / 3;
            this.cvcStartPosition = i4;
            int i5 = i4 + this.cvcWidth + minimalValueIfNegative4;
            this.cvcEndTouchBufferLimit = i5 / 3;
            this.postalCodeStartPosition = i5;
            return;
        }
        int minimalValueIfNegative5 = toMinimalValueIfNegative(((frameWidth / 2) - this.peekCardWidth) - (this.dateWidth / 2));
        this.cardDateSeparation = minimalValueIfNegative5;
        int minimalValueIfNegative6 = toMinimalValueIfNegative((((frameWidth - this.peekCardWidth) - minimalValueIfNegative5) - this.dateWidth) - this.cvcWidth);
        this.dateCvcSeparation = minimalValueIfNegative6;
        int i6 = this.peekCardWidth;
        int i7 = this.cardDateSeparation;
        this.cardTouchBufferLimit = frameStart + i6 + (i7 / 2);
        int i8 = frameStart + i6 + i7;
        this.dateStartPosition = i8;
        int i9 = this.dateWidth;
        this.dateEndTouchBufferLimit = i8 + i9 + (minimalValueIfNegative6 / 2);
        this.cvcStartPosition = i8 + i9 + minimalValueIfNegative6;
    }

    public final CardInputWidget.Field getFocusField$payments_core_release(int touchX, int frameStart, boolean isShowingFullCard, boolean postalCodeEnabled) {
        if (isShowingFullCard) {
            if (touchX < frameStart + this.cardWidth) {
                return null;
            }
            if (touchX < this.cardTouchBufferLimit) {
                return CardInputWidget.Field.Number;
            }
            if (touchX < this.dateStartPosition) {
                return CardInputWidget.Field.Expiry;
            }
            return null;
        }
        if (postalCodeEnabled) {
            if (touchX < frameStart + this.peekCardWidth) {
                return null;
            }
            if (touchX < this.cardTouchBufferLimit) {
                return CardInputWidget.Field.Number;
            }
            int i = this.dateStartPosition;
            if (touchX < i) {
                return CardInputWidget.Field.Expiry;
            }
            if (touchX < i + this.dateWidth) {
                return null;
            }
            if (touchX < this.dateEndTouchBufferLimit) {
                return CardInputWidget.Field.Expiry;
            }
            int i2 = this.cvcStartPosition;
            if (touchX < i2) {
                return CardInputWidget.Field.Cvc;
            }
            if (touchX < i2 + this.cvcWidth) {
                return null;
            }
            if (touchX < this.cvcEndTouchBufferLimit) {
                return CardInputWidget.Field.Cvc;
            }
            if (touchX < this.postalCodeStartPosition) {
                return CardInputWidget.Field.PostalCode;
            }
            return null;
        }
        if (touchX < frameStart + this.peekCardWidth) {
            return null;
        }
        if (touchX < this.cardTouchBufferLimit) {
            return CardInputWidget.Field.Number;
        }
        int i3 = this.dateStartPosition;
        if (touchX < i3) {
            return CardInputWidget.Field.Expiry;
        }
        if (touchX < i3 + this.dateWidth) {
            return null;
        }
        if (touchX < this.dateEndTouchBufferLimit) {
            return CardInputWidget.Field.Expiry;
        }
        if (touchX < this.cvcStartPosition) {
            return CardInputWidget.Field.Cvc;
        }
        return null;
    }

    public String toString() {
        return Intrinsics.stringPlus("\n            TotalLengthInPixels = " + this.totalLengthInPixels + "\n            CardWidth = " + this.cardWidth + "\n            HiddenCardWidth = " + this.hiddenCardWidth + "\n            PeekCardWidth = " + this.peekCardWidth + "\n            CardDateSeparation = " + this.cardDateSeparation + "\n            DateWidth = " + this.dateWidth + "\n            DateCvcSeparation = " + this.dateCvcSeparation + "\n            CvcWidth = " + this.cvcWidth + "\n            CvcPostalCodeSeparation = " + this.cvcPostalCodeSeparation + "\n            PostalCodeWidth: " + this.postalCodeWidth + "\n            ", "\n            Touch Buffer Data:\n            CardTouchBufferLimit = " + this.cardTouchBufferLimit + "\n            DateStartPosition = " + this.dateStartPosition + "\n            DateEndTouchBufferLimit = " + this.dateEndTouchBufferLimit + "\n            CvcStartPosition = " + this.cvcStartPosition + "\n            CvcEndTouchBufferLimit = " + this.cvcEndTouchBufferLimit + "\n            PostalCodeStartPosition = " + this.postalCodeStartPosition + "\n            ");
    }

    /* compiled from: CardInputWidgetPlacement.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/view/CardInputWidgetPlacement$Companion;", "", "()V", "MIN_SEPARATION_IN_PX", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes4.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
