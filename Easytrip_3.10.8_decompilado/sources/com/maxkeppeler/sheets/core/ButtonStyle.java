package com.maxkeppeler.sheets.core;

import com.maxkeppeler.sheets.R;
import com.onesignal.common.modeling.ModelChangeTags;
import kotlin.Metadata;

/* compiled from: ButtonStyle.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/maxkeppeler/sheets/core/ButtonStyle;", "", "styleRes", "", "(Ljava/lang/String;II)V", "getStyleRes", "()I", "TEXT", "OUTLINED", ModelChangeTags.NORMAL, "core"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public enum ButtonStyle {
    TEXT(R.attr.materialButtonOutlinedStyle),
    OUTLINED(R.attr.materialButtonOutlinedStyle),
    NORMAL(R.attr.materialButtonStyle);

    private final int styleRes;

    ButtonStyle(int i) {
        this.styleRes = i;
    }

    public final int getStyleRes() {
        return this.styleRes;
    }
}
