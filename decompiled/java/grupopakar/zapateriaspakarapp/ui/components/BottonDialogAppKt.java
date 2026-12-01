package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.SheetState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottonDialogApp.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"BottonDialogApp", "", "sheetState", "Landroidx/compose/material3/SheetState;", "onDismissRequest", "Lkotlin/Function0;", "content", "Landroidx/compose/runtime/Composable;", "(Landroidx/compose/material3/SheetState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BottonDialogAppKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottonDialogApp$lambda$3(SheetState sheetState, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        BottonDialogApp(sheetState, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void BottonDialogApp(SheetState sheetState, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i, final int i2) {
        SheetState sheetState2;
        int i3;
        Function0<Unit> function02;
        ScopeUpdateScope endRestartGroup;
        Function0<Unit> function03;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer startRestartGroup = composer.startRestartGroup(-1683695092);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                sheetState2 = sheetState;
                if (startRestartGroup.changed(sheetState2)) {
                    i5 = 4;
                    i3 = i5 | i;
                }
            } else {
                sheetState2 = sheetState;
            }
            i5 = 2;
            i3 = i5 | i;
        } else {
            sheetState2 = sheetState;
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            function02 = function0;
            i3 |= startRestartGroup.changedInstance(function02) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changedInstance(content) ? 256 : 128;
            }
            if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
                startRestartGroup.startDefaults();
                if ((i & 1) == 0 || startRestartGroup.getDefaultsInvalid()) {
                    if ((i2 & 1) != 0) {
                        sheetState2 = ModalBottomSheetKt.rememberModalBottomSheetState(true, null, startRestartGroup, 6, 2);
                        i3 &= -15;
                    }
                    if (i6 != 0) {
                        Object rememberedValue = startRestartGroup.rememberedValue();
                        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                            rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogAppKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Unit unit;
                                    unit = Unit.INSTANCE;
                                    return unit;
                                }
                            };
                            startRestartGroup.updateRememberedValue(rememberedValue);
                        }
                        function03 = (Function0) rememberedValue;
                        i4 = i3;
                        startRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1683695092, i4, -1, "com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogApp (BottonDialogApp.kt:24)");
                        }
                        float bottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getBottom();
                        float f = 16;
                        ModalBottomSheetKt.m2352ModalBottomSheetdYc4hso(function03, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, bottom, 7, null), sheetState2, 0.0f, RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(f), 0.0f, 0.0f, 12, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, 0.0f, Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(752967145, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogAppKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                Unit BottonDialogApp$lambda$2;
                                BottonDialogApp$lambda$2 = BottonDialogAppKt.BottonDialogApp$lambda$2(Function2.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                                return BottonDialogApp$lambda$2;
                            }
                        }, startRestartGroup, 54), startRestartGroup, ((i4 >> 3) & 14) | 100859904 | ((i4 << 6) & 896), 384, 3784);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function02 = function03;
                    }
                } else {
                    startRestartGroup.skipToGroupEnd();
                    if ((i2 & 1) != 0) {
                        i3 &= -15;
                    }
                }
                i4 = i3;
                function03 = function02;
                startRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                }
                float bottom2 = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getBottom();
                float f2 = 16;
                ModalBottomSheetKt.m2352ModalBottomSheetdYc4hso(function03, PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, bottom2, 7, null), sheetState2, 0.0f, RoundedCornerShapeKt.m1340RoundedCornerShapea9UjIt4$default(Dp.m7297constructorimpl(f2), Dp.m7297constructorimpl(f2), 0.0f, 0.0f, 12, null), ColorsApp.INSTANCE.m8385getWhite0d7_KjU(), 0L, 0.0f, Color.m4349copywmQWz5c$default(ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), null, null, null, ComposableLambdaKt.rememberComposableLambda(752967145, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogAppKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit BottonDialogApp$lambda$2;
                        BottonDialogApp$lambda$2 = BottonDialogAppKt.BottonDialogApp$lambda$2(Function2.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return BottonDialogApp$lambda$2;
                    }
                }, startRestartGroup, 54), startRestartGroup, ((i4 >> 3) & 14) | 100859904 | ((i4 << 6) & 896), 384, 3784);
                if (ComposerKt.isTraceInProgress()) {
                }
                function02 = function03;
            } else {
                startRestartGroup.skipToGroupEnd();
            }
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup == null) {
                final SheetState sheetState3 = sheetState2;
                final Function0<Unit> function04 = function02;
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogAppKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit BottonDialogApp$lambda$3;
                        BottonDialogApp$lambda$3 = BottonDialogAppKt.BottonDialogApp$lambda$3(SheetState.this, function04, content, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return BottonDialogApp$lambda$3;
                    }
                });
                return;
            }
            return;
        }
        function02 = function0;
        if ((i & 384) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 147) == 146, i3 & 1)) {
        }
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BottonDialogApp$lambda$2(Function2 function2, ColumnScope ModalBottomSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(752967145, i, -1, "com.grupopakar.zapateriaspakarapp.ui.components.BottonDialogApp.<anonymous> (BottonDialogApp.kt:34)");
            }
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
