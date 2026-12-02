package com.stripe.android.ui.core.elements;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AfterpayClearpayElementUI.kt */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ComposableSingletons$AfterpayClearpayElementUIKt {
    public static final ComposableSingletons$AfterpayClearpayElementUIKt INSTANCE = new ComposableSingletons$AfterpayClearpayElementUIKt();

    /* renamed from: lambda-1, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f26lambda1 = ComposableLambdaKt.composableLambdaInstance(-985532410, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.ComposableSingletons$AfterpayClearpayElementUIKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer composer, int i) {
            long m1495getBlack0d7_KjU;
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            if (((i & 81) ^ 16) != 0 || !composer.getSkipping()) {
                Modifier m413padding3ABfNKs = PaddingKt.m413padding3ABfNKs(Modifier.INSTANCE, Dp.m3412constructorimpl(0));
                TextStyle textStyle = new TextStyle(0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 0L, null, 262139, null);
                if (DarkThemeKt.isSystemInDarkTheme(composer, 0)) {
                    m1495getBlack0d7_KjU = Color.INSTANCE.m1501getLightGray0d7_KjU();
                } else {
                    m1495getBlack0d7_KjU = Color.INSTANCE.m1495getBlack0d7_KjU();
                }
                TextKt.m1077TextfLXpl1I("ⓘ", m413padding3ABfNKs, m1495getBlack0d7_KjU, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, textStyle, composer, 54, 0, 32760);
                return;
            }
            composer.skipToGroupEnd();
        }
    });

    /* renamed from: getLambda-1$payments_ui_core_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m4656getLambda1$payments_ui_core_release() {
        return f26lambda1;
    }
}
