package com.grupopakar.zapateriaspakarapp.screens;

import androidx.camera.video.AudioStats;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.PaymentSantanderDTO;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagState;
import com.grupopakar.zapateriaspakarapp.viewmodel.BagViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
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

/* compiled from: PaymentMethodScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1", f = "PaymentMethodScreen.kt", i = {4}, l = {266, 270, 274, 278, 294}, m = "invokeSuspend", n = {"linkSantander"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ BagViewModel $bagViewModel;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idOrder;
    final /* synthetic */ MutableState<String> $linkValido$delegate;
    final /* synthetic */ Function1<String, Unit> $navigatePurchaseDetail;
    final /* synthetic */ Function3<String, String, Boolean, Unit> $navigateWebView;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<BagState> $state$delegate;
    final /* synthetic */ String $typeSend;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1(DataStoreManager dataStoreManager, String str, String str2, BagViewModel bagViewModel, NavigationViewModel navigationViewModel, Function3<? super String, ? super String, ? super Boolean, Unit> function3, Function1<? super String, Unit> function1, State<BagState> state, MutableState<String> mutableState, Continuation<? super PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$typeSend = str;
        this.$idOrder = str2;
        this.$bagViewModel = bagViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$navigateWebView = function3;
        this.$navigatePurchaseDetail = function1;
        this.$state$delegate = state;
        this.$linkValido$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1(this.$dataStoreManager, this.$typeSend, this.$idOrder, this.$bagViewModel, this.$navigationViewModel, this.$navigateWebView, this.$navigatePurchaseDetail, this.$state$delegate, this.$linkValido$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentMethodScreenKt$PaymentMethodScreen$5$2$1$1$1$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        BagState PaymentMethodScreen$lambda$4;
        BagState PaymentMethodScreen$lambda$42;
        BagState PaymentMethodScreen$lambda$43;
        BagState PaymentMethodScreen$lambda$44;
        BagState PaymentMethodScreen$lambda$45;
        BagState PaymentMethodScreen$lambda$46;
        BagState PaymentMethodScreen$lambda$47;
        BagState PaymentMethodScreen$lambda$48;
        BagState PaymentMethodScreen$lambda$49;
        BagState PaymentMethodScreen$lambda$410;
        BagState PaymentMethodScreen$lambda$411;
        BagState PaymentMethodScreen$lambda$412;
        BagState PaymentMethodScreen$lambda$413;
        BagState PaymentMethodScreen$lambda$414;
        BagState PaymentMethodScreen$lambda$415;
        String str;
        BagState PaymentMethodScreen$lambda$416;
        BagState PaymentMethodScreen$lambda$417;
        BagState PaymentMethodScreen$lambda$418;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentMethodScreen$lambda$4 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
            if (PaymentMethodScreen$lambda$4.getLinkMercadoPago() != null) {
                MutableState<String> mutableState = this.$linkValido$delegate;
                PaymentMethodScreen$lambda$42 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                String linkMercadoPago = PaymentMethodScreen$lambda$42.getLinkMercadoPago();
                Intrinsics.checkNotNull(linkMercadoPago);
                mutableState.setValue(linkMercadoPago);
                DataStoreManager dataStoreManager = this.$dataStoreManager;
                PaymentMethodScreen$lambda$43 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                String linkMercadoPago2 = PaymentMethodScreen$lambda$43.getLinkMercadoPago();
                Intrinsics.checkNotNull(linkMercadoPago2);
                this.label = 1;
                if (DataStoreManager.setDataStore$default(dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, linkMercadoPago2, null, null, null, null, null, null, null, null, null, null, null, this, 16773119, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    PaymentMethodScreen$lambda$47 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$47.getLinkAplazo() != null) {
                        MutableState<String> mutableState2 = this.$linkValido$delegate;
                        PaymentMethodScreen$lambda$48 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                        String linkAplazo = PaymentMethodScreen$lambda$48.getLinkAplazo();
                        Intrinsics.checkNotNull(linkAplazo);
                        mutableState2.setValue(linkAplazo);
                        DataStoreManager dataStoreManager2 = this.$dataStoreManager;
                        PaymentMethodScreen$lambda$49 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                        String linkAplazo2 = PaymentMethodScreen$lambda$49.getLinkAplazo();
                        Intrinsics.checkNotNull(linkAplazo2);
                        this.label = 3;
                        if (DataStoreManager.setDataStore$default(dataStoreManager2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, linkAplazo2, null, null, null, null, null, null, null, null, null, this, 16760831, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    PaymentMethodScreen$lambda$410 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$410.getLinkKueski() != null) {
                    }
                    PaymentMethodScreen$lambda$413 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$413.getTotalBag() != null) {
                    }
                    PaymentMethodScreen$lambda$414 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$414.getLinkSantander() != null) {
                    }
                    PaymentMethodScreen$lambda$418 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$418.getSuccessConfirmOrder() != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i == 3) {
                    ResultKt.throwOnFailure(obj);
                    PaymentMethodScreen$lambda$410 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$410.getLinkKueski() != null) {
                        MutableState<String> mutableState3 = this.$linkValido$delegate;
                        PaymentMethodScreen$lambda$411 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                        String linkKueski = PaymentMethodScreen$lambda$411.getLinkKueski();
                        Intrinsics.checkNotNull(linkKueski);
                        mutableState3.setValue(linkKueski);
                        DataStoreManager dataStoreManager3 = this.$dataStoreManager;
                        PaymentMethodScreen$lambda$412 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                        String linkKueski2 = PaymentMethodScreen$lambda$412.getLinkKueski();
                        Intrinsics.checkNotNull(linkKueski2);
                        this.label = 4;
                        if (DataStoreManager.setDataStore$default(dataStoreManager3, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, linkKueski2, null, null, null, null, null, null, null, null, this, 16744447, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    PaymentMethodScreen$lambda$413 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$413.getTotalBag() != null) {
                    }
                    PaymentMethodScreen$lambda$414 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$414.getLinkSantander() != null) {
                    }
                    PaymentMethodScreen$lambda$418 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$418.getSuccessConfirmOrder() != null) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    this.$navigateWebView.invoke(str, this.$idOrder, Boxing.boxBoolean(true));
                    this.$bagViewModel.clearLinks();
                    PaymentMethodScreen$lambda$418 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    if (PaymentMethodScreen$lambda$418.getSuccessConfirmOrder() != null) {
                        this.$bagViewModel.clearSuccessConfirmOrder();
                        this.$navigatePurchaseDetail.invoke(this.$idOrder);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                PaymentMethodScreen$lambda$413 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                if (PaymentMethodScreen$lambda$413.getTotalBag() != null) {
                    PaymentMethodScreen$lambda$416 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    Double totalBag = PaymentMethodScreen$lambda$416.getTotalBag();
                    Intrinsics.checkNotNull(totalBag);
                    if (totalBag.doubleValue() > AudioStats.AUDIO_AMPLITUDE_NONE) {
                        PaymentMethodScreen$lambda$417 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                        Double totalBag2 = PaymentMethodScreen$lambda$417.getTotalBag();
                        Intrinsics.checkNotNull(totalBag2);
                        double doubleValue = totalBag2.doubleValue();
                        if (Intrinsics.areEqual(this.$typeSend, Strings.lb_domicilio) && doubleValue < 500.0d) {
                            doubleValue += 70.0d;
                        }
                        this.$bagViewModel.getLinkSantander(this.$navigationViewModel, new PaymentSantanderDTO(this.$idOrder, doubleValue));
                    }
                }
                PaymentMethodScreen$lambda$414 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                if (PaymentMethodScreen$lambda$414.getLinkSantander() != null) {
                    PaymentMethodScreen$lambda$415 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                    String linkSantander = PaymentMethodScreen$lambda$415.getLinkSantander();
                    Intrinsics.checkNotNull(linkSantander);
                    this.L$0 = linkSantander;
                    this.label = 5;
                    if (Util.INSTANCE.cleanDataStorePurchase(this.$dataStoreManager, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = linkSantander;
                    this.$navigateWebView.invoke(str, this.$idOrder, Boxing.boxBoolean(true));
                    this.$bagViewModel.clearLinks();
                }
                PaymentMethodScreen$lambda$418 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
                if (PaymentMethodScreen$lambda$418.getSuccessConfirmOrder() != null) {
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        PaymentMethodScreen$lambda$44 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$44.getLinkPayPal() != null) {
            MutableState<String> mutableState4 = this.$linkValido$delegate;
            PaymentMethodScreen$lambda$45 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
            String linkPayPal = PaymentMethodScreen$lambda$45.getLinkPayPal();
            Intrinsics.checkNotNull(linkPayPal);
            mutableState4.setValue(linkPayPal);
            DataStoreManager dataStoreManager4 = this.$dataStoreManager;
            PaymentMethodScreen$lambda$46 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
            String linkPayPal2 = PaymentMethodScreen$lambda$46.getLinkPayPal();
            Intrinsics.checkNotNull(linkPayPal2);
            this.label = 2;
            if (DataStoreManager.setDataStore$default(dataStoreManager4, null, null, null, null, null, null, null, null, null, null, null, null, null, linkPayPal2, null, null, null, null, null, null, null, null, null, null, this, 16769023, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PaymentMethodScreen$lambda$47 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$47.getLinkAplazo() != null) {
        }
        PaymentMethodScreen$lambda$410 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$410.getLinkKueski() != null) {
        }
        PaymentMethodScreen$lambda$413 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$413.getTotalBag() != null) {
        }
        PaymentMethodScreen$lambda$414 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$414.getLinkSantander() != null) {
        }
        PaymentMethodScreen$lambda$418 = PaymentMethodScreenKt.PaymentMethodScreen$lambda$4(this.$state$delegate);
        if (PaymentMethodScreen$lambda$418.getSuccessConfirmOrder() != null) {
        }
        return Unit.INSTANCE;
    }
}
