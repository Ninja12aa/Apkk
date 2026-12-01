package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.gestures.TransformableKt;
import androidx.compose.foundation.gestures.TransformableState;
import androidx.compose.foundation.gestures.TransformableStateKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import coil3.compose.SingletonSubcomposeAsyncImageKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: FullScreenImageViewer.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\n\u0010\b\u001a\u00020\tX\u008a\u008e\u0002²\u0006\n\u0010\n\u001a\u00020\u000bX\u008a\u008e\u0002"}, d2 = {"FullScreenImageViewer", "", "image", "", "onClose", "Lkotlin/Function0;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "composeApp_release", "scale", "", "offset", "Landroidx/compose/ui/geometry/Offset;"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class FullScreenImageViewerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenImageViewer$lambda$10(String str, Function0 function0, int i, Composer composer, int i2) {
        FullScreenImageViewer(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void FullScreenImageViewer(final String image, final Function0<Unit> onClose, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Composer startRestartGroup = composer.startRestartGroup(1682714636);
        if ((i & 6) == 0) {
            i2 = (startRestartGroup.changed(image) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= startRestartGroup.changedInstance(onClose) ? 32 : 16;
        }
        int i3 = i2;
        if (!startRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = startRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1682714636, i3, -1, "com.grupopakar.zapateriaspakarapp.ui.components.FullScreenImageViewer (FullScreenImageViewer.kt:22)");
            }
            Object rememberedValue = startRestartGroup.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Float.valueOf(1.0f), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            final MutableState mutableState = (MutableState) rememberedValue;
            Object rememberedValue2 = startRestartGroup.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Offset.m4098boximpl(Offset.INSTANCE.m4125getZeroF1C5BW0()), null, 2, null);
                startRestartGroup.updateRememberedValue(rememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) rememberedValue2;
            Object rememberedValue3 = startRestartGroup.rememberedValue();
            if (rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function3() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.FullScreenImageViewerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit FullScreenImageViewer$lambda$7$lambda$6;
                        FullScreenImageViewer$lambda$7$lambda$6 = FullScreenImageViewerKt.FullScreenImageViewer$lambda$7$lambda$6(MutableState.this, mutableState2, ((Float) obj).floatValue(), (Offset) obj2, ((Float) obj3).floatValue());
                        return FullScreenImageViewer$lambda$7$lambda$6;
                    }
                };
                startRestartGroup.updateRememberedValue(rememberedValue3);
            }
            TransformableState rememberTransformableState = TransformableStateKt.rememberTransformableState((Function3) rememberedValue3, startRestartGroup, 6);
            Modifier m553backgroundbw27NRU$default = BackgroundKt.m553backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m4385getTransparent0d7_KjU(), null, 2, null);
            Unit unit = Unit.INSTANCE;
            boolean z = (i3 & 112) == 32;
            FullScreenImageViewerKt$FullScreenImageViewer$1$1 rememberedValue4 = startRestartGroup.rememberedValue();
            if (z || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new FullScreenImageViewerKt$FullScreenImageViewer$1$1(onClose);
                startRestartGroup.updateRememberedValue(rememberedValue4);
            }
            Modifier pointerInput = SuspendingPointerInputFilterKt.pointerInput(m553backgroundbw27NRU$default, unit, (PointerInputEventHandler) rememberedValue4);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 733328855, "CC(Box)P(2,1,3)71@3423L130:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1323940314, "CC(Layout)P(!1,2)79@3206L23,82@3357L359:Layout.kt#80mrfh");
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(startRestartGroup, 0);
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, pointerInput);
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
            composer2 = startRestartGroup;
            SingletonSubcomposeAsyncImageKt.m8030SubcomposeAsyncImagenc27qi8(image, null, GraphicsLayerModifierKt.m4511graphicsLayerAp8cVGQ$default(TransformableKt.transformable$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), rememberTransformableState, false, false, 6, null), FullScreenImageViewer$lambda$1(mutableState), FullScreenImageViewer$lambda$1(mutableState), 0.0f, Float.intBitsToFloat((int) (FullScreenImageViewer$lambda$4(mutableState2) >> 32)), Float.intBitsToFloat((int) (FullScreenImageViewer$lambda$4(mutableState2) & 4294967295L)), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131044, null), null, ComposableSingletons$FullScreenImageViewerKt.INSTANCE.m8442getLambda$1858292327$composeApp_release(), null, null, null, null, null, null, null, 0.0f, null, 0, false, composer2, (i3 & 14) | 24624, 0, 65512);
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
            endRestartGroup.updateScope(new Function2() { // from class: com.grupopakar.zapateriaspakarapp.ui.components.FullScreenImageViewerKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit FullScreenImageViewer$lambda$10;
                    FullScreenImageViewer$lambda$10 = FullScreenImageViewerKt.FullScreenImageViewer$lambda$10(image, onClose, i, (Composer) obj, ((Integer) obj2).intValue());
                    return FullScreenImageViewer$lambda$10;
                }
            });
        }
    }

    private static final float FullScreenImageViewer$lambda$1(MutableState<Float> mutableState) {
        return mutableState.getValue().floatValue();
    }

    private static final void FullScreenImageViewer$lambda$2(MutableState<Float> mutableState, float f) {
        mutableState.setValue(Float.valueOf(f));
    }

    private static final long FullScreenImageViewer$lambda$4(MutableState<Offset> mutableState) {
        return mutableState.getValue().m4119unboximpl();
    }

    private static final void FullScreenImageViewer$lambda$5(MutableState<Offset> mutableState, long j) {
        mutableState.setValue(Offset.m4098boximpl(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FullScreenImageViewer$lambda$7$lambda$6(MutableState mutableState, MutableState mutableState2, float f, Offset offset, float f2) {
        FullScreenImageViewer$lambda$2(mutableState, RangesKt.coerceIn(FullScreenImageViewer$lambda$1(mutableState) * f, 1.0f, 5.0f));
        float coerceIn = RangesKt.coerceIn(Float.intBitsToFloat((int) (FullScreenImageViewer$lambda$4(mutableState2) >> 32)) + Float.intBitsToFloat((int) (offset.m4119unboximpl() >> 32)), -500.0f, 500.0f);
        float coerceIn2 = RangesKt.coerceIn(Float.intBitsToFloat((int) (FullScreenImageViewer$lambda$4(mutableState2) & 4294967295L)) + Float.intBitsToFloat((int) (offset.m4119unboximpl() & 4294967295L)), -500.0f, 500.0f);
        FullScreenImageViewer$lambda$5(mutableState2, Offset.m4101constructorimpl((Float.floatToRawIntBits(coerceIn2) & 4294967295L) | (Float.floatToRawIntBits(coerceIn) << 32)));
        return Unit.INSTANCE;
    }
}
