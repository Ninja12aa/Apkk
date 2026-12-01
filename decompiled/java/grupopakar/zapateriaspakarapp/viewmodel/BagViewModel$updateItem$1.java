package com.grupopakar.zapateriaspakarapp.viewmodel;

import androidx.camera.video.AudioStats;
import androidx.core.view.MotionEventCompat;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.dto.MessageDTO;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: BagViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel$updateItem$1", f = "BagViewModel.kt", i = {0, 1}, l = {37, 44, MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {"updatedBagDTO", "updatedBagDTO"}, s = {"L$0", "L$0"})
/* loaded from: classes3.dex */
final class BagViewModel$updateItem$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagDTO $bagDTO;
    final /* synthetic */ String $idUser;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    Object L$0;
    int label;
    final /* synthetic */ BagViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BagViewModel$updateItem$1(BagDTO bagDTO, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, String str, Continuation<? super BagViewModel$updateItem$1> continuation) {
        super(2, continuation);
        this.$bagDTO = bagDTO;
        this.this$0 = bagViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$idUser = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagViewModel$updateItem$1(this.$bagDTO, this.this$0, this.$navigationViewModel, this.$idUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagViewModel$updateItem$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0179 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:7:0x0013, B:9:0x0147, B:11:0x0179, B:12:0x0188, B:14:0x018e, B:17:0x01a3, B:22:0x01a7, B:23:0x01ac, B:31:0x0029, B:33:0x0110, B:35:0x0034, B:37:0x009b, B:39:0x003d, B:41:0x004b, B:43:0x0053, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:55:0x012d), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagRepository bagRepository;
        Object deleteProductBag;
        BagDTO copy;
        BagRepository bagRepository2;
        Object addBag;
        BagDTO bagDTO;
        BagDTO copy2;
        BagRepository bagRepository3;
        Object addBag2;
        BagDTO bagDTO2;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        List<BagDTO> bagProducts;
        ArrayList arrayList;
        BagState copy3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            this.$navigationViewModel.showMessage(String.valueOf(e.getMessage()), SnackbarType.ERROR);
        }
        if (i != 0) {
            if (i == 1) {
                bagDTO2 = (BagDTO) this.L$0;
                ResultKt.throwOnFailure(obj);
                addBag2 = obj;
                this.this$0.updateBag(this.$navigationViewModel, this.$bagDTO.getBarcode(), bagDTO2.getCantidad(), bagDTO2.getDisponible(), ((MessageDTO) addBag2).getMensaje());
                return Unit.INSTANCE;
            }
            if (i == 2) {
                bagDTO = (BagDTO) this.L$0;
                ResultKt.throwOnFailure(obj);
                addBag = obj;
                this.this$0.updateBag(this.$navigationViewModel, this.$bagDTO.getBarcode(), bagDTO.getCantidad(), bagDTO.getDisponible(), ((MessageDTO) addBag).getMensaje());
                return Unit.INSTANCE;
            }
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            deleteProductBag = obj;
            this.$navigationViewModel.showMessage(((MessageDTO) deleteProductBag).getMensaje(), SnackbarType.SUCCESS);
            mutableStateFlow = this.this$0._state;
            mutableStateFlow2 = this.this$0._state;
            BagState bagState = (BagState) mutableStateFlow2.getValue();
            mutableStateFlow3 = this.this$0._state;
            bagProducts = ((BagState) mutableStateFlow3.getValue()).getBagProducts();
            if (bagProducts == null) {
                BagDTO bagDTO3 = this.$bagDTO;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : bagProducts) {
                    if (!Intrinsics.areEqual(((BagDTO) obj2).getBarcode(), bagDTO3.getBarcode())) {
                        arrayList2.add(obj2);
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = null;
            }
            copy3 = bagState.copy((r37 & 1) != 0 ? bagState.paymentMethod : null, (r37 & 2) != 0 ? bagState.bagProducts : arrayList, (r37 & 4) != 0 ? bagState.productGeneral : null, (r37 & 8) != 0 ? bagState.succesBagAdd : null, (r37 & 16) != 0 ? bagState.succesBagAddStore : null, (r37 & 32) != 0 ? bagState.successConfirmOrder : null, (r37 & 64) != 0 ? bagState.purchaseHistorial : null, (r37 & 128) != 0 ? bagState.purchaseDetail : null, (r37 & 256) != 0 ? bagState.paymentHistory : null, (r37 & 512) != 0 ? bagState.linkMercadoPago : null, (r37 & 1024) != 0 ? bagState.linkPayPal : null, (r37 & 2048) != 0 ? bagState.linkAplazo : null, (r37 & 4096) != 0 ? bagState.linkKueski : null, (r37 & 8192) != 0 ? bagState.linkSantander : null, (r37 & 16384) != 0 ? bagState.totalBag : null, (r37 & 32768) != 0 ? bagState.validateStatusOrder : null, (r37 & 65536) != 0 ? bagState.progressBar : false, (r37 & 131072) != 0 ? bagState.selectMPayInvoicing : null, (r37 & 262144) != 0 ? bagState.isNewLink : false);
            mutableStateFlow.setValue(copy3);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String operador = this.$bagDTO.getOperador();
        if (Intrinsics.areEqual(operador, Strings.accion_add)) {
            if (this.$bagDTO.getDisponible() > 0) {
                BagDTO bagDTO4 = this.$bagDTO;
                copy2 = bagDTO4.copy((r38 & 1) != 0 ? bagDTO4.idCliente : null, (r38 & 2) != 0 ? bagDTO4.idLinea : null, (r38 & 4) != 0 ? bagDTO4.idOrden : null, (r38 & 8) != 0 ? bagDTO4.barcode : null, (r38 & 16) != 0 ? bagDTO4.llave : null, (r38 & 32) != 0 ? bagDTO4.talla : null, (r38 & 64) != 0 ? bagDTO4.titulo : null, (r38 & 128) != 0 ? bagDTO4.imagenURL : null, (r38 & 256) != 0 ? bagDTO4.categoria : null, (r38 & 512) != 0 ? bagDTO4.cantidad : bagDTO4.getCantidad(), (r38 & 1024) != 0 ? bagDTO4.precio : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 2048) != 0 ? bagDTO4.prefioOferta : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 4096) != 0 ? bagDTO4.operador : null, (r38 & 8192) != 0 ? bagDTO4.descuentoCF : 0, (r38 & 16384) != 0 ? bagDTO4.disponible : this.$bagDTO.getDisponible() - 1, (r38 & 32768) != 0 ? bagDTO4.tiendaDestino : null, (r38 & 65536) != 0 ? bagDTO4.fechaPromesa : null, (r38 & 131072) != 0 ? bagDTO4.messageSuccess : null);
                bagRepository3 = this.this$0.access;
                BagDTO bagDTO5 = this.$bagDTO;
                bagDTO5.setCantidad(1);
                this.L$0 = copy2;
                this.label = 1;
                addBag2 = bagRepository3.addBag(bagDTO5, this);
                if (addBag2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bagDTO2 = copy2;
                this.this$0.updateBag(this.$navigationViewModel, this.$bagDTO.getBarcode(), bagDTO2.getCantidad(), bagDTO2.getDisponible(), ((MessageDTO) addBag2).getMensaje());
            }
        } else if (Intrinsics.areEqual(operador, Strings.accion_del)) {
            if (this.$bagDTO.getCantidad() > 0) {
                BagDTO bagDTO6 = this.$bagDTO;
                copy = bagDTO6.copy((r38 & 1) != 0 ? bagDTO6.idCliente : null, (r38 & 2) != 0 ? bagDTO6.idLinea : null, (r38 & 4) != 0 ? bagDTO6.idOrden : null, (r38 & 8) != 0 ? bagDTO6.barcode : null, (r38 & 16) != 0 ? bagDTO6.llave : null, (r38 & 32) != 0 ? bagDTO6.talla : null, (r38 & 64) != 0 ? bagDTO6.titulo : null, (r38 & 128) != 0 ? bagDTO6.imagenURL : null, (r38 & 256) != 0 ? bagDTO6.categoria : null, (r38 & 512) != 0 ? bagDTO6.cantidad : bagDTO6.getCantidad(), (r38 & 1024) != 0 ? bagDTO6.precio : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 2048) != 0 ? bagDTO6.prefioOferta : AudioStats.AUDIO_AMPLITUDE_NONE, (r38 & 4096) != 0 ? bagDTO6.operador : null, (r38 & 8192) != 0 ? bagDTO6.descuentoCF : 0, (r38 & 16384) != 0 ? bagDTO6.disponible : this.$bagDTO.getDisponible() + 1, (r38 & 32768) != 0 ? bagDTO6.tiendaDestino : null, (r38 & 65536) != 0 ? bagDTO6.fechaPromesa : null, (r38 & 131072) != 0 ? bagDTO6.messageSuccess : null);
                bagRepository2 = this.this$0.access;
                BagDTO bagDTO7 = this.$bagDTO;
                bagDTO7.setCantidad(1);
                this.L$0 = copy;
                this.label = 2;
                addBag = bagRepository2.addBag(bagDTO7, this);
                if (addBag == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bagDTO = copy;
                this.this$0.updateBag(this.$navigationViewModel, this.$bagDTO.getBarcode(), bagDTO.getCantidad(), bagDTO.getDisponible(), ((MessageDTO) addBag).getMensaje());
            } else {
                bagRepository = this.this$0.access;
                this.label = 3;
                deleteProductBag = bagRepository.deleteProductBag(this.$bagDTO.getBarcode(), this.$idUser, this);
                if (deleteProductBag == coroutine_suspended) {
                    return coroutine_suspended;
                }
                this.$navigationViewModel.showMessage(((MessageDTO) deleteProductBag).getMensaje(), SnackbarType.SUCCESS);
                mutableStateFlow = this.this$0._state;
                mutableStateFlow2 = this.this$0._state;
                BagState bagState2 = (BagState) mutableStateFlow2.getValue();
                mutableStateFlow3 = this.this$0._state;
                bagProducts = ((BagState) mutableStateFlow3.getValue()).getBagProducts();
                if (bagProducts == null) {
                }
                copy3 = bagState2.copy((r37 & 1) != 0 ? bagState2.paymentMethod : null, (r37 & 2) != 0 ? bagState2.bagProducts : arrayList, (r37 & 4) != 0 ? bagState2.productGeneral : null, (r37 & 8) != 0 ? bagState2.succesBagAdd : null, (r37 & 16) != 0 ? bagState2.succesBagAddStore : null, (r37 & 32) != 0 ? bagState2.successConfirmOrder : null, (r37 & 64) != 0 ? bagState2.purchaseHistorial : null, (r37 & 128) != 0 ? bagState2.purchaseDetail : null, (r37 & 256) != 0 ? bagState2.paymentHistory : null, (r37 & 512) != 0 ? bagState2.linkMercadoPago : null, (r37 & 1024) != 0 ? bagState2.linkPayPal : null, (r37 & 2048) != 0 ? bagState2.linkAplazo : null, (r37 & 4096) != 0 ? bagState2.linkKueski : null, (r37 & 8192) != 0 ? bagState2.linkSantander : null, (r37 & 16384) != 0 ? bagState2.totalBag : null, (r37 & 32768) != 0 ? bagState2.validateStatusOrder : null, (r37 & 65536) != 0 ? bagState2.progressBar : false, (r37 & 131072) != 0 ? bagState2.selectMPayInvoicing : null, (r37 & 262144) != 0 ? bagState2.isNewLink : false);
                mutableStateFlow.setValue(copy3);
            }
        }
        return Unit.INSTANCE;
    }
}
