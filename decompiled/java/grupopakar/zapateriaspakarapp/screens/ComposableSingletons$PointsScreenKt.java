package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.location.LocationRequestCompat;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PointsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$PointsScreenKt {
    public static final ComposableSingletons$PointsScreenKt INSTANCE = new ComposableSingletons$PointsScreenKt();

    /* renamed from: lambda$-76691099, reason: not valid java name */
    private static Function3<BoxScope, Composer, Integer, Unit> f79lambda$76691099 = ComposableLambdaKt.composableLambdaInstance(-76691099, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$PointsScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__76691099$lambda$0;
            lambda__76691099$lambda$0 = ComposableSingletons$PointsScreenKt.lambda__76691099$lambda$0((BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__76691099$lambda$0;
        }
    });
    private static Function3<LazyItemScope, Composer, Integer, Unit> lambda$134019432 = ComposableLambdaKt.composableLambdaInstance(134019432, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$PointsScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_134019432$lambda$1;
            lambda_134019432$lambda$1 = ComposableSingletons$PointsScreenKt.lambda_134019432$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_134019432$lambda$1;
        }
    });

    /* renamed from: getLambda$-76691099$composeApp_release, reason: not valid java name */
    public final Function3<BoxScope, Composer, Integer, Unit> m8265getLambda$76691099$composeApp_release() {
        return f79lambda$76691099;
    }

    public final Function3<LazyItemScope, Composer, Integer, Unit> getLambda$134019432$composeApp_release() {
        return lambda$134019432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__76691099$lambda$0(BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-76691099, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$PointsScreenKt.lambda$-76691099.<anonymous> (PointsScreen.kt:208)");
            }
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getBanner_cubCF(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), null, false, 3, null), (Alignment) null, ContentScale.INSTANCE.getFillWidth(), 0.0f, (ColorFilter) null, composer, 25008, LocationRequestCompat.QUALITY_LOW_POWER);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_134019432$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(134019432, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$PointsScreenKt.lambda$134019432.<anonymous> (PointsScreen.kt:416)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_historial_puntos, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8380getGray30d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 0, 131056);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
