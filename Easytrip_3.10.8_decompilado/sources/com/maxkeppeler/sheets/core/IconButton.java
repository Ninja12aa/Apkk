package com.maxkeppeler.sheets.core;

import android.graphics.drawable.Drawable;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconButton.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001b\b\u0016\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\nB\u0007\b\u0000¢\u0006\u0002\u0010\u000bJ#\u0010\u0016\u001a\u00020\u00182\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\u0004\u0018\u0001`\u0019H\u0000¢\u0006\u0002\b\u001eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0007R\"\u0010\b\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0000@\u0000X\u0081\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R(\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017j\u0004\u0018\u0001`\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/maxkeppeler/sheets/core/IconButton;", "", "drawableRes", "", "(I)V", "drawable", "Landroid/graphics/drawable/Drawable;", "(Landroid/graphics/drawable/Drawable;)V", "drawableColor", "(II)V", "(Landroid/graphics/drawable/Drawable;I)V", "()V", "getDrawable$core", "()Landroid/graphics/drawable/Drawable;", "setDrawable$core", "getDrawableColor$core", "()Ljava/lang/Integer;", "setDrawableColor$core", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getDrawableRes$core", "setDrawableRes$core", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function0;", "", "Lcom/maxkeppeler/sheets/core/ClickListener;", "getListener$core", "()Lkotlin/jvm/functions/Function0;", "setListener$core", "(Lkotlin/jvm/functions/Function0;)V", "listener$core", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class IconButton {
    private Drawable drawable;
    private Integer drawableColor;
    private Integer drawableRes;
    private Function0<Unit> listener;

    public IconButton() {
    }

    public final Function0<Unit> getListener$core() {
        return this.listener;
    }

    public final void setListener$core(Function0<Unit> function0) {
        this.listener = function0;
    }

    /* renamed from: getDrawableRes$core, reason: from getter */
    public final Integer getDrawableRes() {
        return this.drawableRes;
    }

    public final void setDrawableRes$core(Integer num) {
        this.drawableRes = num;
    }

    /* renamed from: getDrawable$core, reason: from getter */
    public final Drawable getDrawable() {
        return this.drawable;
    }

    public final void setDrawable$core(Drawable drawable) {
        this.drawable = drawable;
    }

    /* renamed from: getDrawableColor$core, reason: from getter */
    public final Integer getDrawableColor() {
        return this.drawableColor;
    }

    public final void setDrawableColor$core(Integer num) {
        this.drawableColor = num;
    }

    public IconButton(int i) {
        this();
        this.drawableRes = Integer.valueOf(i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconButton(Drawable drawable) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
    }

    public IconButton(int i, int i2) {
        this();
        this.drawableRes = Integer.valueOf(i);
        this.drawableColor = Integer.valueOf(i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IconButton(Drawable drawable, int i) {
        this();
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
        this.drawableColor = Integer.valueOf(i);
    }

    public final void listener$core(Function0<Unit> listener) {
        this.listener = listener;
    }
}
