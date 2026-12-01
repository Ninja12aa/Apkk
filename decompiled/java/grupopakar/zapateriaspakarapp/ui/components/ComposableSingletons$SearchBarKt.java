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
import androidx.compose.ui.unit.TextUnitKt;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: SearchBar.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$SearchBarKt {
    public static final ComposableSingletons$SearchBarKt INSTANCE = new ComposableSingletons$SearchBarKt();

    /* renamed from: lambda$-1876157036, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f89lambda$1876157036 = ComposableLambdaKt.composableLambdaInstance(-1876157036, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$SearchBarKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1876157036$lambda$0;
            lambda__1876157036$lambda$0 = ComposableSingletons$SearchBarKt.lambda__1876157036$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1876157036$lambda$0;
        }
    });

    /* renamed from: lambda$-1380748096, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f88lambda$1380748096 = ComposableLambdaKt.composableLambdaInstance(-1380748096, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$SearchBarKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__1380748096$lambda$1;
            lambda__1380748096$lambda$1 = ComposableSingletons$SearchBarKt.lambda__1380748096$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda__1380748096$lambda$1;
        }
    });

    /* renamed from: getLambda$-1380748096$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8444getLambda$1380748096$composeApp_release() {
        return f88lambda$1380748096;
    }

    /* renamed from: getLambda$-1876157036$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8445getLambda$1876157036$composeApp_release() {
        return f89lambda$1876157036;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1876157036$lambda$0(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1876157036, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$SearchBarKt.lambda$-1876157036.<anonymous> (SearchBar.kt:43)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_buscar_pakar, (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1380748096$lambda$1(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1380748096, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$SearchBarKt.lambda$-1380748096.<anonymous> (SearchBar.kt:105)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_buscar_tienda, (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3462, 0, 131058);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
