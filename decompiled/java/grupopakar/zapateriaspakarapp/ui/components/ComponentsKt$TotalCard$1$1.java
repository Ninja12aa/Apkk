package com.grupopakar.zapateriaspakarapp.ui.components;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: Components.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.ComponentsKt$TotalCard$1$1", f = "Components.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ComponentsKt$TotalCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Double> $progress$delegate;
    final /* synthetic */ double $subtotal;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ComponentsKt$TotalCard$1$1(double d, MutableState<Double> mutableState, Continuation<? super ComponentsKt$TotalCard$1$1> continuation) {
        super(2, continuation);
        this.$subtotal = d;
        this.$progress$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComponentsKt$TotalCard$1$1(this.$subtotal, this.$progress$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ComponentsKt$TotalCard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        double d;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MutableState<Double> mutableState = this.$progress$delegate;
        if (PurchaseModel.INSTANCE.getTypeSend().length() > 0 && Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
            d = this.$subtotal / 500.0d;
        } else {
            d = this.$subtotal;
        }
        ComponentsKt.TotalCard$lambda$136(mutableState, d);
        return Unit.INSTANCE;
    }
}
