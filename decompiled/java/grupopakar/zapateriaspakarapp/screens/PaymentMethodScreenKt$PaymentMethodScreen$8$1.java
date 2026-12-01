package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.State;
import androidx.core.app.NotificationCompat;
import androidx.navigation.NavHostController;
import com.grupopakar.zapateriaspakarapp.enums.StatusOrder;
import com.grupopakar.zapateriaspakarapp.models.PurchaseModel;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PaymentMethodScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$8$1", f = "PaymentMethodScreen.kt", i = {0, 1, 2}, l = {359, 367, 369}, m = "invokeSuspend", n = {NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS, NotificationCompat.CATEGORY_STATUS}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes3.dex */
final class PaymentMethodScreenKt$PaymentMethodScreen$8$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idOrder;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ Function1<String, Unit> $navigatePurchaseDetail;
    final /* synthetic */ State<BagState> $state$delegate;
    Object L$0;
    int label;

    /* compiled from: PaymentMethodScreen.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StatusOrder.values().length];
            try {
                iArr[StatusOrder.PEDIDO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StatusOrder.INCOMPLETO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StatusOrder.PROCESADO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StatusOrder.NUEVO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StatusOrder.ELIMINADO.ordinal()] = 5;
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
    PaymentMethodScreenKt$PaymentMethodScreen$8$1(DataStoreManager dataStoreManager, NavHostController navHostController, Function1<? super String, Unit> function1, String str, BagViewModel bagViewModel, State<BagState> state, Continuation<? super PaymentMethodScreenKt$PaymentMethodScreen$8$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$navController = navHostController;
        this.$navigatePurchaseDetail = function1;
        this.$idOrder = str;
        this.$bagViewModel = bagViewModel;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMethodScreenKt$PaymentMethodScreen$8$1(this.$dataStoreManager, this.$navController, this.$navigatePurchaseDetail, this.$idOrder, this.$bagViewModel, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentMethodScreenKt$PaymentMethodScreen$8$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d3 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState PaymentMethodScreen$lambda$4;
        BagState PaymentMethodScreen$lambda$42;
        StatusOrder statudValid;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                Boxing.boxBoolean(this.$navController.popBackStack());
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$bagViewModel.clearStatusValidate();
                return Unit.INSTANCE;
            }
            statudValid = (StatusOrder) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(statudValid);
            this.label = 3;
            if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            this.$bagViewModel.clearStatusValidate();
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        PaymentMethodScreen$lambda$4 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$4.getValidateStatusOrder() != null) {
            StatusOrder.Companion companion = StatusOrder.INSTANCE;
            PaymentMethodScreen$lambda$42 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
            String validateStatusOrder = PaymentMethodScreen$lambda$42.getValidateStatusOrder();
            Intrinsics.checkNotNull(validateStatusOrder);
            statudValid = companion.getStatudValid(validateStatusOrder);
            switch (WhenMappings.$EnumSwitchMapping$0[statudValid.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                    this.$bagViewModel.clearStatusValidate();
                    break;
                case 5:
                    this.L$0 = SpillingKt.nullOutSpilledVariable(statudValid);
                    this.label = 1;
                    if (Util.INSTANCE.cleanDataStorePurchase(this.$dataStoreManager, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boxing.boxBoolean(this.$navController.popBackStack());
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
                    this.$navigatePurchaseDetail.invoke(this.$idOrder);
                    this.$bagViewModel.clearStatusValidate();
                    break;
                default:
                    if (PurchaseModel.INSTANCE.getIdOrderPurchase().length() > 0 && PurchaseModel.INSTANCE.getQtyBag() > 0) {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(statudValid);
                        this.label = 2;
                        if (this.$dataStoreManager.setDataBag(Boxing.boxInt(0), Boxing.boxDouble(AudioStats.AUDIO_AMPLITUDE_NONE), Strings.accion_clear, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(statudValid);
                    this.label = 3;
                    if (this.$dataStoreManager.resetDataPurchase(this) == coroutine_suspended) {
                    }
                    this.$bagViewModel.clearStatusValidate();
                    break;
            }
        }
        return Unit.INSTANCE;
    }
}
