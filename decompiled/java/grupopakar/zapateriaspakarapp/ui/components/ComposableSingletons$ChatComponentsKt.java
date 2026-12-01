package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: ChatComponents.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$ChatComponentsKt {
    public static final ComposableSingletons$ChatComponentsKt INSTANCE = new ComposableSingletons$ChatComponentsKt();
    private static Function2<Composer, Integer, Unit> lambda$1735375425 = ComposableLambdaKt.composableLambdaInstance(1735375425, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ChatComponentsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1735375425$lambda$0;
            lambda_1735375425$lambda$0 = ComposableSingletons$ChatComponentsKt.lambda_1735375425$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1735375425$lambda$0;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1735375425$composeApp_release() {
        return lambda$1735375425;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1735375425$lambda$0(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1735375425, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ChatComponentsKt.lambda$1735375425.<anonymous> (ChatComponents.kt:119)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_numero_pregunta, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
