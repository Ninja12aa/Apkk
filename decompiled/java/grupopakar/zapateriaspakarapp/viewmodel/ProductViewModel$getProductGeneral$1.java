package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.ProductRepository;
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

/* compiled from: ProductViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.ProductViewModel$getProductGeneral$1", f = "ProductViewModel.kt", i = {}, l = {77, 80}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class ProductViewModel$getProductGeneral$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ ProductViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ProductViewModel$getProductGeneral$1(ProductViewModel productViewModel, String str, String str2, NavigationViewModel navigationViewModel, Continuation<? super ProductViewModel$getProductGeneral$1> continuation) {
        super(2, continuation);
        this.this$0 = productViewModel;
        this.$code = str;
        this.$idUser = str2;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductViewModel$getProductGeneral$1(this.this$0, this.$code, this.$idUser, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductViewModel$getProductGeneral$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        Object showProgressBar;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        ProductRepository productRepository;
        MutableStateFlow mutableStateFlow5;
        MutableStateFlow mutableStateFlow6;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            mutableStateFlow.setValue(ProductState.copy$default((ProductState) mutableStateFlow2.getValue(), null, null, null, null, false, 15, null));
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            showProgressBar = this.this$0.showProgressBar(this);
            if (showProgressBar == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ProductDTO productDTO = (ProductDTO) obj;
                mutableStateFlow5 = this.this$0._state;
                mutableStateFlow6 = this.this$0._state;
                mutableStateFlow5.setValue(ProductState.copy$default((ProductState) mutableStateFlow6.getValue(), productDTO, null, null, null, false, 14, null));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        mutableStateFlow3 = this.this$0._state;
        mutableStateFlow4 = this.this$0._state;
        mutableStateFlow3.setValue(ProductState.copy$default((ProductState) mutableStateFlow4.getValue(), null, null, null, null, false, 30, null));
        productRepository = this.this$0.access;
        this.label = 2;
        obj = productRepository.getProductGeneral(this.$code, this.$idUser, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        ProductDTO productDTO2 = (ProductDTO) obj;
        mutableStateFlow5 = this.this$0._state;
        mutableStateFlow6 = this.this$0._state;
        mutableStateFlow5.setValue(ProductState.copy$default((ProductState) mutableStateFlow6.getValue(), productDTO2, null, null, null, false, 14, null));
        return Unit.INSTANCE;
    }
}
