package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: InvoicingScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$InvoicingScreenKt {
    public static final ComposableSingletons$InvoicingScreenKt INSTANCE = new ComposableSingletons$InvoicingScreenKt();
    private static Function2<Composer, Integer, Unit> lambda$1490961869 = ComposableLambdaKt.composableLambdaInstance(1490961869, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_1490961869$lambda$0;
            lambda_1490961869$lambda$0 = ComposableSingletons$InvoicingScreenKt.lambda_1490961869$lambda$0((Composer) obj, ((Integer) obj2).intValue());
            return lambda_1490961869$lambda$0;
        }
    });
    private static Function2<Composer, Integer, Unit> lambda$372781356 = ComposableLambdaKt.composableLambdaInstance(372781356, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda_372781356$lambda$1;
            lambda_372781356$lambda$1 = ComposableSingletons$InvoicingScreenKt.lambda_372781356$lambda$1((Composer) obj, ((Integer) obj2).intValue());
            return lambda_372781356$lambda$1;
        }
    });

    /* renamed from: lambda$-745399157, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f76lambda$745399157 = ComposableLambdaKt.composableLambdaInstance(-745399157, false, new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Unit lambda__745399157$lambda$2;
            lambda__745399157$lambda$2 = ComposableSingletons$InvoicingScreenKt.lambda__745399157$lambda$2((Composer) obj, ((Integer) obj2).intValue());
            return lambda__745399157$lambda$2;
        }
    });

    /* renamed from: getLambda$-745399157$composeApp_release, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8259getLambda$745399157$composeApp_release() {
        return f76lambda$745399157;
    }

    public final Function2<Composer, Integer, Unit> getLambda$1490961869$composeApp_release() {
        return lambda$1490961869;
    }

    public final Function2<Composer, Integer, Unit> getLambda$372781356$composeApp_release() {
        return lambda$372781356;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_1490961869$lambda$0(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1490961869, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt.lambda$1490961869.<anonymous> (InvoicingScreen.kt:127)");
            }
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_arroba(Res.drawable.INSTANCE), composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_372781356$lambda$1(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(372781356, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt.lambda$372781356.<anonymous> (InvoicingScreen.kt:135)");
            }
            IconKt.m2260Iconww6aTOc(PhoneKt.getPhone(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__745399157$lambda$2(Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-745399157, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$InvoicingScreenKt.lambda$-745399157.<anonymous> (InvoicingScreen.kt:146)");
            }
            IconKt.m2259Iconww6aTOc(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getIcon_order(Res.drawable.INSTANCE), composer, 0), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
