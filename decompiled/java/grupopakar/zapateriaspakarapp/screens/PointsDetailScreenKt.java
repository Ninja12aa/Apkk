package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.MenuKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.ui.components.ScreenContainerKt;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.compose.resources.ImageResourcesKt;
import zapateriaspakarapp.composeapp.generated.resources.Drawable0_commonMainKt;
import zapateriaspakarapp.composeapp.generated.resources.Res;

/* compiled from: PointsDetailScreen.kt */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a%\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"PointsDetailScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "conexion", "", "modifier", "Landroidx/compose/ui/Modifier;", "pointsDTO", "Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;ZLandroidx/compose/ui/Modifier;Lcom/grupopakar/zapateriaspakarapp/dto/PointsHistoryDTO;Landroidx/compose/runtime/Composer;II)V", "TextDetail", "text", "", "text2", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "composeApp_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PointsDetailScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsDetailScreen$lambda$5(NavigationViewModel navigationViewModel, boolean z, Modifier modifier, PointsHistoryDTO pointsHistoryDTO, int i, int i2, Composer composer, int i3) {
        PointsDetailScreen(navigationViewModel, z, modifier, pointsHistoryDTO, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TextDetail$lambda$7(String str, String str2, Modifier modifier, int i, Composer composer, int i2) {
        TextDetail(str, str2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PointsDetailScreen(final NavigationViewModel navigationViewModel, boolean z, Modifier modifier, final PointsHistoryDTO pointsHistoryDTO, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Composer startRestartGroup = composer.startRestartGroup(-1505546943);
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 = i | 48;
        } else if ((i & 48) == 0) {
            i3 = (startRestartGroup.changed(z) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(pointsHistoryDTO) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1169) != 1168, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                z = true;
            }
            if (i5 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i6 != 0) {
                pointsHistoryDTO = null;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1505546943, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreen (PointsDetailScreen.kt:40)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit unit;
                        unit = Unit.INSTANCE;
                        return unit;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ScreenContainerKt.ScreenContainer(modifier, z, false, (Function0) rememberedValue, ComposableLambdaKt.rememberComposableLambda(-1251887029, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Unit PointsDetailScreen$lambda$4;
                    PointsDetailScreen$lambda$4 = PointsDetailScreenKt.PointsDetailScreen$lambda$4(PointsHistoryDTO.this, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    return PointsDetailScreen$lambda$4;
                }
            }, startRestartGroup, 54), startRestartGroup, ((i3 >> 6) & 14) | 27648 | (i3 & 112), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final boolean z2 = z;
        final Modifier modifier2 = modifier;
        final PointsHistoryDTO pointsHistoryDTO2 = pointsHistoryDTO;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit PointsDetailScreen$lambda$5;
                    PointsDetailScreen$lambda$5 = PointsDetailScreenKt.PointsDetailScreen$lambda$5(NavigationViewModel.this, z2, modifier2, pointsHistoryDTO2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return PointsDetailScreen$lambda$5;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsDetailScreen$lambda$4(final PointsHistoryDTO pointsHistoryDTO, ColumnScope ScreenContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ScreenContainer, "$this$ScreenContainer");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1251887029, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreen.<anonymous> (PointsDetailScreen.kt:46)");
            }
            if (pointsHistoryDTO != null) {
                composer.startReplaceGroup(-1765310393);
                ComponentsKt.m8434CardContainercf5BqRc(PaddingKt.m1044padding3ABfNKs(SizeKt.m1096width3ABfNKs(Modifier.INSTANCE, Util.INSTANCE.m8590getAnchoScreenDwT6o7Y(0, composer, 48, 1)), Dp.m7297constructorimpl(32)), null, 0L, ComposableLambdaKt.rememberComposableLambda(356221042, true, new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PointsDetailScreen$lambda$4$lambda$3;
                        PointsDetailScreen$lambda$4$lambda$3 = PointsDetailScreenKt.PointsDetailScreen$lambda$4$lambda$3(PointsHistoryDTO.this, (BoxScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PointsDetailScreen$lambda$4$lambda$3;
                    }
                }, composer, 54), composer, 3072, 6);
            } else {
                composer.startReplaceGroup(-1767397065);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PointsDetailScreen$lambda$4$lambda$3(PointsHistoryDTO pointsHistoryDTO, BoxScope CardContainer, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CardContainer, "$this$CardContainer");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(356221042, i, -1, "com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreen.<anonymous>.<anonymous> (PointsDetailScreen.kt:48)");
            }
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, -483455358, "CC(Column)P(2,3,1)87@4442L61,88@4508L133:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer, 0);
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, fillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(composer);
            Updater.m3799setimpl(m3792constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, -384672921, "C89@4556L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            float f = 8;
            ImageKt.Image(ImageResourcesKt.painterResource(Drawable0_commonMainKt.getESTRELLA(Res.drawable.INSTANCE), composer, 0), (String) null, SizeKt.m1091size3ABfNKs(PaddingKt.m1048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null), Dp.m7297constructorimpl(80)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
            TextKt.m2803Text4IGK_g(Intrinsics.areEqual(pointsHistoryDTO.getNombreTipoMovimiento(), Strings.accion_asignacion) ? Strings.lb_compra_ganaste : Strings.lb_compra_aplicaste, PaddingKt.m1048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m7297constructorimpl(f), 0.0f, 0.0f, 13, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
            TextKt.m2803Text4IGK_g(pointsHistoryDTO.getPuntos() + " puntos", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8373getBlackPrimary0d7_KjU(), TextUnitKt.getSp(40), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200112, 0, 130512);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(16)), composer, 6);
            TextDetail(Intrinsics.areEqual(pointsHistoryDTO.getNombreTipoMovimiento(), Strings.accion_asignacion) ? Strings.lb_puntos_ganados : Strings.lb_puntos_aplicados, pointsHistoryDTO.getPuntos() + " puntos", SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 384);
            float f2 = 1;
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), 0.0f, 1, null), composer, 6);
            TextDetail(Strings.lb_valen, Util.toPrecio$default(Util.INSTANCE, pointsHistoryDTO.getEquivalencia(), null, 1, null), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 390);
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), 0.0f, 1, null), composer, 6);
            TextDetail(Strings.lb_fecha_movimiento, Util.INSTANCE.formatDate(pointsHistoryDTO.getFechaMovimiento()), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 390);
            SpacerKt.Spacer(SizeKt.fillMaxWidth$default(BackgroundKt.m553backgroundbw27NRU$default(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(f2)), ColorsApp.INSTANCE.m8377getGray00d7_KjU(), null, 2, null), 0.0f, 1, null), composer, 6);
            TextDetail(Strings.lb_fecha_vencimiento, Util.INSTANCE.formatDate(pointsHistoryDTO.getFechaVencimiento()), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 390);
            SpacerKt.Spacer(SizeKt.m1077height3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(32)), composer, 6);
            TextKt.m2803Text4IGK_g(Strings.lb_numero_transaccion, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3510, 0, 130544);
            TextKt.m2803Text4IGK_g(pointsHistoryDTO.getTicket(), PaddingKt.m1044padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m7297constructorimpl(f)), ColorsApp.INSTANCE.m8378getGray10d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7181getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3504, 0, 130544);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TextDetail(final String text, final String text2, final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(text2, "text2");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Composer startRestartGroup = composer.startRestartGroup(-474314933);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(text) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changed(text2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= startRestartGroup.changed(modifier) ? 256 : 128;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-474314933, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.TextDetail (PointsDetailScreen.kt:123)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier m1045paddingVpY3zN4 = PaddingKt.m1045paddingVpY3zN4(modifier, Dp.m7297constructorimpl(8), Dp.m7297constructorimpl(4));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1045paddingVpY3zN4);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            composer2 = startRestartGroup;
            TextKt.m2803Text4IGK_g(text, RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.INSTANCE, 1.0f, false, 2, null), ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7186getStarte0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, (i3 & 14) | 3456, 0, 130544);
            TextKt.m2803Text4IGK_g(text2, (Modifier) null, ColorsApp.INSTANCE.m8379getGray20d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m7174boximpl(TextAlign.INSTANCE.m7182getEnde0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer2, ((i3 >> 3) & 14) | 3456, 0, 130546);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsDetailScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit TextDetail$lambda$7;
                    TextDetail$lambda$7 = PointsDetailScreenKt.TextDetail$lambda$7(text, text2, modifier, i, (Composer) obj, ((Integer) obj2).intValue());
                    return TextDetail$lambda$7;
                }
            });
        }
    }
}
