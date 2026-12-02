package com.maxkeppeler.sheets.options;

import android.graphics.drawable.Drawable;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Option.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u0019\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eB\u0017\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fB\u001b\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010B=\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u0016B=\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u0017B;\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u0018B?\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u0019B=\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001bB=\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001cB;\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001dB?\b\u0016\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001eB5\b\u0016\u0012\b\b\u0001\u0010\r\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010\u001fB/\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015¢\u0006\u0002\u0010 B\u0007\b\u0000¢\u0006\u0002\u0010!J\u0010\u0010#\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020\u0003J\u0010\u0010'\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020\u0003J\u0010\u0010)\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020\u0003J\u0010\u0010+\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020\u0003J\u0010\u0010-\u001a\u00020\u00002\b\b\u0001\u0010A\u001a\u00020\u0003J\u0010\u0010/\u001a\u00020\u00002\b\b\u0001\u0010B\u001a\u00020\u0003J\u0006\u0010C\u001a\u00020\u0000J\u000e\u00102\u001a\u00020\u00002\u0006\u00102\u001a\u000201J\u0006\u0010D\u001a\u00020\u0000J\u000e\u0010:\u001a\u00020\u00002\u0006\u0010:\u001a\u000201R&\u0010#\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R&\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b(\u0010%R&\u0010)\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b*\u0010%R&\u0010+\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b,\u0010%R&\u0010-\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b.\u0010%R&\u0010/\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b0\u0010%R\u001e\u00102\u001a\u0002012\u0006\u0010\"\u001a\u000201@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\"\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\"\u001a\u0004\u0018\u00010\f@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u00106R&\u0010\b\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b7\u0010%R:\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u00152\u0014\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013j\u0004\u0018\u0001`\u0015@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u001e\u0010:\u001a\u0002012\u0006\u0010\"\u001a\u000201@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b;\u00104R\"\u0010\u0011\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R&\u0010\u001a\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b>\u0010%R\"\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\"\u001a\u0004\u0018\u00010\u0006@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b?\u0010=R&\u0010\r\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00038\u0000@BX\u0081\u000e¢\u0006\n\n\u0002\u0010&\u001a\u0004\b@\u0010%¨\u0006E"}, d2 = {"Lcom/maxkeppeler/sheets/options/Option;", "", "textRes", "", "(I)V", "text", "", "(Ljava/lang/String;)V", "drawableRes", "titleText", "(ILjava/lang/String;)V", "drawable", "Landroid/graphics/drawable/Drawable;", "titleTextRes", "(Landroid/graphics/drawable/Drawable;I)V", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;)V", "(II)V", "subtitleText", "longClickListener", "Lkotlin/Function0;", "", "Lcom/maxkeppeler/sheets/options/OptionLongClickListener;", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "(Landroid/graphics/drawable/Drawable;ILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "(IILjava/lang/String;Lkotlin/jvm/functions/Function0;)V", "subtitleTextRes", "(ILjava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "(Landroid/graphics/drawable/Drawable;ILjava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "(IILjava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "(ILjava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "()V", "<set-?>", "defaultIconColor", "getDefaultIconColor$options", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "defaultIconColorRes", "getDefaultIconColorRes$options", "defaultSubtitleColor", "getDefaultSubtitleColor$options", "defaultSubtitleColorRes", "getDefaultSubtitleColorRes$options", "defaultTitleColor", "getDefaultTitleColor$options", "defaultTitleColorRes", "getDefaultTitleColorRes$options", "", "disabled", "getDisabled$options", "()Z", "getDrawable$options", "()Landroid/graphics/drawable/Drawable;", "getDrawableRes$options", "getLongClickListener$options", "()Lkotlin/jvm/functions/Function0;", "selected", "getSelected$options", "getSubtitleText$options", "()Ljava/lang/String;", "getSubtitleTextRes$options", "getTitleText$options", "getTitleTextRes$options", "color", "colorRes", "disable", "select", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class Option {
    private Integer defaultIconColor;
    private Integer defaultIconColorRes;
    private Integer defaultSubtitleColor;
    private Integer defaultSubtitleColorRes;
    private Integer defaultTitleColor;
    private Integer defaultTitleColorRes;
    private boolean disabled;
    private Drawable drawable;
    private Integer drawableRes;
    private Function0<Unit> longClickListener;
    private boolean selected;
    private String subtitleText;
    private Integer subtitleTextRes;
    private String titleText;
    private Integer titleTextRes;

    public Option() {
    }

    /* renamed from: getDrawable$options, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    /* renamed from: getDrawableRes$options, reason: from getter */
    public final Integer getDrawableRes() {
        return this.drawableRes;
    }

    /* renamed from: getTitleText$options, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    /* renamed from: getTitleTextRes$options, reason: from getter */
    public final Integer getTitleTextRes() {
        return this.titleTextRes;
    }

    /* renamed from: getSubtitleText$options, reason: from getter */
    public final String getSubtitleText() {
        return this.subtitleText;
    }

    /* renamed from: getSubtitleTextRes$options, reason: from getter */
    public final Integer getSubtitleTextRes() {
        return this.subtitleTextRes;
    }

    /* renamed from: getDefaultIconColorRes$options, reason: from getter */
    public final Integer getDefaultIconColorRes() {
        return this.defaultIconColorRes;
    }

    /* renamed from: getDefaultIconColor$options, reason: from getter */
    public final Integer getDefaultIconColor() {
        return this.defaultIconColor;
    }

    /* renamed from: getDefaultTitleColorRes$options, reason: from getter */
    public final Integer getDefaultTitleColorRes() {
        return this.defaultTitleColorRes;
    }

    /* renamed from: getDefaultTitleColor$options, reason: from getter */
    public final Integer getDefaultTitleColor() {
        return this.defaultTitleColor;
    }

    /* renamed from: getDefaultSubtitleColorRes$options, reason: from getter */
    public final Integer getDefaultSubtitleColorRes() {
        return this.defaultSubtitleColorRes;
    }

    /* renamed from: getDefaultSubtitleColor$options, reason: from getter */
    public final Integer getDefaultSubtitleColor() {
        return this.defaultSubtitleColor;
    }

    /* renamed from: getSelected$options, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* renamed from: getDisabled$options, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    public final Function0<Unit> getLongClickListener$options() {
        return this.longClickListener;
    }

    public Option(int i) {
        this();
        this.titleTextRes = Integer.valueOf(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(String text) {
        this();
        Intrinsics.checkNotNullParameter(text, "text");
        this.titleText = text;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(int i, String titleText) {
        this();
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawableRes = Integer.valueOf(i);
        this.titleText = titleText;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, int i) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
        this.titleTextRes = Integer.valueOf(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, String titleText) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawable = drawable;
        this.titleText = titleText;
    }

    public Option(int i, int i2) {
        this();
        this.drawableRes = Integer.valueOf(i);
        this.titleTextRes = Integer.valueOf(i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(int i, String str, String str2, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, (Function0<Unit>) function0);
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(int i, String titleText, String str, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawableRes = Integer.valueOf(i);
        this.titleText = titleText;
        this.subtitleText = str;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(Drawable drawable, int i, String str, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i, str, (Function0<Unit>) function0);
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, int i, String str, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
        this.titleTextRes = Integer.valueOf(i);
        this.subtitleText = str;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(Drawable drawable, String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, str, str2, (Function0<Unit>) function0);
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, String titleText, String str, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawable = drawable;
        this.titleText = titleText;
        this.subtitleText = str;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(int i, int i2, String str, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, str, (Function0<Unit>) function0);
        if ((i3 & 4) != 0) {
            str = null;
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
    }

    public Option(int i, int i2, String str, Function0<Unit> function0) {
        this();
        this.drawableRes = Integer.valueOf(i);
        this.titleTextRes = Integer.valueOf(i2);
        this.subtitleText = str;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(int i, String str, Integer num, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, num, (Function0<Unit>) function0);
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(int i, String titleText, Integer num, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawableRes = Integer.valueOf(i);
        this.titleText = titleText;
        this.subtitleTextRes = num;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(Drawable drawable, int i, Integer num, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, i, num, (Function0<Unit>) function0);
        if ((i2 & 4) != 0) {
            num = null;
        }
        if ((i2 & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, int i, Integer num, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
        this.titleTextRes = Integer.valueOf(i);
        this.subtitleTextRes = num;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(Drawable drawable, String str, Integer num, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(drawable, str, num, (Function0<Unit>) function0);
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(Drawable drawable, String titleText, Integer num, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.drawable = drawable;
        this.titleText = titleText;
        this.subtitleTextRes = num;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(int i, int i2, Integer num, Function0 function0, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, num, (Function0<Unit>) function0);
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            function0 = null;
        }
    }

    public Option(int i, int i2, Integer num, Function0<Unit> function0) {
        this();
        this.drawableRes = Integer.valueOf(i);
        this.titleTextRes = Integer.valueOf(i2);
        this.subtitleTextRes = num;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(int i, Integer num, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, num, (Function0<Unit>) function0);
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            function0 = null;
        }
    }

    public Option(int i, Integer num, Function0<Unit> function0) {
        this();
        this.titleTextRes = Integer.valueOf(i);
        this.subtitleTextRes = num;
        this.longClickListener = function0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Option(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (Function0<Unit>) function0);
        if ((i & 4) != 0) {
            function0 = null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(String titleText, String subtitleText, Function0<Unit> function0) {
        this();
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(subtitleText, "subtitleText");
        this.titleText = titleText;
        this.subtitleText = subtitleText;
        this.longClickListener = function0;
    }

    public final Option select() {
        this.selected = true;
        return this;
    }

    public final Option selected(boolean selected) {
        this.selected = selected;
        return this;
    }

    public final Option disable() {
        this.disabled = true;
        return this;
    }

    public final Option disabled(boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public final Option defaultIconColor(int color) {
        this.defaultIconColor = Integer.valueOf(color);
        return this;
    }

    public final Option defaultIconColorRes(int colorRes) {
        this.defaultIconColorRes = Integer.valueOf(colorRes);
        return this;
    }

    public final Option defaultTitleColor(int color) {
        this.defaultTitleColor = Integer.valueOf(color);
        return this;
    }

    public final Option defaultTitleColorRes(int colorRes) {
        this.defaultTitleColorRes = Integer.valueOf(colorRes);
        return this;
    }

    public final Option defaultSubtitleColor(int color) {
        this.defaultSubtitleColor = Integer.valueOf(color);
        return this;
    }

    public final Option defaultSubtitleColorRes(int colorRes) {
        this.defaultSubtitleColorRes = Integer.valueOf(colorRes);
        return this;
    }
}
