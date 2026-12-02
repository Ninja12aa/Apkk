package com.stripe.android.paymentsheet;

import androidx.recyclerview.widget.ItemTouchHelper;
import com.stripe.android.core.Logger;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.StripeIntent;
import com.stripe.android.paymentsheet.PaymentSheet;
import com.stripe.android.paymentsheet.model.SupportedPaymentMethod;
import com.stripe.android.paymentsheet.repositories.CustomerRepository;
import com.stripe.android.paymentsheet.viewmodels.BaseSheetViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PaymentSheetViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.PaymentSheetViewModel$updatePaymentMethods$1", f = "PaymentSheetViewModel.kt", i = {}, l = {ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class PaymentSheetViewModel$updatePaymentMethods$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ StripeIntent $stripeIntent;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PaymentSheetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaymentSheetViewModel$updatePaymentMethods$1(PaymentSheetViewModel paymentSheetViewModel, StripeIntent stripeIntent, Continuation<? super PaymentSheetViewModel$updatePaymentMethods$1> continuation) {
        super(2, continuation);
        this.this$0 = paymentSheetViewModel;
        this.$stripeIntent = stripeIntent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PaymentSheetViewModel$updatePaymentMethods$1 paymentSheetViewModel$updatePaymentMethods$1 = new PaymentSheetViewModel$updatePaymentMethods$1(this.this$0, this.$stripeIntent, continuation);
        paymentSheetViewModel$updatePaymentMethods$1.L$0 = obj;
        return paymentSheetViewModel$updatePaymentMethods$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PaymentSheetViewModel$updatePaymentMethods$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2 A[Catch: all -> 0x00bb, TryCatch #0 {all -> 0x00bb, blocks: (B:6:0x0010, B:7:0x0076, B:8:0x0085, B:10:0x008b, B:12:0x0098, B:15:0x00aa, B:20:0x00ae, B:22:0x00b2, B:23:0x00b6, B:35:0x0027, B:38:0x0032, B:39:0x004f, B:41:0x0055, B:43:0x0063), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m4812constructorimpl;
        Throwable m4815exceptionOrNullimpl;
        CustomerRepository customerRepository;
        PaymentSheetViewModel paymentSheetViewModel;
        ArrayList arrayList;
        Logger logger;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PaymentSheetViewModel paymentSheetViewModel2 = this.this$0;
            StripeIntent stripeIntent = this.$stripeIntent;
            Result.Companion companion2 = Result.INSTANCE;
            PaymentSheet.CustomerConfiguration customerConfig$paymentsheet_release = paymentSheetViewModel2.getCustomerConfig();
            if (customerConfig$paymentsheet_release == null) {
                arrayList = null;
                if (arrayList == null) {
                    arrayList = CollectionsKt.emptyList();
                }
                m4812constructorimpl = Result.m4812constructorimpl(arrayList);
                PaymentSheetViewModel paymentSheetViewModel3 = this.this$0;
                StripeIntent stripeIntent2 = this.$stripeIntent;
                m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    paymentSheetViewModel3.getSavedStateHandle().set(BaseSheetViewModel.SAVE_PAYMENT_METHODS, (List) m4812constructorimpl);
                    paymentSheetViewModel3.setStripeIntent(stripeIntent2);
                    PaymentSheetViewModel.resetViewState$default(paymentSheetViewModel3, null, 1, null);
                } else {
                    paymentSheetViewModel3.onFatal(m4815exceptionOrNullimpl);
                }
                return Unit.INSTANCE;
            }
            List<SupportedPaymentMethod> supportedSavedCustomerPMs$paymentsheet_release = SupportedPaymentMethod.INSTANCE.getSupportedSavedCustomerPMs$paymentsheet_release(stripeIntent, paymentSheetViewModel2.getConfig());
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(supportedSavedCustomerPMs$paymentsheet_release, 10));
            Iterator<T> it = supportedSavedCustomerPMs$paymentsheet_release.iterator();
            while (it.hasNext()) {
                arrayList2.add(((SupportedPaymentMethod) it.next()).getType());
            }
            customerRepository = paymentSheetViewModel2.getCustomerRepository();
            this.L$0 = paymentSheetViewModel2;
            this.label = 1;
            Object paymentMethods = customerRepository.getPaymentMethods(customerConfig$paymentsheet_release, arrayList2, this);
            if (paymentMethods == coroutine_suspended) {
                return coroutine_suspended;
            }
            paymentSheetViewModel = paymentSheetViewModel2;
            obj = paymentMethods;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paymentSheetViewModel = (PaymentSheetViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : (List) obj) {
            PaymentMethod paymentMethod = (PaymentMethod) obj2;
            boolean hasExpectedDetails = paymentMethod.hasExpectedDetails();
            if (!hasExpectedDetails) {
                logger = paymentSheetViewModel.getLogger();
                Logger.DefaultImpls.error$default(logger, Intrinsics.stringPlus("Discarding invalid payment method ", paymentMethod.id), null, 2, null);
            }
            if (hasExpectedDetails) {
                arrayList3.add(obj2);
            }
        }
        arrayList = arrayList3;
        if (arrayList == null) {
        }
        m4812constructorimpl = Result.m4812constructorimpl(arrayList);
        PaymentSheetViewModel paymentSheetViewModel32 = this.this$0;
        StripeIntent stripeIntent22 = this.$stripeIntent;
        m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
        if (m4815exceptionOrNullimpl != null) {
        }
        return Unit.INSTANCE;
    }
}
