package com.stripe.android.ui.core.elements;

import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.res.ColorResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StaticTextElementUI.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"StaticElementUI", "", "element", "Lcom/stripe/android/ui/core/elements/StaticTextElement;", "(Lcom/stripe/android/ui/core/elements/StaticTextElement;Landroidx/compose/runtime/Composer;I)V", "payments-ui-core_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StaticTextElementUIKt {
    public static final void StaticElementUI(final StaticTextElement element, Composer composer, final int i) {
        int i2;
        long m1495getBlack0d7_KjU;
        Intrinsics.checkNotNullParameter(element, "element");
        Composer startRestartGroup = composer.startRestartGroup(-612221743);
        ComposerKt.sourceInformation(startRestartGroup, "C(StaticElementUI)");
        if ((i & 14) == 0) {
            i2 = (startRestartGroup.changed(element) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 & 11) ^ 2) != 0 || !startRestartGroup.getSkipping()) {
            int stringResId = element.getStringResId();
            String merchantName = element.getMerchantName();
            if (merchantName == null) {
                merchantName = "";
            }
            String stringResource = StringResources_androidKt.stringResource(stringResId, new Object[]{merchantName}, startRestartGroup, 64);
            long sp = TextUnitKt.getSp(element.getFontSizeSp());
            long sp2 = TextUnitKt.getSp(element.getLetterSpacingSp());
            Modifier semantics = SemanticsModifierKt.semantics(PaddingKt.m415paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m3412constructorimpl(8), 1, null), true, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: com.stripe.android.ui.core.elements.StaticTextElementUIKt$StaticElementUI$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SemanticsPropertyReceiver semantics2) {
                    Intrinsics.checkNotNullParameter(semantics2, "$this$semantics");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    invoke2(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }
            });
            startRestartGroup.startReplaceableGroup(-612221336);
            if (element.getColor() != null) {
                startRestartGroup.startReplaceableGroup(-612221292);
                m1495getBlack0d7_KjU = ColorResources_androidKt.colorResource(element.getColor().intValue(), startRestartGroup, 0);
                startRestartGroup.endReplaceableGroup();
            } else {
                startRestartGroup.startReplaceableGroup(-612221219);
                boolean isSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(startRestartGroup, 0);
                startRestartGroup.endReplaceableGroup();
                if (isSystemInDarkTheme) {
                    m1495getBlack0d7_KjU = Color.INSTANCE.m1501getLightGray0d7_KjU();
                } else {
                    m1495getBlack0d7_KjU = Color.INSTANCE.m1495getBlack0d7_KjU();
                }
            }
            startRestartGroup.endReplaceableGroup();
            TextKt.m1077TextfLXpl1I(stringResource, semantics, m1495getBlack0d7_KjU, sp, null, null, null, sp2, null, null, 0L, 0, false, 0, null, null, startRestartGroup, 0, 0, 65392);
        } else {
            startRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
            return;
        }
        endRestartGroup.updateScope(new Function2<Composer, Integer, Unit>() { // from class: com.stripe.android.ui.core.elements.StaticTextElementUIKt$StaticElementUI$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                invoke(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer composer2, int i3) {
                StaticTextElementUIKt.StaticElementUI(StaticTextElement.this, composer2, i | 1);
            }
        });
    }
}
