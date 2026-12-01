package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductShotsScreen.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ProductShotsScreenKt$ZoomableImage$1$1 implements PointerInputEventHandler {
    final /* synthetic */ MutableState<Float> $offsetX$delegate;
    final /* synthetic */ MutableState<Float> $offsetY$delegate;
    final /* synthetic */ Function1<Float, Unit> $onScaleChange;
    final /* synthetic */ MutableState<Integer> $zoomLevelIndex$delegate;
    final /* synthetic */ List<Float> $zoomLevels;

    /* JADX WARN: Multi-variable type inference failed */
    ProductShotsScreenKt$ZoomableImage$1$1(List<Float> list, Function1<? super Float, Unit> function1, MutableState<Integer> mutableState, MutableState<Float> mutableState2, MutableState<Float> mutableState3) {
        this.$zoomLevels = list;
        this.$onScaleChange = function1;
        this.$zoomLevelIndex$delegate = mutableState;
        this.$offsetX$delegate = mutableState2;
        this.$offsetY$delegate = mutableState3;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        final List<Float> list = this.$zoomLevels;
        final Function1<Float, Unit> function1 = this.$onScaleChange;
        final MutableState<Integer> mutableState = this.$zoomLevelIndex$delegate;
        final MutableState<Float> mutableState2 = this.$offsetX$delegate;
        final MutableState<Float> mutableState3 = this.$offsetY$delegate;
        Object detectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, new Function1() { // from class: com.grupopakar.zapateriaspakarapp.screens.ProductShotsScreenKt$ZoomableImage$1$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invoke$lambda$0;
                invoke$lambda$0 = ProductShotsScreenKt$ZoomableImage$1$1.invoke$lambda$0(list, function1, mutableState, mutableState2, mutableState3, (Offset) obj);
                return invoke$lambda$0;
            }
        }, null, null, null, continuation, 14, null);
        return detectTapGestures$default == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? detectTapGestures$default : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$0(List list, Function1 function1, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, Offset offset) {
        int ZoomableImage$lambda$19;
        int ZoomableImage$lambda$192;
        ZoomableImage$lambda$19 = ProductShotsScreenKt.ZoomableImage$lambda$19(mutableState);
        ProductShotsScreenKt.ZoomableImage$lambda$20(mutableState, (ZoomableImage$lambda$19 + 1) % list.size());
        ZoomableImage$lambda$192 = ProductShotsScreenKt.ZoomableImage$lambda$19(mutableState);
        float floatValue = ((Number) list.get(ZoomableImage$lambda$192)).floatValue();
        function1.invoke(Float.valueOf(floatValue));
        if (floatValue == 1.0f) {
            ProductShotsScreenKt.ZoomableImage$lambda$14(mutableState2, 0.0f);
            ProductShotsScreenKt.ZoomableImage$lambda$17(mutableState3, 0.0f);
        }
        return Unit.INSTANCE;
    }
}
