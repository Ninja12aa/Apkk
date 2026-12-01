package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getProductOptions$1", f = "ListProductViewModel.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$getProductOptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $color;
    final /* synthetic */ String $idUser;
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getProductOptions$1(ListProductViewModel listProductViewModel, String str, String str2, String str3, Continuation<? super ListProductViewModel$getProductOptions$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$idUser = str;
        this.$type = str2;
        this.$color = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getProductOptions$1(this.this$0, this.$idUser, this.$type, this.$color, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getProductOptions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ListProductsRepository listProductsRepository;
        Object productOptions;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        LisProductState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                listProductsRepository = this.this$0.access;
                this.label = 1;
                productOptions = listProductsRepository.getProductOptions(this.$idUser, this.$type, this.$color, this);
                if (productOptions == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                productOptions = obj;
            }
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            LisProductState lisProductState = (LisProductState) mutableStateFlow2.getValue();
            mutableStateFlow3 = this.this$0._state;
            Map mutableMap = MapsKt.toMutableMap(((LisProductState) mutableStateFlow3.getValue()).getProductOptions());
            mutableMap.put(this.$type + this.$color, (List) productOptions);
            Unit unit = Unit.INSTANCE;
            copy = lisProductState.copy((r35 & 1) != 0 ? lisProductState.products : null, (r35 & 2) != 0 ? lisProductState.productsN : null, (r35 & 4) != 0 ? lisProductState.productOptions : mutableMap, (r35 & 8) != 0 ? lisProductState.productsSearch : null, (r35 & 16) != 0 ? lisProductState.productsTop : null, (r35 & 32) != 0 ? lisProductState.productsNews : null, (r35 & 64) != 0 ? lisProductState.productsOffer : null, (r35 & 128) != 0 ? lisProductState.productsPreferences : null, (r35 & 256) != 0 ? lisProductState.countSearch : 0, (r35 & 512) != 0 ? lisProductState.noMoreResults : false, (r35 & 1024) != 0 ? lisProductState.lastSearchQuery : null, (r35 & 2048) != 0 ? lisProductState.historySearch : null, (r35 & 4096) != 0 ? lisProductState.logout : false, (r35 & 8192) != 0 ? lisProductState.progressBar : false, (r35 & 16384) != 0 ? lisProductState.emptyMessage : null, (r35 & 32768) != 0 ? lisProductState.versionApp : null, (r35 & 65536) != 0 ? lisProductState.addBagBoolean : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }
}
