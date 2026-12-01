package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowScope;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Components.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ComposableSingletons$ComponentsKt {
    public static final ComposableSingletons$ComponentsKt INSTANCE = new ComposableSingletons$ComponentsKt();
    private static Function3<RowScope, Composer, Integer, Unit> lambda$2086361079 = ComposableLambdaKt.composableLambdaInstance(2086361079, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda_2086361079$lambda$0;
            lambda_2086361079$lambda$0 = ComposableSingletons$ComponentsKt.lambda_2086361079$lambda$0((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda_2086361079$lambda$0;
        }
    });

    /* renamed from: lambda$-1602831435, reason: not valid java name */
    private static Function3<RowScope, Composer, Integer, Unit> f85lambda$1602831435 = ComposableLambdaKt.composableLambdaInstance(-1602831435, false, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Unit lambda__1602831435$lambda$1;
            lambda__1602831435$lambda$1 = ComposableSingletons$ComponentsKt.lambda__1602831435$lambda$1((RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            return lambda__1602831435$lambda$1;
        }
    });

    /* renamed from: lambda$-1875848023, reason: not valid java name */
    private static Function4<AnimatedContentScope, String, Composer, Integer, Unit> f86lambda$1875848023 = ComposableLambdaKt.composableLambdaInstance(-1875848023, false, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            Unit lambda__1875848023$lambda$2;
            lambda__1875848023$lambda$2 = ComposableSingletons$ComponentsKt.lambda__1875848023$lambda$2((AnimatedContentScope) obj, (String) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            return lambda__1875848023$lambda$2;
        }
    });

    /* renamed from: getLambda$-1602831435$composeApp_release, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m8440getLambda$1602831435$composeApp_release() {
        return f85lambda$1602831435;
    }

    /* renamed from: getLambda$-1875848023$composeApp_release, reason: not valid java name */
    public final Function4<AnimatedContentScope, String, Composer, Integer, Unit> m8441getLambda$1875848023$composeApp_release() {
        return f86lambda$1875848023;
    }

    public final Function3<RowScope, Composer, Integer, Unit> getLambda$2086361079$composeApp_release() {
        return lambda$2086361079;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda_2086361079$lambda$0(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2086361079, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt.lambda$2086361079.<anonymous> (Components.kt:778)");
            }
            TextKt.m2803Text4IGK_g(Strings.accion_aceptar, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1602831435$lambda$1(RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1602831435, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt.lambda$-1602831435.<anonymous> (Components.kt:783)");
            }
            TextKt.m2803Text4IGK_g(Strings.accion_cancelar, (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 6, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit lambda__1875848023$lambda$2(AnimatedContentScope AnimatedContent, String text, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        Intrinsics.checkNotNullParameter(text, "text");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1875848023, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.ComposableSingletons$ComponentsKt.lambda$-1875848023.<anonymous> (Components.kt:1200)");
        }
        int m7233getEllipsisgIe3tQ8 = TextOverflow.INSTANCE.m7233getEllipsisgIe3tQ8();
        TextKt.m2803Text4IGK_g(text, PaddingKt.m1045paddingVpY3zN4(Modifier.INSTANCE, Dp.m7297constructorimpl(4), Dp.m7297constructorimpl(8)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, m7233getEllipsisgIe3tQ8, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, new TextStyle(0L, TextUnitKt.getSp(14), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null), composer, ((i >> 3) & 14) | 384, 1575984, 55288);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
