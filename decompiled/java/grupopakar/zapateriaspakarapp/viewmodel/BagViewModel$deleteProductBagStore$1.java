package com.grupopakar.zapateriaspakarapp.viewmodel;

import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.enums.SnackbarType;
import com.grupopakar.zapateriaspakarapp.repository.BagRepository;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$deleteProductBagStore$1", f = "BagViewModel.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagViewModel$deleteProductBagStore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $codeVariant;
    final /* synthetic */ int $idLine;
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$deleteProductBagStore$1(BagViewModel bagViewModel, String str, int i, String str2, NavigationViewModel navigationViewModel, Continuation<? super BagViewModel$deleteProductBagStore$1> continuation) {
        super(2, continuation);
        this.this$0 = bagViewModel;
        this.$codeVariant = str;
        this.$idLine = i;
        this.$idUser = str2;
        this.$navigationViewModel = navigationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$deleteProductBagStore$1(this.this$0, this.$codeVariant, this.$idLine, this.$idUser, this.$navigationViewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$deleteProductBagStore$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object deleteProductBagStore;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        ArrayList arrayList;
        BagState copy;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bagRepository = this.this$0.access;
                this.label = 1;
                deleteProductBagStore = bagRepository.deleteProductBagStore(this.$codeVariant, this.$idLine, this.$idUser, this);
                if (deleteProductBagStore == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                deleteProductBagStore = obj;
            }
            String str = (String) deleteProductBagStore;
            this.$navigationViewModel.showMessage(StringsKt.replace$default(str, str, Strings.mensaje_producto_eliminado, false, 4, (Object) null), SnackbarType.SUCCESS);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            BagState bagState = (BagState) mutableStateFlow2.getValue();
            mutableStateFlow3 = this.this$0._state;
            List<BagDTO> bagProducts = ((BagState) mutableStateFlow3.getValue()).getBagProducts();
            if (bagProducts != null) {
                int i2 = this.$idLine;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : bagProducts) {
                    Integer idLinea = ((BagDTO) obj2).getIdLinea();
                    if (idLinea != null && idLinea.intValue() == i2) {
                    }
                    arrayList2.add(obj2);
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            copy = bagState.copy((r37 & 1) != 0 ? bagState.paymentMethod : null, (r37 & 2) != 0 ? bagState.bagProducts : arrayList, (r37 & 4) != 0 ? bagState.productGeneral : null, (r37 & 8) != 0 ? bagState.succesBagAdd : null, (r37 & 16) != 0 ? bagState.succesBagAddStore : null, (r37 & 32) != 0 ? bagState.successConfirmOrder : null, (r37 & 64) != 0 ? bagState.purchaseHistorial : null, (r37 & 128) != 0 ? bagState.purchaseDetail : null, (r37 & 256) != 0 ? bagState.paymentHistory : null, (r37 & 512) != 0 ? bagState.linkMercadoPago : null, (r37 & 1024) != 0 ? bagState.linkPayPal : null, (r37 & 2048) != 0 ? bagState.linkAplazo : null, (r37 & 4096) != 0 ? bagState.linkKueski : null, (r37 & 8192) != 0 ? bagState.linkSantander : null, (r37 & 16384) != 0 ? bagState.totalBag : null, (r37 & 32768) != 0 ? bagState.validateStatusOrder : null, (r37 & 65536) != 0 ? bagState.progressBar : false, (r37 & 131072) != 0 ? bagState.selectMPayInvoicing : null, (r37 & 262144) != 0 ? bagState.isNewLink : false);
            mutableStateFlow.setValue(copy);
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        return Unit.INSTANCE;
    }
}
