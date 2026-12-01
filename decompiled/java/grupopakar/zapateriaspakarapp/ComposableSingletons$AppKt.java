package com.grupopakar.zapateriaspakarapp;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.MenuKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: App.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AppKt {
    public static final ComposableSingletons$AppKt INSTANCE = new ComposableSingletons$AppKt();
    private static Function2<Composer, Integer, Unit> lambda$427350261 = ComposableLambdaKt.composableLambdaInstance(427350261, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_427350261$lambda$0;
            lambda_427350261$lambda$0 = ComposableSingletons$AppKt.lambda_427350261$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_427350261$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1278606877 = ComposableLambdaKt.composableLambdaInstance(1278606877, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1278606877$lambda$1;
            lambda_1278606877$lambda$1 = ComposableSingletons$AppKt.lambda_1278606877$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1278606877$lambda$1;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$1109980596 = ComposableLambdaKt.composableLambdaInstance(1109980596, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1109980596$lambda$2;
            lambda_1109980596$lambda$2 = ComposableSingletons$AppKt.lambda_1109980596$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1109980596$lambda$2;
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$1109980596$composeApp_release() {
        return lambda$1109980596;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1278606877$composeApp_release() {
        return lambda$1278606877;
    }

    public final Function2<Composer, Integer, Unit> getLambda$427350261$composeApp_release() {
        return lambda$427350261;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_427350261$lambda$0(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(427350261, i, -1, "com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt.lambda$427350261.<anonymous> (App.kt:279)");
            }
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_bag(Res.drawable.INSTANCE), composer, 0), (String) null, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1278606877$lambda$1(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1278606877, i, -1, "com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt.lambda$1278606877.<anonymous> (App.kt:298)");
            }
            IconKt.m2260Iconww6aTOc(MenuKt.getMenu(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1109980596$lambda$2(Composer composer, int i) {
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1109980596, i, -1, "com.grupopakar.zapateriaspakarapp.ComposableSingletons$AppKt.lambda$1109980596.<anonymous> (App.kt:314)");
            }
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_back(Res.drawable.INSTANCE), composer, 0), (String) null, (Modifier) null, ColorsApp.INSTANCE.m8380getGray30d7_KjU(), composer, 3120, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
