package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.VersionDTO;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getValidaVersion$1", f = "ListProductViewModel.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ListProductViewModel$getValidaVersion$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $origenApp;
    final /* synthetic */ String $valor;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getValidaVersion$1(ListProductViewModel listProductViewModel, String str, int i, Continuation<? super ListProductViewModel$getValidaVersion$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$valor = str;
        this.$origenApp = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getValidaVersion$1(this.this$0, this.$valor, this.$origenApp, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getValidaVersion$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ListProductsRepository listProductsRepository;
        Object validaVersion;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LisProductState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                listProductsRepository = this.this$0.access;
                this.label = 1;
                validaVersion = listProductsRepository.getValidaVersion(this.$valor, this.$origenApp, this);
                if (validaVersion == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                validaVersion = obj;
            }
            VersionDTO versionDTO = (VersionDTO) validaVersion;
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : versionDTO, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            System.out.println((Object) e.getMessage());
        }
        return Unit.INSTANCE;
    }
}
