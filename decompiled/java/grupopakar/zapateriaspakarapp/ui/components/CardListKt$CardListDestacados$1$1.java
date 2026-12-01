package com.grupopakar.zapateriaspakarapp.ui.components;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CardList.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.ui.components.CardListKt$CardListDestacados$1$1", f = "CardList.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class CardListKt$CardListDestacados$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $idCliente;
    final /* synthetic */ int $idColeccion;
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ List<ProductDTO> $productos;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CardListKt$CardListDestacados$1$1(List<ProductDTO> list, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, String str, int i, Continuation<? super CardListKt$CardListDestacados$1$1> continuation) {
        super(2, continuation);
        this.$productos = list;
        this.$listProductViewModel = listProductViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$idCliente = str;
        this.$idColeccion = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CardListKt$CardListDestacados$1$1(this.$productos, this.$listProductViewModel, this.$navigationViewModel, this.$idCliente, this.$idColeccion, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CardListKt$CardListDestacados$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$productos.isEmpty()) {
            this.$listProductViewModel.getNProducts(this.$navigationViewModel, this.$idCliente, this.$idColeccion, 5);
        }
        return Unit.INSTANCE;
    }
}
