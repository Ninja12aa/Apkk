package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ConfigInitDTO;
import com.grupopakar.zapateriaspakarapp.repository.ListProductsRepository;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: ListProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel$getConfigInit$1", f = "ListProductViewModel.kt", i = {1, 1, 2, 2}, l = {328, 330, 336}, m = "invokeSuspend", n = {"configInit", "configInitDTO", "configInit", "configInitDTO"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes3.dex */
final class ListProductViewModel$getConfigInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idUser;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ListProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ListProductViewModel$getConfigInit$1(ListProductViewModel listProductViewModel, String str, DataStoreManager dataStoreManager, Continuation<? super ListProductViewModel$getConfigInit$1> continuation) {
        super(2, continuation);
        this.this$0 = listProductViewModel;
        this.$idUser = str;
        this.$dataStoreManager = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ListProductViewModel$getConfigInit$1(this.this$0, this.$idUser, this.$dataStoreManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ListProductViewModel$getConfigInit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d0 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ListProductsRepository listProductsRepository;
        Object configInit;
        List list;
        ConfigInitDTO configInitDTO;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        LisProductState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            System.out.println((Object) e.getMessage());
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            listProductsRepository = this.this$0.access;
            this.label = 1;
            configInit = listProductsRepository.getConfigInit(this.$idUser, this);
            if (configInit == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    mutableStateFlow = this.this$0._state;
                    mutableStateFlow2 = this.this$0._state;
                    copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : true);
                    mutableStateFlow.setValue(copy);
                    return Unit.INSTANCE;
                }
                configInitDTO = (ConfigInitDTO) this.L$1;
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(list);
                this.L$1 = SpillingKt.nullOutSpilledVariable(configInitDTO);
                this.label = 3;
                if (DataStoreManager.setDataBag$default(this.$dataStoreManager, Boxing.boxInt(configInitDTO.getBolsaItems()), null, null, this, 6, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow = this.this$0._state;
                mutableStateFlow2 = this.this$0._state;
                copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : true);
                mutableStateFlow.setValue(copy);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            configInit = obj;
        }
        List list2 = (List) configInit;
        ConfigInitDTO configInitDTO2 = (ConfigInitDTO) list2.get(0);
        String tipoVenta = configInitDTO2.getTipoVenta();
        String ordenActiva = configInitDTO2.getOrdenActiva();
        String idAlmacen = configInitDTO2.getIdAlmacen();
        String almacenNombre = configInitDTO2.getAlmacenNombre();
        this.L$0 = SpillingKt.nullOutSpilledVariable(list2);
        this.L$1 = configInitDTO2;
        this.label = 2;
        if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, ordenActiva, null, null, null, null, null, null, tipoVenta, null, idAlmacen, almacenNombre, null, null, null, this, 15072255, null) == coroutine_suspended) {
            return coroutine_suspended;
        }
        list = list2;
        configInitDTO = configInitDTO2;
        this.L$0 = SpillingKt.nullOutSpilledVariable(list);
        this.L$1 = SpillingKt.nullOutSpilledVariable(configInitDTO);
        this.label = 3;
        if (DataStoreManager.setDataBag$default(this.$dataStoreManager, Boxing.boxInt(configInitDTO.getBolsaItems()), null, null, this, 6, null) == coroutine_suspended) {
        }
        mutableStateFlow = this.this$0._state;
        mutableStateFlow2 = this.this$0._state;
        copy = r3.copy((r35 & 1) != 0 ? r3.products : null, (r35 & 2) != 0 ? r3.productsN : null, (r35 & 4) != 0 ? r3.productOptions : null, (r35 & 8) != 0 ? r3.productsSearch : null, (r35 & 16) != 0 ? r3.productsTop : null, (r35 & 32) != 0 ? r3.productsNews : null, (r35 & 64) != 0 ? r3.productsOffer : null, (r35 & 128) != 0 ? r3.productsPreferences : null, (r35 & 256) != 0 ? r3.countSearch : 0, (r35 & 512) != 0 ? r3.noMoreResults : false, (r35 & 1024) != 0 ? r3.lastSearchQuery : null, (r35 & 2048) != 0 ? r3.historySearch : null, (r35 & 4096) != 0 ? r3.logout : false, (r35 & 8192) != 0 ? r3.progressBar : false, (r35 & 16384) != 0 ? r3.emptyMessage : null, (r35 & 32768) != 0 ? r3.versionApp : null, (r35 & 65536) != 0 ? ((LisProductState) mutableStateFlow2.getValue()).addBagBoolean : true);
        mutableStateFlow.setValue(copy);
        return Unit.INSTANCE;
    }
}
