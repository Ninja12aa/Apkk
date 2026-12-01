package com.grupopakar.zapateriaspakarapp.ui;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.CheckboxColors;
import androidx.compose.material3.CheckboxDefaults;
import androidx.compose.material3.RadioButtonColors;
import androidx.compose.material3.RadioButtonDefaults;
import androidx.compose.material3.RippleKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.grupopakar.zapateriaspakarapp.enums.Screen;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UtilCompose.kt */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a-\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0016H\u0007¢\u0006\u0002\u0010\u0017\u001a\r\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a\"\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"safeNavigate", "", "Landroidx/navigation/NavController;", "screen", "Lcom/grupopakar/zapateriaspakarapp/enums/Screen;", "currentScreen", "keepHomeAsRoot", "", "backgroundModifier", "Landroidx/compose/ui/Modifier;", "getBackgroundModifier", "()Landroidx/compose/ui/Modifier;", "rippleOrFallbackImplementation", "Landroidx/compose/foundation/Indication;", "bounded", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/Color;", "rippleOrFallbackImplementation-9IZ8Weo", "(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;", "radioButtonColors", "Landroidx/compose/material3/RadioButtonColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/RadioButtonColors;", "checkboxColors", "Landroidx/compose/material3/CheckboxColors;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/CheckboxColors;", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UtilComposeKt {
    private static final Modifier backgroundModifier = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m4307verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m4340boximpl(ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU()), Color.m4340boximpl(ColorsApp.INSTANCE.m8385getWhite0d7_KjU())}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);

    public static /* synthetic */ void safeNavigate$default(NavController navController, Screen screen, Screen screen2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        safeNavigate(navController, screen, screen2, z);
    }

    public static final void safeNavigate(NavController navController, Screen screen, Screen screen2, final boolean z) {
        final String qualifiedName;
        Intrinsics.checkNotNullParameter(navController, "<this>");
        Intrinsics.checkNotNullParameter(screen, "screen");
        if (screen2 == screen || (qualifiedName = screen.getRoute().getQualifiedName()) == null) {
            return;
        }
        navController.navigate(qualifiedName, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit safeNavigate$lambda$2;
                safeNavigate$lambda$2 = UtilComposeKt.safeNavigate$lambda$2(z, qualifiedName, (NavOptionsBuilder) obj);
                return safeNavigate$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$2(boolean z, String str, NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        if (z) {
            String qualifiedName = Screen.START.getRoute().getQualifiedName();
            if (qualifiedName == null) {
                return Unit.INSTANCE;
            }
            navigate.popUpTo(qualifiedName, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit safeNavigate$lambda$2$lambda$0;
                    safeNavigate$lambda$2$lambda$0 = UtilComposeKt.safeNavigate$lambda$2$lambda$0((PopUpToBuilder) obj);
                    return safeNavigate$lambda$2$lambda$0;
                }
            });
        } else {
            navigate.popUpTo(str, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.ui.UtilComposeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit safeNavigate$lambda$2$lambda$1;
                    safeNavigate$lambda$2$lambda$1 = UtilComposeKt.safeNavigate$lambda$2$lambda$1((PopUpToBuilder) obj);
                    return safeNavigate$lambda$2$lambda$1;
                }
            });
        }
        navigate.setLaunchSingleTop(true);
        navigate.setRestoreState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$2$lambda$0(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit safeNavigate$lambda$2$lambda$1(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        popUpTo.setSaveState(true);
        return Unit.INSTANCE;
    }

    public static final Modifier getBackgroundModifier() {
        return backgroundModifier;
    }

    /* renamed from: rippleOrFallbackImplementation-9IZ8Weo, reason: not valid java name */
    public static final Indication m8387rippleOrFallbackImplementation9IZ8Weo(boolean z, float f, long j, Composer composer, int i, int i2) {
        IndicationNodeFactory m2513rippleH2RKhps;
        if ((i2 & 1) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 2) != 0) {
            f = Dp.INSTANCE.m7317getUnspecifiedD9Ej5fM();
        }
        float f2 = f;
        if ((i2 & 4) != 0) {
            j = Color.INSTANCE.m4386getUnspecified0d7_KjU();
        }
        long j2 = j;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1965270967, i, -1, "com.grupopakar.zapateriaspakarapp.ui.rippleOrFallbackImplementation (UtilCompose.kt:59)");
        }
        ProvidableCompositionLocal<Boolean> localUseFallbackRippleImplementation = RippleKt.getLocalUseFallbackRippleImplementation();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object consume = composer.consume(localUseFallbackRippleImplementation);
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (((Boolean) consume).booleanValue()) {
            composer.startReplaceGroup(1607104419);
            m2513rippleH2RKhps = androidx.compose.material.ripple.RippleKt.m1855rememberRipple9IZ8Weo(z2, f2, j2, composer, i & 1022, 0);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1607163691);
            composer.endReplaceGroup();
            m2513rippleH2RKhps = RippleKt.m2513rippleH2RKhps(z2, f2, j2);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return m2513rippleH2RKhps;
    }

    public static final RadioButtonColors radioButtonColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1980490087, i, -1, "com.grupopakar.zapateriaspakarapp.ui.radioButtonColors (UtilCompose.kt:68)");
        }
        RadioButtonColors m2504colorsro_MJ88 = RadioButtonDefaults.INSTANCE.m2504colorsro_MJ88(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), 0L, 0L, composer, (RadioButtonDefaults.$stable << 12) | 54, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return m2504colorsro_MJ88;
    }

    public static final CheckboxColors checkboxColors(Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1098687937, i, -1, "com.grupopakar.zapateriaspakarapp.ui.checkboxColors (UtilCompose.kt:76)");
        }
        CheckboxColors m1958colors5tl4gsc = CheckboxDefaults.INSTANCE.m1958colors5tl4gsc(ColorsApp.INSTANCE.m8375getBluePrimary0d7_KjU(), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, 0L, 0L, composer, (CheckboxDefaults.$stable << 18) | 438, 56);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return m1958colors5tl4gsc;
    }
}
