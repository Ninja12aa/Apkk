package com.grupopakar.zapateriaspakarapp.utils;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* compiled from: PhoneFormat.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/utils/PhoneFormat;", "Landroidx/compose/ui/text/input/VisualTransformation;", "<init>", "()V", "filter", "Landroidx/compose/ui/text/input/TransformedText;", "text", "Landroidx/compose/ui/text/AnnotatedString;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PhoneFormat implements VisualTransformation {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public TransformedText filter(AnnotatedString text) {
        Intrinsics.checkNotNullParameter(text, "text");
        final String take = StringsKt.take(text.getText(), 10);
        StringBuilder sb = new StringBuilder();
        String str = take;
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i2 + 1;
            sb.append(str.charAt(i));
            if ((i2 == 2 || i2 == 5) && i2 < StringsKt.getLastIndex(str)) {
                sb.append("-");
            }
            i++;
            i2 = i3;
        }
        final String sb2 = sb.toString();
        return new TransformedText(new AnnotatedString(sb2, null, 2, null), new OffsetMapping() { // from class: com.grupopakar.zapateriaspakarapp.utils.PhoneFormat$filter$offsetMapping$1
            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int originalToTransformed(int offset) {
                return offset <= 3 ? offset : offset <= 6 ? offset + 1 : RangesKt.coerceAtMost(offset + 2, sb2.length());
            }

            @Override // androidx.compose.ui.text.input.OffsetMapping
            public int transformedToOriginal(int offset) {
                return offset <= 3 ? offset : offset <= 7 ? offset - 1 : RangesKt.coerceAtMost(offset - 2, take.length());
            }
        });
    }
}
