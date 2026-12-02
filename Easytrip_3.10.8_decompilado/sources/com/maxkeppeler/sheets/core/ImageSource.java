package com.maxkeppeler.sheets.core;

import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageSource.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eJ#\u0010\u0013\u001a\u00020\u00062\u001b\u0010\u0003\u001a\u0017\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007¢\u0006\u0002\b\bR3\u0010\u0003\u001a\u001b\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004j\u0004\u0018\u0001`\u0007¢\u0006\u0002\b\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/maxkeppeler/sheets/core/ImageSource;", "", "()V", "imageViewBuilder", "Lkotlin/Function1;", "Landroidx/appcompat/widget/AppCompatImageView;", "", "Lcom/maxkeppeler/sheets/core/ImageViewBuilder;", "Lkotlin/ExtensionFunctionType;", "getImageViewBuilder$core", "()Lkotlin/jvm/functions/Function1;", "setImageViewBuilder$core", "(Lkotlin/jvm/functions/Function1;)V", "ratio", "Lcom/maxkeppeler/sheets/core/Ratio;", "getRatio$core", "()Lcom/maxkeppeler/sheets/core/Ratio;", "setRatio$core", "(Lcom/maxkeppeler/sheets/core/Ratio;)V", "setupImageView", "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public abstract class ImageSource {
    private Function1<? super AppCompatImageView, Unit> imageViewBuilder;
    private Ratio ratio;

    public final Function1<AppCompatImageView, Unit> getImageViewBuilder$core() {
        return this.imageViewBuilder;
    }

    public final void setImageViewBuilder$core(Function1<? super AppCompatImageView, Unit> function1) {
        this.imageViewBuilder = function1;
    }

    /* renamed from: getRatio$core, reason: from getter */
    public final Ratio getRatio() {
        return this.ratio;
    }

    public final void setRatio$core(Ratio ratio) {
        this.ratio = ratio;
    }

    public final void setupImageView(Function1<? super AppCompatImageView, Unit> imageViewBuilder) {
        Intrinsics.checkNotNullParameter(imageViewBuilder, "imageViewBuilder");
        this.imageViewBuilder = imageViewBuilder;
    }

    public final void ratio(Ratio ratio) {
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        this.ratio = ratio;
    }
}
