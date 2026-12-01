package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ShimmerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressSelectScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$AddressSelectScreenKt {
    public static final ComposableSingletons$AddressSelectScreenKt INSTANCE = new ComposableSingletons$AddressSelectScreenKt();

    /* renamed from: lambda$-926073962, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f75lambda$926073962 = ComposableLambdaKt.composableLambdaInstance(-926073962, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__926073962$lambda$0;
            lambda__926073962$lambda$0 = ComposableSingletons$AddressSelectScreenKt.lambda__926073962$lambda$0((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__926073962$lambda$0;
        }
    });

    /* renamed from: lambda$-2096886415, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f74lambda$2096886415 = ComposableLambdaKt.composableLambdaInstance(-2096886415, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__2096886415$lambda$1;
            lambda__2096886415$lambda$1 = ComposableSingletons$AddressSelectScreenKt.lambda__2096886415$lambda$1((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__2096886415$lambda$1;
        }
    });

    /* renamed from: lambda$-2094349208, reason: not valid java name */
    private static Function3<LazyItemScope, Composer, Integer, Unit> f73lambda$2094349208 = ComposableLambdaKt.composableLambdaInstance(-2094349208, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__2094349208$lambda$2;
            lambda__2094349208$lambda$2 = ComposableSingletons$AddressSelectScreenKt.lambda__2094349208$lambda$2((LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__2094349208$lambda$2;
        }
    });

    /* renamed from: getLambda$-2094349208$composeApp_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8256getLambda$2094349208$composeApp_release() {
        return f73lambda$2094349208;
    }

    /* renamed from: getLambda$-2096886415$composeApp_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8257getLambda$2096886415$composeApp_release() {
        return f74lambda$2096886415;
    }

    /* renamed from: getLambda$-926073962$composeApp_release, reason: not valid java name */
    public final Function3<LazyItemScope, Composer, Integer, Unit> m8258getLambda$926073962$composeApp_release() {
        return f75lambda$926073962;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__926073962$lambda$0(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-926073962, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt.lambda$-926073962.<anonymous> (AddressSelectScreen.kt:80)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_select_punto_entrega, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(18), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2096886415$lambda$1(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2096886415, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt.lambda$-2096886415.<anonymous> (AddressSelectScreen.kt:85)");
            }
            ShimmerKt.ShimmerProductHorizontal(Modifier.INSTANCE, ShimmerKt.ShimmerAnimation(composer, 0), 100, 2, composer, 3462, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__2094349208$lambda$2(LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2094349208, i, -1, "com.grupopakar.zapateriaspakarapp.screens.ComposableSingletons$AddressSelectScreenKt.lambda$-2094349208.<anonymous> (AddressSelectScreen.kt:92)");
            }
            TextKt.m2803Text4IGK_g(Strings.lb_tus_direcciones, PaddingKt.m1044padding3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(8)), 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, 54, 1572864, 65532);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
