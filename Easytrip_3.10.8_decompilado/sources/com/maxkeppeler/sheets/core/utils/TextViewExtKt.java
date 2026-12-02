package com.maxkeppeler.sheets.core.utils;

import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TextViewExt.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"widthByLength", "", "Landroid/widget/TextView;", "length", "", "core"}, k = 2, mv = {1, 4, 2})
/* loaded from: classes5.dex */
public final class TextViewExtKt {
    public static final void widthByLength(TextView widthByLength, int i) {
        Intrinsics.checkNotNullParameter(widthByLength, "$this$widthByLength");
        widthByLength.setMaxEms(i);
        widthByLength.setMinEms(i);
    }
}
