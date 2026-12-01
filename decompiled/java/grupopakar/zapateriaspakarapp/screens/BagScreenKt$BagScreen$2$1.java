package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.grupopakar.zapateriaspakarapp.dto.BagDTO;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BagScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$BagScreen$2$1", f = "BagScreen.kt", i = {}, l = {60, 62, RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 68, 72, 73, 79, 80, 81, 82, 85}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class BagScreenKt$BagScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Function1<String, Unit> $navigateAddressSelect;
    final /* synthetic */ Function3<String, String, String, Unit> $navigatePaymentMethod;
    final /* synthetic */ MutableState<Boolean> $pagar$delegate;
    final /* synthetic */ State<BagState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BagScreenKt$BagScreen$2$1(DataStoreManager dataStoreManager, Function1<? super String, Unit> function1, Function3<? super String, ? super String, ? super String, Unit> function3, BagViewModel bagViewModel, State<BagState> state, MutableState<Boolean> mutableState, MutableState<String> mutableState2, Continuation<? super BagScreenKt$BagScreen$2$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$navigateAddressSelect = function1;
        this.$navigatePaymentMethod = function3;
        this.$bagViewModel = bagViewModel;
        this.$state$delegate = state;
        this.$pagar$delegate = mutableState;
        this.$user$delegate = mutableState2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagScreenKt$BagScreen$2$1(this.$dataStoreManager, this.$navigateAddressSelect, this.$navigatePaymentMethod, this.$bagViewModel, this.$state$delegate, this.$pagar$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagScreenKt$BagScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x036f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x035f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x034f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0328 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0164  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState BagScreen$lambda$2;
        BagState BagScreen$lambda$22;
        boolean BagScreen$lambda$4;
        BagState BagScreen$lambda$23;
        BagState BagScreen$lambda$24;
        BagState BagScreen$lambda$25;
        BagState BagScreen$lambda$26;
        BagState BagScreen$lambda$27;
        BagState BagScreen$lambda$28;
        BagState BagScreen$lambda$29;
        BagState BagScreen$lambda$210;
        BagState BagScreen$lambda$211;
        DataStoreManager dataStoreManager;
        BagState BagScreen$lambda$212;
        String str;
        BagState BagScreen$lambda$213;
        String tiendaDestino;
        String BagScreen$lambda$8;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                BagScreen$lambda$2 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                List<BagDTO> bagProducts = BagScreen$lambda$2.getBagProducts();
                double d = AudioStats.AUDIO_AMPLITUDE_NONE;
                if (bagProducts != null) {
                    BagScreen$lambda$22 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                    List<BagDTO> bagProducts2 = BagScreen$lambda$22.getBagProducts();
                    Intrinsics.checkNotNull(bagProducts2);
                    if (!bagProducts2.isEmpty()) {
                        BagScreen$lambda$4 = BagScreenKt.BagScreen$lambda$4(this.$pagar$delegate);
                        if (BagScreen$lambda$4) {
                            DataStoreManager dataStoreManager2 = this.$dataStoreManager;
                            BagScreen$lambda$25 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                            List<BagDTO> bagProducts3 = BagScreen$lambda$25.getBagProducts();
                            Intrinsics.checkNotNull(bagProducts3);
                            Iterator<T> it = bagProducts3.iterator();
                            int i = 0;
                            while (it.hasNext()) {
                                i += ((BagDTO) it.next()).getCantidad();
                            }
                            Integer boxInt = Boxing.boxInt(i);
                            BagScreen$lambda$26 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                            List<BagDTO> bagProducts4 = BagScreen$lambda$26.getBagProducts();
                            Intrinsics.checkNotNull(bagProducts4);
                            Iterator<T> it2 = bagProducts4.iterator();
                            while (it2.hasNext()) {
                                d += r11.getCantidad() * ((BagDTO) it2.next()).getPrecio();
                            }
                            this.label = 1;
                            if (dataStoreManager2.setDataBag(boxInt, Boxing.boxDouble(d), Strings.accion_set, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            if (!Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                                DataStoreManager dataStoreManager3 = this.$dataStoreManager;
                                BagScreen$lambda$29 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                                List<BagDTO> bagProducts5 = BagScreen$lambda$29.getBagProducts();
                                Intrinsics.checkNotNull(bagProducts5);
                                this.label = 2;
                                if (DataStoreManager.setDataStore$default(dataStoreManager3, null, null, null, null, null, null, null, null, null, null, bagProducts5.get(0).getIdOrden(), null, null, null, null, null, null, Strings.lb_domicilio, null, null, null, null, null, null, this, 16645119, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Function1<String, Unit> function1 = this.$navigateAddressSelect;
                                BagScreen$lambda$210 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                                List<BagDTO> bagProducts6 = BagScreen$lambda$210.getBagProducts();
                                Intrinsics.checkNotNull(bagProducts6);
                                function1.invoke(bagProducts6.get(0).getIdOrden());
                                Unit unit = Unit.INSTANCE;
                                BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                                Unit unit2 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            }
                            if (Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_tienda)) {
                                DataStoreManager dataStoreManager4 = this.$dataStoreManager;
                                BagScreen$lambda$28 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                                List<BagDTO> bagProducts7 = BagScreen$lambda$28.getBagProducts();
                                Intrinsics.checkNotNull(bagProducts7);
                                this.label = 3;
                                if (DataStoreManager.setDataStore$default(dataStoreManager4, null, null, null, null, null, null, null, null, null, null, bagProducts7.get(0).getIdOrden(), null, null, null, null, null, null, Strings.lb_tienda, null, null, null, null, null, null, this, 16645119, null) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                Function3<String, String, String, Unit> function3 = this.$navigatePaymentMethod;
                                BagScreen$lambda$211 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                                List<BagDTO> bagProducts8 = BagScreen$lambda$211.getBagProducts();
                                Intrinsics.checkNotNull(bagProducts8);
                                function3.invoke(bagProducts8.get(0).getIdOrden(), PurchaseModel.INSTANCE.getIdStore(), Strings.lb_tienda);
                                Unit unit3 = Unit.INSTANCE;
                                BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                                Unit unit22 = Unit.INSTANCE;
                                return Unit.INSTANCE;
                            }
                            DataStoreManager dataStoreManager5 = this.$dataStoreManager;
                            BagScreen$lambda$27 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                            List<BagDTO> bagProducts9 = BagScreen$lambda$27.getBagProducts();
                            Intrinsics.checkNotNull(bagProducts9);
                            this.label = 4;
                            if (DataStoreManager.setDataStore$default(dataStoreManager5, null, null, null, null, null, null, null, null, null, null, bagProducts9.get(0).getIdOrden(), null, null, null, null, null, null, "", null, null, null, null, null, null, this, 16645119, null) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                            Unit unit222 = Unit.INSTANCE;
                            return Unit.INSTANCE;
                        }
                        DataStoreManager dataStoreManager6 = this.$dataStoreManager;
                        BagScreen$lambda$23 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                        List<BagDTO> bagProducts10 = BagScreen$lambda$23.getBagProducts();
                        Intrinsics.checkNotNull(bagProducts10);
                        Iterator<T> it3 = bagProducts10.iterator();
                        int i2 = 0;
                        while (it3.hasNext()) {
                            i2 += ((BagDTO) it3.next()).getCantidad();
                        }
                        Integer boxInt2 = Boxing.boxInt(i2);
                        BagScreen$lambda$24 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                        List<BagDTO> bagProducts11 = BagScreen$lambda$24.getBagProducts();
                        Intrinsics.checkNotNull(bagProducts11);
                        Iterator<T> it4 = bagProducts11.iterator();
                        while (it4.hasNext()) {
                            d += r11.getCantidad() * ((BagDTO) it4.next()).getPrecio();
                        }
                        this.label = 5;
                        if (dataStoreManager6.setDataBag(boxInt2, Boxing.boxDouble(d), Strings.accion_set, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        dataStoreManager = this.$dataStoreManager;
                        BagScreen$lambda$212 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                        List<BagDTO> bagProducts12 = BagScreen$lambda$212.getBagProducts();
                        Intrinsics.checkNotNull(bagProducts12);
                        str = bagProducts12.get(0).getFechaPromesa().length() <= 0 ? Strings.lb_tienda : Strings.lb_domicilio;
                        BagScreen$lambda$213 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                        List<BagDTO> bagProducts13 = BagScreen$lambda$213.getBagProducts();
                        Intrinsics.checkNotNull(bagProducts13);
                        tiendaDestino = bagProducts13.get(0).getTiendaDestino();
                        if (tiendaDestino.length() == 0) {
                            tiendaDestino = "";
                        }
                        this.label = 6;
                        if (DataStoreManager.setDataStore$default(dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, tiendaDestino, null, null, null, null, this, 16121855, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    this.label = 7;
                    if (this.$dataStoreManager.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_set, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 8;
                    if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 9;
                    if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 10;
                    if (this.$dataStoreManager.resetDataSendStoreNow(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Unit unit4 = Unit.INSTANCE;
                    return Unit.INSTANCE;
                }
                this.label = 11;
                if (this.$dataStoreManager.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_set, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                BagViewModel bagViewModel = this.$bagViewModel;
                BagScreen$lambda$8 = BagScreenKt.BagScreen$lambda$8(this.$user$delegate);
                bagViewModel.showBag(BagScreen$lambda$8);
                Unit unit5 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 1:
                ResultKt.throwOnFailure(obj);
                if (!Intrinsics.areEqual(PurchaseModel.INSTANCE.getTypeSend(), Strings.lb_domicilio)) {
                }
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                Function1<String, Unit> function12 = this.$navigateAddressSelect;
                BagScreen$lambda$210 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                List<BagDTO> bagProducts62 = BagScreen$lambda$210.getBagProducts();
                Intrinsics.checkNotNull(bagProducts62);
                function12.invoke(bagProducts62.get(0).getIdOrden());
                Unit unit6 = Unit.INSTANCE;
                BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                Unit unit2222 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 3:
                ResultKt.throwOnFailure(obj);
                Function3<String, String, String, Unit> function32 = this.$navigatePaymentMethod;
                BagScreen$lambda$211 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                List<BagDTO> bagProducts82 = BagScreen$lambda$211.getBagProducts();
                Intrinsics.checkNotNull(bagProducts82);
                function32.invoke(bagProducts82.get(0).getIdOrden(), PurchaseModel.INSTANCE.getIdStore(), Strings.lb_tienda);
                Unit unit32 = Unit.INSTANCE;
                BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                Unit unit22222 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 4:
                ResultKt.throwOnFailure(obj);
                BagScreenKt.BagScreen$lambda$5(this.$pagar$delegate, false);
                Unit unit222222 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 5:
                ResultKt.throwOnFailure(obj);
                dataStoreManager = this.$dataStoreManager;
                BagScreen$lambda$212 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                List<BagDTO> bagProducts122 = BagScreen$lambda$212.getBagProducts();
                Intrinsics.checkNotNull(bagProducts122);
                if (bagProducts122.get(0).getFechaPromesa().length() <= 0) {
                }
                BagScreen$lambda$213 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                List<BagDTO> bagProducts132 = BagScreen$lambda$213.getBagProducts();
                Intrinsics.checkNotNull(bagProducts132);
                tiendaDestino = bagProducts132.get(0).getTiendaDestino();
                if (tiendaDestino.length() == 0) {
                }
                this.label = 6;
                if (DataStoreManager.setDataStore$default(dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, tiendaDestino, null, null, null, null, this, 16121855, null) == coroutine_suspended) {
                }
                return Unit.INSTANCE;
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 7:
                ResultKt.throwOnFailure(obj);
                this.label = 8;
                if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                }
                this.label = 9;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.label = 10;
                if (this.$dataStoreManager.resetDataSendStoreNow(this) == coroutine_suspended) {
                }
                Unit unit42 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(obj);
                this.label = 9;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.label = 10;
                if (this.$dataStoreManager.resetDataSendStoreNow(this) == coroutine_suspended) {
                }
                Unit unit422 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 9:
                ResultKt.throwOnFailure(obj);
                this.label = 10;
                if (this.$dataStoreManager.resetDataSendStoreNow(this) == coroutine_suspended) {
                }
                Unit unit4222 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 10:
                ResultKt.throwOnFailure(obj);
                Unit unit42222 = Unit.INSTANCE;
                return Unit.INSTANCE;
            case 11:
                ResultKt.throwOnFailure(obj);
                BagViewModel bagViewModel2 = this.$bagViewModel;
                BagScreen$lambda$8 = BagScreenKt.BagScreen$lambda$8(this.$user$delegate);
                bagViewModel2.showBag(BagScreen$lambda$8);
                Unit unit52 = Unit.INSTANCE;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
