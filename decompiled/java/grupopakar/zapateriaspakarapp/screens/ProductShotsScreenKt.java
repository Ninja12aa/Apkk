package com.grupopakar.zapateriaspakarapp.screens;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.TransformableKt;
import androidx.compose.foundation.gestures.TransformableState;
import androidx.compose.foundation.gestures.TransformableStateKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.navigation.NavController;
import coil3.compose.SingletonAsyncImageKt;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt;
import com.grupopakar.zapateriaspakarapp.ui.ColorsApp;
import com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: ProductShotsScreen.kt */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\u001a;\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\u0013H\u0007¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\n\u0010\u0016\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\fX\u008a\u008e\u0002"}, d2 = {"ProductShotsScreen", "", "navigationViewModel", "Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "navController", "Landroidx/navigation/NavController;", "tomas", "", "", "page", "", "(Lcom/grupopakar/zapateriaspakarapp/viewmodel/NavigationViewModel;Landroidx/compose/ui/Modifier;Landroidx/navigation/NavController;Ljava/util/List;ILandroidx/compose/runtime/Composer;I)V", "ZoomableImage", "imageUrl", "scale", "", "onScaleChange", "Lkotlin/Function1;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "composeApp_release", "offsetX", "offsetY", "zoomLevelIndex"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class ProductShotsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShotsScreen$lambda$11(NavigationViewModel navigationViewModel, Modifier modifier, NavController navController, List list, int i, int i2, Composer composer, int i3) {
        ProductShotsScreen(navigationViewModel, modifier, navController, list, i, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImage$lambda$28(String str, Modifier modifier, float f, Function1 function1, int i, int i2, Composer composer, int i3) {
        ZoomableImage(str, modifier, f, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void ProductShotsScreen(final NavigationViewModel navigationViewModel, final Modifier modifier, final NavController navController, final List<String> tomas, final int i, Composer composer, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(tomas, "tomas");
        Composer startRestartGroup = composer.startRestartGroup(1065825861);
        if ((i2 & 48) == 0) {
            i3 = (startRestartGroup.changed(modifier) ? 32 : 16) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(navController) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= startRestartGroup.changedInstance(tomas) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= startRestartGroup.changed(i) ? 16384 : 8192;
        }
        if (!startRestartGroup.shouldExecute((i3 & 9361) != 9360, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1065825861, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreen (ProductShotsScreen.kt:50)");
            }
            boolean changedInstance = startRestartGroup.changedInstance(tomas);
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int size;
                        size = tomas.size();
                        return Integer.valueOf(size);
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            PagerState rememberPagerState = PagerStateKt.rememberPagerState(i, 0.0f, (Function0) rememberedValue, startRestartGroup, (i3 >> 12) & 14, 2);
            float bottom = WindowInsetsKt.asPaddingValues(WindowInsets_androidKt.getNavigationBars(WindowInsets.INSTANCE, startRestartGroup, 6), startRestartGroup, 0).getBottom();
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.0f);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableFloatState mutableFloatState = (MutableFloatState) rememberedValue2;
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, fillMaxSize$default);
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
            Updater.m3799setimpl(m3792constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl.getInserting() || !Intrinsics.areEqual(m3792constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                m3792constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                m3792constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            Updater.m3799setimpl(m3792constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -2146730711, "C72@3468L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            long m8385getWhite0d7_KjU = ColorsApp.INSTANCE.m8385getWhite0d7_KjU();
            boolean changedInstance2 = startRestartGroup.changedInstance(navController);
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (changedInstance2 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit ProductShotsScreen$lambda$10$lambda$4$lambda$3;
                        ProductShotsScreen$lambda$10$lambda$4$lambda$3 = ProductShotsScreenKt.ProductShotsScreen$lambda$10$lambda$4$lambda$3(NavController.this);
                        return ProductShotsScreen$lambda$10$lambda$4$lambda$3;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            ComponentsKt.m8432ButtonBack3IgeMak(null, m8385getWhite0d7_KjU, (Function0) rememberedValue3, startRestartGroup, 48, 1);
            PagerKt.m1289HorizontalPager8jOkeI(rememberPagerState, boxScopeInstance.align(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(SharedConfiguration_androidKt.getAnchoScreen(startRestartGroup, 0))), Alignment.INSTANCE.getCenter()), null, PageSize.Fill.INSTANCE, 0, 0.0f, null, null, mutableFloatState.getFloatValue() == 1.0f, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-251331682, true, new Function4() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function4
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    Unit ProductShotsScreen$lambda$10$lambda$7;
                    ProductShotsScreen$lambda$10$lambda$7 = ProductShotsScreenKt.ProductShotsScreen$lambda$10$lambda$7(tomas, mutableFloatState, (PagerScope) obj, ((Integer) obj2).intValue(), (Composer) obj3, ((Integer) obj4).intValue());
                    return ProductShotsScreen$lambda$10$lambda$7;
                }
            }, startRestartGroup, 54), startRestartGroup, 3072, 24576, 16116);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Vertical bottom2 = Alignment.INSTANCE.getBottom();
            float f = 8;
            Modifier m1047paddingqDBjuR0 = PaddingKt.m1047paddingqDBjuR0(boxScopeInstance.align(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Alignment.INSTANCE.getBottomCenter()), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(0), Dp.m7297constructorimpl(f), Dp.m7297constructorimpl(bottom + Dp.m7297constructorimpl(f)));
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 693286680, "CC(Row)P(2,1,3)99@5124L58,100@5187L130:Row.kt#2w3rfo");
            MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(center, bottom2, startRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap2 = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier2 = ComposedModifierKt.materializeModifier(startRestartGroup, m1047paddingqDBjuR0);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -692256719, "CC(ReusableComposeNode)P(1,2)355@14017L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor2);
            } else {
                startRestartGroup.useNode();
            }
            Composer m3792constructorimpl2 = Updater.m3792constructorimpl(startRestartGroup);
            Updater.m3799setimpl(m3792constructorimpl2, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3799setimpl(m3792constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m3792constructorimpl2.getInserting() || !Intrinsics.areEqual(m3792constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                m3792constructorimpl2.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash2));
                m3792constructorimpl2.apply(Integer.valueOf(currentCompositeKeyHash2), setCompositeKeyHash2);
            }
            Updater.m3799setimpl(m3792constructorimpl2, materializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -407735110, "C101@5232L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            startRestartGroup.startReplaceGroup(-838966525);
            int size = tomas.size();
            int i4 = 0;
            while (i4 < size) {
                BoxKt.Box(BackgroundKt.m553backgroundbw27NRU$default(ClipKt.clip(PaddingKt.m1044padding3ABfNKs(SizeKt.m1091size3ABfNKs(Modifier.INSTANCE, Dp.m7297constructorimpl(10)), Dp.m7297constructorimpl(2)), RoundedCornerShapeKt.getCircleShape()), rememberPagerState.getCurrentPage() == i4 ? ColorsApp.INSTANCE.m8372getAmarilloPakar0d7_KjU() : ColorsApp.INSTANCE.m8379getGray20d7_KjU(), null, 2, null), startRestartGroup, 0);
                i4++;
            }
            startRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit ProductShotsScreen$lambda$11;
                    ProductShotsScreen$lambda$11 = ProductShotsScreenKt.ProductShotsScreen$lambda$11(NavigationViewModel.this, modifier, navController, tomas, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return ProductShotsScreen$lambda$11;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShotsScreen$lambda$10$lambda$4$lambda$3(NavController navController) {
        navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShotsScreen$lambda$10$lambda$7(List list, final MutableFloatState mutableFloatState, PagerScope HorizontalPager, int i, Composer composer, int i2) {
        Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-251331682, i2, -1, "com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreen.<anonymous>.<anonymous> (ProductShotsScreen.kt:68)");
        }
        String str = (String) list.get(i);
        Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        float floatValue = mutableFloatState.getFloatValue();
        Object rememberedValue = composer.rememberedValue();
        if (rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit ProductShotsScreen$lambda$10$lambda$7$lambda$6$lambda$5;
                    ProductShotsScreen$lambda$10$lambda$7$lambda$6$lambda$5 = ProductShotsScreenKt.ProductShotsScreen$lambda$10$lambda$7$lambda$6$lambda$5(MutableFloatState.this, ((Float) obj).floatValue());
                    return ProductShotsScreen$lambda$10$lambda$7$lambda$6$lambda$5;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ZoomableImage(str, fillMaxSize$default, floatValue, (Function1) rememberedValue, composer, 3120, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProductShotsScreen$lambda$10$lambda$7$lambda$6$lambda$5(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void ZoomableImage(final String imageUrl, Modifier modifier, final float f, final Function1<? super Float, Unit> onScaleChange, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope endRestartGroup;
        String str;
        int i4;
        Modifier modifier4;
        Modifier modifier5;
        Modifier.Companion companion;
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(onScaleChange, "onScaleChange");
        Composer startRestartGroup = composer.startRestartGroup(959261097);
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(imageUrl) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= startRestartGroup.changed(f) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                i3 |= startRestartGroup.changedInstance(onScaleChange) ? 2048 : 1024;
            }
            if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
                composer2 = startRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                Modifier modifier6 = i5 != 0 ? Modifier.INSTANCE : modifier2;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(959261097, i3, -1, "com.grupopakar.zapateriaspakarapp.screens.ZoomableImage (ProductShotsScreen.kt:101)");
                }
                Object rememberedValue = startRestartGroup.rememberedValue();
                if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue);
                }
                final MutableState mutableState = (MutableState) rememberedValue;
                Object rememberedValue2 = startRestartGroup.rememberedValue();
                if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(0.0f), null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue2);
                }
                final MutableState mutableState2 = (MutableState) rememberedValue2;
                Object rememberedValue3 = startRestartGroup.rememberedValue();
                if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(0, null, 2, null);
                    startRestartGroup.updateRememberedValue(rememberedValue3);
                }
                MutableState mutableState3 = (MutableState) rememberedValue3;
                List listOf = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(4.0f)});
                ProvidableCompositionLocal<Density> localDensity = CompositionLocalsKt.getLocalDensity();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localDensity);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                Density density = (Density) consume;
                startRestartGroup.startReplaceGroup(-1568041227);
                float mo695toPx0680j_4 = density.mo695toPx0680j_4(Dp.m7297constructorimpl(SharedConfiguration_androidKt.getAnchoScreen(startRestartGroup, 0)));
                startRestartGroup.endReplaceGroup();
                startRestartGroup.startReplaceGroup(-1568039051);
                float mo695toPx0680j_42 = density.mo695toPx0680j_4(Dp.m7297constructorimpl(SharedConfiguration_androidKt.getAnchoScreen(startRestartGroup, 0)));
                startRestartGroup.endReplaceGroup();
                float f2 = (mo695toPx0680j_4 * f) - mo695toPx0680j_4;
                float f3 = 2;
                final float f4 = f2 / f3;
                final float f5 = ((mo695toPx0680j_42 * f) - mo695toPx0680j_42) / f3;
                Object rememberedValue4 = startRestartGroup.rememberedValue();
                if (rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue4 = new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            float ZoomableImage$lambda$24$lambda$23;
                            ZoomableImage$lambda$24$lambda$23 = ProductShotsScreenKt.ZoomableImage$lambda$24$lambda$23(((Float) obj).floatValue(), ((Float) obj2).floatValue());
                            return Float.valueOf(ZoomableImage$lambda$24$lambda$23);
                        }
                    };
                    startRestartGroup.updateRememberedValue(rememberedValue4);
                }
                final Function2 function2 = (Function2) rememberedValue4;
                int i6 = i3 & 7168;
                boolean changed = ((i3 & 896) == 256) | (i6 == 2048) | startRestartGroup.changed(f4) | startRestartGroup.changed(f5);
                Object rememberedValue5 = startRestartGroup.rememberedValue();
                if (changed || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                    i4 = i6;
                    Function3 function3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Unit ZoomableImage$lambda$26$lambda$25;
                            ZoomableImage$lambda$26$lambda$25 = ProductShotsScreenKt.ZoomableImage$lambda$26$lambda$25(f, onScaleChange, function2, f4, f5, mutableState, mutableState2, ((Float) obj).floatValue(), (Offset) obj2, ((Float) obj3).floatValue());
                            return ZoomableImage$lambda$26$lambda$25;
                        }
                    };
                    startRestartGroup.updateRememberedValue(function3);
                    rememberedValue5 = function3;
                } else {
                    str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                    i4 = i6;
                }
                TransformableState rememberTransformableState = TransformableStateKt.rememberTransformableState((Function3) rememberedValue5, startRestartGroup, 0);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, str);
                Object consume2 = startRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                ImageRequest build = ImageRequestsKt.crossfade(new ImageRequest.Builder((Context) consume2).data(imageUrl), true).build();
                ContentScale fit = ContentScale.INSTANCE.getFit();
                Unit unit = Unit.INSTANCE;
                boolean z = i4 == 2048;
                ProductShotsScreenKt$ZoomableImage$1$1 rememberedValue6 = startRestartGroup.rememberedValue();
                if (z || rememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    rememberedValue6 = new ProductShotsScreenKt$ZoomableImage$1$1(listOf, onScaleChange, mutableState3, mutableState, mutableState2);
                    startRestartGroup.updateRememberedValue(rememberedValue6);
                }
                Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(modifier6, unit, (PointerInputEventHandler) rememberedValue6);
                if (f > 1.0f) {
                    modifier5 = modifier6;
                    composer2 = startRestartGroup;
                    modifier4 = pointerInput;
                    companion = GraphicsLayerModifierKt.m4511graphicsLayerAp8cVGQ$default(TransformableKt.transformable$default(Modifier.INSTANCE, rememberTransformableState, false, false, 6, null), f, f, 0.0f, ZoomableImage$lambda$13(mutableState), ZoomableImage$lambda$16(mutableState2), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131044, null);
                } else {
                    modifier4 = pointerInput;
                    modifier5 = modifier6;
                    composer2 = startRestartGroup;
                    companion = Modifier.INSTANCE;
                }
                SingletonAsyncImageKt.m8025AsyncImage10Xjiaw(build, null, modifier4.then(companion), null, null, null, fit, 0.0f, null, 0, false, composer2, 1572912, 0, 1976);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
            }
            endRestartGroup = composer2.endRestartGroup();
            if (endRestartGroup == null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit ZoomableImage$lambda$28;
                        ZoomableImage$lambda$28 = ProductShotsScreenKt.ZoomableImage$lambda$28(imageUrl, modifier3, f, onScaleChange, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        return ZoomableImage$lambda$28;
                    }
                });
                return;
            }
            return;
        }
        modifier2 = modifier;
        if ((i & 384) == 0) {
        }
        if ((i & 3072) == 0) {
        }
        if (startRestartGroup.shouldExecute((i3 & 1171) == 1170, i3 & 1)) {
        }
        endRestartGroup = composer2.endRestartGroup();
        if (endRestartGroup == null) {
        }
    }

    private static final float ZoomableImage$lambda$13(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ZoomableImage$lambda$14(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final float ZoomableImage$lambda$16(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ZoomableImage$lambda$17(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int ZoomableImage$lambda$19(MutableState<Integer> mutableState) {
        return mutableState.getValue().intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ZoomableImage$lambda$20(MutableState<Integer> mutableState, int i) {
        mutableState.setValue(Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float ZoomableImage$lambda$24$lambda$23(float f, float f2) {
        return RangesKt.coerceIn(f, -f2, f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ZoomableImage$lambda$26$lambda$25(float f, Function1 function1, Function2 function2, float f2, float f3, MutableState mutableState, MutableState mutableState2, float f4, Offset offset, float f5) {
        float coerceIn = RangesKt.coerceIn(f * f4, 1.0f, 4.0f);
        function1.invoke(Float.valueOf(coerceIn));
        if (coerceIn > 1.0f) {
            ZoomableImage$lambda$14(mutableState, ((Number) function2.invoke(Float.valueOf(ZoomableImage$lambda$13(mutableState) + Float.intBitsToFloat((int) (offset.m4119unboximpl() >> 32))), Float.valueOf(f2))).floatValue());
            ZoomableImage$lambda$17(mutableState2, ((Number) function2.invoke(Float.valueOf(ZoomableImage$lambda$16(mutableState2) + Float.intBitsToFloat((int) (offset.m4119unboximpl() & 4294967295L))), Float.valueOf(f3))).floatValue());
        } else {
            ZoomableImage$lambda$14(mutableState, 0.0f);
            ZoomableImage$lambda$17(mutableState2, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
