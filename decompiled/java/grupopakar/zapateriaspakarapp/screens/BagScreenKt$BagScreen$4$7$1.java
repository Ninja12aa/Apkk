package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import com.grupopakar.zapateriaspakarapp.enums.StatusOrder;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: BagScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.BagScreenKt$BagScreen$4$7$1", f = "BagScreen.kt", i = {0, 1, 2, 3, 4, 5, 6}, l = {193, 195, 196, 199, 206, 208, 209}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes3.dex */
final class BagScreenKt$BagScreen$4$7$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ Function1<String, Unit> $navigatePurchaseDetail;
    final /* synthetic */ State<BagState> $state$delegate;
    Object L$0;
    int label;

    /* compiled from: BagScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StatusOrder.values().length];
            try {
                iArr[StatusOrder.INCOMPLETO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StatusOrder.PEDIDO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StatusOrder.ELIMINADO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StatusOrder.PROCESADO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StatusOrder.NUEVO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[StatusOrder.SM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[StatusOrder.PENDIENTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[StatusOrder.PAGADO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[StatusOrder.EN_PROCESO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[StatusOrder.GUIA_GENERADA.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[StatusOrder.DISPONIBLE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[StatusOrder.EVALUADA.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[StatusOrder.PAGO_RECHAZADO.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    BagScreenKt$BagScreen$4$7$1(DataStoreManager dataStoreManager, Function1<? super String, Unit> function1, BagViewModel bagViewModel, State<BagState> state, Continuation<? super BagScreenKt$BagScreen$4$7$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$navigatePurchaseDetail = function1;
        this.$bagViewModel = bagViewModel;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BagScreenKt$BagScreen$4$7$1(this.$dataStoreManager, this.$navigatePurchaseDetail, this.$bagViewModel, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BagScreenKt$BagScreen$4$7$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x013b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0150 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState BagScreen$lambda$2;
        Object obj2;
        StatusOrder statusOrder;
        BagState BagScreen$lambda$22;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                BagScreen$lambda$2 = BagScreenKt.BagScreen$lambda$2(this.$state$delegate);
                if (BagScreen$lambda$2.getValidateStatusOrder() != null) {
                    EnumEntries<StatusOrder> entries = StatusOrder.getEntries();
                    State<BagState> state = this.$state$delegate;
                    Iterator<E> it = entries.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            String valueString = ((StatusOrder) obj2).getValueString();
                            BagScreen$lambda$22 = BagScreenKt.BagScreen$lambda$2(state);
                            if (Intrinsics.areEqual(valueString, BagScreen$lambda$22.getValidateStatusOrder())) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    statusOrder = (StatusOrder) obj2;
                    switch (statusOrder == null ? -1 : WhenMappings.$EnumSwitchMapping$0[statusOrder.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            if (PurchaseModel.INSTANCE.getQtyBag() > 0) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                                this.label = 1;
                                if (this.$dataStoreManager.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_clear, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                            this.label = 2;
                            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                            this.label = 3;
                            if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.$bagViewModel.clearStatusValidate();
                            break;
                        case 5:
                            this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                            this.label = 4;
                            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.$bagViewModel.clearStatusValidate();
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                            this.$navigatePurchaseDetail.invoke(PurchaseModel.INSTANCE.getIdOrderPurchase());
                            this.$bagViewModel.clearStatusValidate();
                            break;
                        default:
                            if (PurchaseModel.INSTANCE.getQtyBag() > 0) {
                                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                                this.label = 5;
                                if (this.$dataStoreManager.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_clear, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                            this.label = 6;
                            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                            this.label = 7;
                            if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            this.$bagViewModel.clearStatusValidate();
                            break;
                    }
                }
                return Unit.INSTANCE;
            case 1:
                statusOrder = (StatusOrder) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 2;
                if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 3;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            case 2:
                statusOrder = (StatusOrder) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 3;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            case 3:
            case 4:
            case 7:
                ResultKt.throwOnFailure(obj);
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            case 5:
                statusOrder = (StatusOrder) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 6;
                if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                }
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 7;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            case 6:
                statusOrder = (StatusOrder) this.L$0;
                ResultKt.throwOnFailure(obj);
                this.L$0 = SpillingKt.nullOutSpilledVariable(statusOrder);
                this.label = 7;
                if (this.$dataStoreManager.resetDataSendStore(this) == coroutine_suspended) {
                }
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
