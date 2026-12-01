package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.dto.SizeDTO;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ProductScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1", f = "ProductScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isSelected;
    final /* synthetic */ MutableState<Boolean> $showOption$delegate;
    final /* synthetic */ SizeDTO $talla;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1(boolean z, SizeDTO sizeDTO, MutableState<Boolean> mutableState, Continuation<? super ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1> continuation) {
        super(2, continuation);
        this.$isSelected = z;
        this.$talla = sizeDTO;
        this.$showOption$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1(this.$isSelected, this.$talla, this.$showOption$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductScreenKt$ProductScreen$8$1$1$2$1$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$isSelected) {
            ProductScreenKt.ProductScreen$lambda$29(this.$showOption$delegate, this.$talla.getCantidad() > 0);
        }
        return Unit.INSTANCE;
    }
}
