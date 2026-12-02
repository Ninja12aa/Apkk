package com.stripe.android;

import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.stripe.android.CustomerSession;
import com.stripe.android.EphemeralOperation;
import com.stripe.android.core.exception.StripeException;
import com.stripe.android.model.Customer;
import com.stripe.android.model.ListPaymentMethodsParams;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.model.ShippingInformation;
import com.stripe.android.model.Source;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.StripeRepository;
import com.stripe.android.payments.core.injection.NamedConstantsKt;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: CustomerSessionOperationExecutor.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001'BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\b\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\u0010\u000eJ#\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0080@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u0004\u0018\u0001H\u0017\"\n\b\u0000\u0010\u0017*\u0004\u0018\u00010\t2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0019J&\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0002ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u001a\u0010\u001e\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\u0006\u0010 \u001a\u00020!H\u0002J)\u0010\"\u001a\u0004\u0018\u00010\f2\u0006\u0010#\u001a\u00020\u00112\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050%H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010&R\u001c\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006("}, d2 = {"Lcom/stripe/android/CustomerSessionOperationExecutor;", "", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", NamedConstantsKt.PUBLISHABLE_KEY, "", NamedConstantsKt.STRIPE_ACCOUNT_ID, "listeners", "", "Lcom/stripe/android/CustomerSession$RetrievalListener;", "onCustomerUpdated", "Lkotlin/Function1;", "Lcom/stripe/android/model/Customer;", "", "(Lcom/stripe/android/networking/StripeRepository;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V", "execute", "ephemeralKey", "Lcom/stripe/android/EphemeralKey;", "operation", "Lcom/stripe/android/EphemeralOperation;", "execute$payments_core_release", "(Lcom/stripe/android/EphemeralKey;Lcom/stripe/android/EphemeralOperation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getListener", "L", "operationId", "(Ljava/lang/String;)Lcom/stripe/android/CustomerSession$RetrievalListener;", "onCustomerRetrieved", "result", "Lkotlin/Result;", "(Lcom/stripe/android/EphemeralOperation;Ljava/lang/Object;)V", "onError", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "error", "", "retrieveCustomerWithKey", SDKConstants.PARAM_KEY, NamedConstantsKt.PRODUCT_USAGE, "", "(Lcom/stripe/android/EphemeralKey;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomerSessionOperationExecutor {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final String REQUIRED_ERROR = "API request returned an invalid response.";
    private final Map<String, CustomerSession.RetrievalListener> listeners;
    private final Function1<Customer, Unit> onCustomerUpdated;
    private final String publishableKey;
    private final String stripeAccountId;
    private final StripeRepository stripeRepository;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomerSessionOperationExecutor(StripeRepository stripeRepository, String publishableKey, String str, Map<String, CustomerSession.RetrievalListener> listeners, Function1<? super Customer, Unit> onCustomerUpdated) {
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(publishableKey, "publishableKey");
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        Intrinsics.checkNotNullParameter(onCustomerUpdated, "onCustomerUpdated");
        this.stripeRepository = stripeRepository;
        this.publishableKey = publishableKey;
        this.stripeAccountId = str;
        this.listeners = listeners;
        this.onCustomerUpdated = onCustomerUpdated;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0184 A[Catch: all -> 0x00c5, TRY_ENTER, TryCatch #0 {all -> 0x00c5, blocks: (B:99:0x00c0, B:101:0x0184, B:105:0x018b, B:106:0x0194), top: B:98:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018b A[Catch: all -> 0x00c5, TryCatch #0 {all -> 0x00c5, blocks: (B:99:0x00c0, B:101:0x0184, B:105:0x018b, B:106:0x0194), top: B:98:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00fd A[Catch: all -> 0x00d8, TRY_ENTER, TryCatch #11 {all -> 0x00d8, blocks: (B:114:0x00d4, B:116:0x00fd, B:120:0x0104, B:121:0x010d), top: B:113:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0134 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0104 A[Catch: all -> 0x00d8, TryCatch #11 {all -> 0x00d8, blocks: (B:114:0x00d4, B:116:0x00fd, B:120:0x0104, B:121:0x010d), top: B:113:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0489 A[Catch: all -> 0x0047, TRY_ENTER, TryCatch #3 {all -> 0x0047, blocks: (B:16:0x0042, B:18:0x0489, B:22:0x0490, B:23:0x0499), top: B:15:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x04c1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0490 A[Catch: all -> 0x0047, TryCatch #3 {all -> 0x0047, blocks: (B:16:0x0042, B:18:0x0489, B:22:0x0490, B:23:0x0499), top: B:15:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0409 A[Catch: all -> 0x005c, TRY_ENTER, TryCatch #15 {all -> 0x005c, blocks: (B:31:0x0057, B:33:0x0409, B:37:0x0410, B:38:0x0419), top: B:30:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0441 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0410 A[Catch: all -> 0x005c, TryCatch #15 {all -> 0x005c, blocks: (B:31:0x0057, B:33:0x0409, B:37:0x0410, B:38:0x0419), top: B:30:0x0057 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x03bd A[PHI: r0
      0x03bd: PHI (r0v129 java.lang.Object) = (r0v125 java.lang.Object), (r0v1 java.lang.Object) binds: [B:48:0x03ba, B:41:0x005f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x03bc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x032f A[PHI: r0
      0x032f: PHI (r0v118 java.lang.Object) = (r0v112 java.lang.Object), (r0v1 java.lang.Object) binds: [B:61:0x032c, B:53:0x0074] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x02f6 A[Catch: all -> 0x0086, TRY_ENTER, TryCatch #1 {all -> 0x0086, blocks: (B:57:0x0081, B:59:0x02f6, B:63:0x02fd, B:64:0x0306), top: B:56:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x032e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02fd A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:57:0x0081, B:59:0x02f6, B:63:0x02fd, B:64:0x0306), top: B:56:0x0081 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02b5 A[PHI: r0
      0x02b5: PHI (r0v106 java.lang.Object) = (r0v100 java.lang.Object), (r0v1 java.lang.Object) binds: [B:75:0x02b2, B:67:0x0089] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x027c A[Catch: all -> 0x009b, TRY_ENTER, TryCatch #14 {all -> 0x009b, blocks: (B:71:0x0096, B:73:0x027c, B:77:0x0283, B:78:0x028c), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02b4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0283 A[Catch: all -> 0x009b, TryCatch #14 {all -> 0x009b, blocks: (B:71:0x0096, B:73:0x027c, B:77:0x0283, B:78:0x028c), top: B:70:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0238 A[PHI: r0
      0x0238: PHI (r0v94 java.lang.Object) = (r0v88 java.lang.Object), (r0v1 java.lang.Object) binds: [B:89:0x0235, B:81:0x009e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0200 A[Catch: all -> 0x00b0, TRY_ENTER, TryCatch #6 {all -> 0x00b0, blocks: (B:85:0x00ab, B:87:0x0200, B:91:0x0207, B:92:0x0210), top: B:84:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0237 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0207 A[Catch: all -> 0x00b0, TryCatch #6 {all -> 0x00b0, blocks: (B:85:0x00ab, B:87:0x0200, B:91:0x0207, B:92:0x0210), top: B:84:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bc A[PHI: r0
      0x01bc: PHI (r0v82 java.lang.Object) = (r0v76 java.lang.Object), (r0v1 java.lang.Object) binds: [B:103:0x01b9, B:95:0x00b3] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object execute$payments_core_release(EphemeralKey ephemeralKey, EphemeralOperation ephemeralOperation, Continuation continuation) {
        CustomerSessionOperationExecutor$execute$1 customerSessionOperationExecutor$execute$1;
        CustomerSessionOperationExecutor customerSessionOperationExecutor;
        CustomerSessionOperationExecutor customerSessionOperationExecutor2;
        CustomerSessionOperationExecutor customerSessionOperationExecutor3;
        CustomerSessionOperationExecutor customerSessionOperationExecutor4;
        CustomerSessionOperationExecutor customerSessionOperationExecutor5;
        CustomerSessionOperationExecutor customerSessionOperationExecutor6;
        CustomerSessionOperationExecutor customerSessionOperationExecutor7;
        CustomerSessionOperationExecutor customerSessionOperationExecutor8;
        Object m4812constructorimpl;
        MainCoroutineDispatcher main;
        CustomerSessionOperationExecutor$execute$2 customerSessionOperationExecutor$execute$2;
        Object m4812constructorimpl2;
        Object m4812constructorimpl3;
        Object m4812constructorimpl4;
        Object m4812constructorimpl5;
        Object m4812constructorimpl6;
        Object m4812constructorimpl7;
        MainCoroutineDispatcher main2;
        CustomerSessionOperationExecutor$execute$8 customerSessionOperationExecutor$execute$8;
        Object m4812constructorimpl8;
        MainCoroutineDispatcher main3;
        CustomerSessionOperationExecutor$execute$9 customerSessionOperationExecutor$execute$9;
        EphemeralOperation ephemeralOperation2 = ephemeralOperation;
        if (continuation instanceof CustomerSessionOperationExecutor$execute$1) {
            customerSessionOperationExecutor$execute$1 = (CustomerSessionOperationExecutor$execute$1) continuation;
            if ((customerSessionOperationExecutor$execute$1.label & Integer.MIN_VALUE) != 0) {
                customerSessionOperationExecutor$execute$1.label -= Integer.MIN_VALUE;
                Object obj = customerSessionOperationExecutor$execute$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (customerSessionOperationExecutor$execute$1.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        if (ephemeralOperation2 instanceof EphemeralOperation.RetrieveKey) {
                            try {
                                Result.Companion companion = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor9 = this;
                                Set<String> productUsage$payments_core_release = ephemeralOperation.getProductUsage$payments_core_release();
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 1;
                                obj = retrieveCustomerWithKey(ephemeralKey, productUsage$payments_core_release, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th) {
                                th = th;
                                customerSessionOperationExecutor = this;
                                Result.Companion companion2 = Result.INSTANCE;
                                m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                main = Dispatchers.getMain();
                                customerSessionOperationExecutor$execute$2 = new CustomerSessionOperationExecutor$execute$2(customerSessionOperationExecutor, ephemeralOperation2, m4812constructorimpl, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 2;
                                if (BuildersKt.withContext(main, customerSessionOperationExecutor$execute$2, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl = Result.m4812constructorimpl((Customer) obj);
                            main = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$2 = new CustomerSessionOperationExecutor$execute$2(customerSessionOperationExecutor, ephemeralOperation2, m4812constructorimpl, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 2;
                            if (BuildersKt.withContext(main, customerSessionOperationExecutor$execute$2, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.AddSource) {
                            try {
                                Result.Companion companion3 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor10 = this;
                                StripeRepository stripeRepository = this.stripeRepository;
                                String objectId$payments_core_release = ephemeralKey.getObjectId$payments_core_release();
                                String str = this.publishableKey;
                                Set<String> productUsage$payments_core_release2 = ephemeralOperation.getProductUsage$payments_core_release();
                                String sourceId = ((EphemeralOperation.Customer.AddSource) ephemeralOperation2).getSourceId();
                                String sourceType = ((EphemeralOperation.Customer.AddSource) ephemeralOperation2).getSourceType();
                                ApiRequest.Options options = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 3;
                                obj = stripeRepository.addCustomerSource$payments_core_release(objectId$payments_core_release, str, productUsage$payments_core_release2, sourceId, sourceType, options, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th2) {
                                th = th2;
                                customerSessionOperationExecutor2 = this;
                                Result.Companion companion4 = Result.INSTANCE;
                                m4812constructorimpl2 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                MainCoroutineDispatcher main4 = Dispatchers.getMain();
                                CustomerSessionOperationExecutor$execute$3 customerSessionOperationExecutor$execute$3 = new CustomerSessionOperationExecutor$execute$3(customerSessionOperationExecutor2, ephemeralOperation2, m4812constructorimpl2, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 4;
                                obj = BuildersKt.withContext(main4, customerSessionOperationExecutor$execute$3, customerSessionOperationExecutor$execute$1);
                                if (obj == coroutine_suspended) {
                                }
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor2 = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl2 = Result.m4812constructorimpl((Source) obj);
                            MainCoroutineDispatcher main42 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$3 customerSessionOperationExecutor$execute$32 = new CustomerSessionOperationExecutor$execute$3(customerSessionOperationExecutor2, ephemeralOperation2, m4812constructorimpl2, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 4;
                            obj = BuildersKt.withContext(main42, customerSessionOperationExecutor$execute$32, customerSessionOperationExecutor$execute$1);
                            return obj == coroutine_suspended ? coroutine_suspended : obj;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.DeleteSource) {
                            try {
                                Result.Companion companion5 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor11 = this;
                                StripeRepository stripeRepository2 = this.stripeRepository;
                                String objectId$payments_core_release2 = ephemeralKey.getObjectId$payments_core_release();
                                String str2 = this.publishableKey;
                                Set<String> productUsage$payments_core_release3 = ephemeralOperation.getProductUsage$payments_core_release();
                                String sourceId2 = ((EphemeralOperation.Customer.DeleteSource) ephemeralOperation2).getSourceId();
                                ApiRequest.Options options2 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 5;
                                obj = stripeRepository2.deleteCustomerSource$payments_core_release(objectId$payments_core_release2, str2, productUsage$payments_core_release3, sourceId2, options2, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th3) {
                                th = th3;
                                customerSessionOperationExecutor3 = this;
                                Result.Companion companion6 = Result.INSTANCE;
                                m4812constructorimpl3 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                MainCoroutineDispatcher main5 = Dispatchers.getMain();
                                CustomerSessionOperationExecutor$execute$4 customerSessionOperationExecutor$execute$4 = new CustomerSessionOperationExecutor$execute$4(customerSessionOperationExecutor3, ephemeralOperation2, m4812constructorimpl3, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 6;
                                obj = BuildersKt.withContext(main5, customerSessionOperationExecutor$execute$4, customerSessionOperationExecutor$execute$1);
                                if (obj == coroutine_suspended) {
                                }
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor3 = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl3 = Result.m4812constructorimpl((Source) obj);
                            MainCoroutineDispatcher main52 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$4 customerSessionOperationExecutor$execute$42 = new CustomerSessionOperationExecutor$execute$4(customerSessionOperationExecutor3, ephemeralOperation2, m4812constructorimpl3, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 6;
                            obj = BuildersKt.withContext(main52, customerSessionOperationExecutor$execute$42, customerSessionOperationExecutor$execute$1);
                            return obj == coroutine_suspended ? coroutine_suspended : obj;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.AttachPaymentMethod) {
                            try {
                                Result.Companion companion7 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor12 = this;
                                StripeRepository stripeRepository3 = this.stripeRepository;
                                String objectId$payments_core_release3 = ephemeralKey.getObjectId$payments_core_release();
                                String str3 = this.publishableKey;
                                Set<String> productUsage$payments_core_release4 = ephemeralOperation.getProductUsage$payments_core_release();
                                String paymentMethodId = ((EphemeralOperation.Customer.AttachPaymentMethod) ephemeralOperation2).getPaymentMethodId();
                                ApiRequest.Options options3 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 7;
                                obj = stripeRepository3.attachPaymentMethod(objectId$payments_core_release3, str3, productUsage$payments_core_release4, paymentMethodId, options3, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th4) {
                                th = th4;
                                customerSessionOperationExecutor4 = this;
                                Result.Companion companion8 = Result.INSTANCE;
                                m4812constructorimpl4 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                MainCoroutineDispatcher main6 = Dispatchers.getMain();
                                CustomerSessionOperationExecutor$execute$5 customerSessionOperationExecutor$execute$5 = new CustomerSessionOperationExecutor$execute$5(customerSessionOperationExecutor4, ephemeralOperation2, m4812constructorimpl4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 8;
                                obj = BuildersKt.withContext(main6, customerSessionOperationExecutor$execute$5, customerSessionOperationExecutor$execute$1);
                                if (obj == coroutine_suspended) {
                                }
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor4 = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl4 = Result.m4812constructorimpl((PaymentMethod) obj);
                            MainCoroutineDispatcher main62 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$5 customerSessionOperationExecutor$execute$52 = new CustomerSessionOperationExecutor$execute$5(customerSessionOperationExecutor4, ephemeralOperation2, m4812constructorimpl4, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 8;
                            obj = BuildersKt.withContext(main62, customerSessionOperationExecutor$execute$52, customerSessionOperationExecutor$execute$1);
                            return obj == coroutine_suspended ? coroutine_suspended : obj;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.DetachPaymentMethod) {
                            try {
                                Result.Companion companion9 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor13 = this;
                                StripeRepository stripeRepository4 = this.stripeRepository;
                                String str4 = this.publishableKey;
                                Set<String> productUsage$payments_core_release5 = ephemeralOperation.getProductUsage$payments_core_release();
                                String paymentMethodId2 = ((EphemeralOperation.Customer.DetachPaymentMethod) ephemeralOperation2).getPaymentMethodId();
                                ApiRequest.Options options4 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 9;
                                obj = stripeRepository4.detachPaymentMethod(str4, productUsage$payments_core_release5, paymentMethodId2, options4, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th5) {
                                th = th5;
                                customerSessionOperationExecutor5 = this;
                                Result.Companion companion10 = Result.INSTANCE;
                                m4812constructorimpl5 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                MainCoroutineDispatcher main7 = Dispatchers.getMain();
                                CustomerSessionOperationExecutor$execute$6 customerSessionOperationExecutor$execute$6 = new CustomerSessionOperationExecutor$execute$6(customerSessionOperationExecutor5, ephemeralOperation2, m4812constructorimpl5, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 10;
                                obj = BuildersKt.withContext(main7, customerSessionOperationExecutor$execute$6, customerSessionOperationExecutor$execute$1);
                                if (obj == coroutine_suspended) {
                                }
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor5 = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl5 = Result.m4812constructorimpl((PaymentMethod) obj);
                            MainCoroutineDispatcher main72 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$6 customerSessionOperationExecutor$execute$62 = new CustomerSessionOperationExecutor$execute$6(customerSessionOperationExecutor5, ephemeralOperation2, m4812constructorimpl5, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 10;
                            obj = BuildersKt.withContext(main72, customerSessionOperationExecutor$execute$62, customerSessionOperationExecutor$execute$1);
                            return obj == coroutine_suspended ? coroutine_suspended : obj;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.GetPaymentMethods) {
                            try {
                                Result.Companion companion11 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor14 = this;
                                StripeRepository stripeRepository5 = this.stripeRepository;
                                ListPaymentMethodsParams listPaymentMethodsParams = new ListPaymentMethodsParams(ephemeralKey.getObjectId$payments_core_release(), ((EphemeralOperation.Customer.GetPaymentMethods) ephemeralOperation2).getType$payments_core_release(), ((EphemeralOperation.Customer.GetPaymentMethods) ephemeralOperation2).getLimit$payments_core_release(), ((EphemeralOperation.Customer.GetPaymentMethods) ephemeralOperation2).getEndingBefore$payments_core_release(), ((EphemeralOperation.Customer.GetPaymentMethods) ephemeralOperation2).getStartingAfter$payments_core_release());
                                String str5 = this.publishableKey;
                                Set<String> productUsage$payments_core_release6 = ephemeralOperation.getProductUsage$payments_core_release();
                                ApiRequest.Options options5 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 11;
                                obj = stripeRepository5.getPaymentMethods(listPaymentMethodsParams, str5, productUsage$payments_core_release6, options5, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th6) {
                                th = th6;
                                customerSessionOperationExecutor6 = this;
                                Result.Companion companion12 = Result.INSTANCE;
                                m4812constructorimpl6 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                MainCoroutineDispatcher main8 = Dispatchers.getMain();
                                CustomerSessionOperationExecutor$execute$7 customerSessionOperationExecutor$execute$7 = new CustomerSessionOperationExecutor$execute$7(customerSessionOperationExecutor6, ephemeralOperation2, m4812constructorimpl6, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 12;
                                obj = BuildersKt.withContext(main8, customerSessionOperationExecutor$execute$7, customerSessionOperationExecutor$execute$1);
                                if (obj != coroutine_suspended) {
                                }
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor6 = this;
                            m4812constructorimpl6 = Result.m4812constructorimpl((List) obj);
                            MainCoroutineDispatcher main82 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$7 customerSessionOperationExecutor$execute$72 = new CustomerSessionOperationExecutor$execute$7(customerSessionOperationExecutor6, ephemeralOperation2, m4812constructorimpl6, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 12;
                            obj = BuildersKt.withContext(main82, customerSessionOperationExecutor$execute$72, customerSessionOperationExecutor$execute$1);
                            return obj != coroutine_suspended ? coroutine_suspended : obj;
                        }
                        if (ephemeralOperation2 instanceof EphemeralOperation.Customer.UpdateDefaultSource) {
                            try {
                                Result.Companion companion13 = Result.INSTANCE;
                                CustomerSessionOperationExecutor customerSessionOperationExecutor15 = this;
                                StripeRepository stripeRepository6 = this.stripeRepository;
                                String objectId$payments_core_release4 = ephemeralKey.getObjectId$payments_core_release();
                                String str6 = this.publishableKey;
                                Set<String> productUsage$payments_core_release7 = ephemeralOperation.getProductUsage$payments_core_release();
                                String sourceId3 = ((EphemeralOperation.Customer.UpdateDefaultSource) ephemeralOperation2).getSourceId();
                                String sourceType2 = ((EphemeralOperation.Customer.UpdateDefaultSource) ephemeralOperation2).getSourceType();
                                ApiRequest.Options options6 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                                customerSessionOperationExecutor$execute$1.L$0 = this;
                                customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                                customerSessionOperationExecutor$execute$1.label = 13;
                                obj = stripeRepository6.setDefaultCustomerSource$payments_core_release(objectId$payments_core_release4, str6, productUsage$payments_core_release7, sourceId3, sourceType2, options6, customerSessionOperationExecutor$execute$1);
                            } catch (Throwable th7) {
                                th = th7;
                                customerSessionOperationExecutor7 = this;
                                Result.Companion companion14 = Result.INSTANCE;
                                m4812constructorimpl7 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                                main2 = Dispatchers.getMain();
                                customerSessionOperationExecutor$execute$8 = new CustomerSessionOperationExecutor$execute$8(customerSessionOperationExecutor7, ephemeralOperation2, m4812constructorimpl7, null);
                                customerSessionOperationExecutor$execute$1.L$0 = null;
                                customerSessionOperationExecutor$execute$1.L$1 = null;
                                customerSessionOperationExecutor$execute$1.label = 14;
                                if (BuildersKt.withContext(main2, customerSessionOperationExecutor$execute$8, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                                }
                                return Unit.INSTANCE;
                            }
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            customerSessionOperationExecutor7 = this;
                            if (obj != null) {
                                throw new IllegalArgumentException("API request returned an invalid response.".toString());
                            }
                            m4812constructorimpl7 = Result.m4812constructorimpl((Customer) obj);
                            main2 = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$8 = new CustomerSessionOperationExecutor$execute$8(customerSessionOperationExecutor7, ephemeralOperation2, m4812constructorimpl7, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 14;
                            if (BuildersKt.withContext(main2, customerSessionOperationExecutor$execute$8, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (!(ephemeralOperation2 instanceof EphemeralOperation.Customer.UpdateShipping)) {
                            return Unit.INSTANCE;
                        }
                        try {
                            Result.Companion companion15 = Result.INSTANCE;
                            CustomerSessionOperationExecutor customerSessionOperationExecutor16 = this;
                            StripeRepository stripeRepository7 = this.stripeRepository;
                            String objectId$payments_core_release5 = ephemeralKey.getObjectId$payments_core_release();
                            String str7 = this.publishableKey;
                            Set<String> productUsage$payments_core_release8 = ephemeralOperation.getProductUsage$payments_core_release();
                            ShippingInformation shippingInformation = ((EphemeralOperation.Customer.UpdateShipping) ephemeralOperation2).getShippingInformation();
                            ApiRequest.Options options7 = new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null);
                            customerSessionOperationExecutor$execute$1.L$0 = this;
                            customerSessionOperationExecutor$execute$1.L$1 = ephemeralOperation2;
                            customerSessionOperationExecutor$execute$1.label = 15;
                            obj = stripeRepository7.setCustomerShippingInfo$payments_core_release(objectId$payments_core_release5, str7, productUsage$payments_core_release8, shippingInformation, options7, customerSessionOperationExecutor$execute$1);
                        } catch (Throwable th8) {
                            th = th8;
                            customerSessionOperationExecutor8 = this;
                            Result.Companion companion16 = Result.INSTANCE;
                            m4812constructorimpl8 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            main3 = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$9 = new CustomerSessionOperationExecutor$execute$9(customerSessionOperationExecutor8, ephemeralOperation2, m4812constructorimpl8, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 16;
                            if (BuildersKt.withContext(main3, customerSessionOperationExecutor$execute$9, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        customerSessionOperationExecutor8 = this;
                        if (obj != null) {
                            throw new IllegalArgumentException("API request returned an invalid response.".toString());
                        }
                        m4812constructorimpl8 = Result.m4812constructorimpl((Customer) obj);
                        main3 = Dispatchers.getMain();
                        customerSessionOperationExecutor$execute$9 = new CustomerSessionOperationExecutor$execute$9(customerSessionOperationExecutor8, ephemeralOperation2, m4812constructorimpl8, null);
                        customerSessionOperationExecutor$execute$1.L$0 = null;
                        customerSessionOperationExecutor$execute$1.L$1 = null;
                        customerSessionOperationExecutor$execute$1.label = 16;
                        if (BuildersKt.withContext(main3, customerSessionOperationExecutor$execute$9, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            Result.Companion companion22 = Result.INSTANCE;
                            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            main = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$2 = new CustomerSessionOperationExecutor$execute$2(customerSessionOperationExecutor, ephemeralOperation2, m4812constructorimpl, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 2;
                            if (BuildersKt.withContext(main, customerSessionOperationExecutor$execute$2, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        break;
                    case 2:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 3:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor2 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            Result.Companion companion42 = Result.INSTANCE;
                            m4812constructorimpl2 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            MainCoroutineDispatcher main422 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$3 customerSessionOperationExecutor$execute$322 = new CustomerSessionOperationExecutor$execute$3(customerSessionOperationExecutor2, ephemeralOperation2, m4812constructorimpl2, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 4;
                            obj = BuildersKt.withContext(main422, customerSessionOperationExecutor$execute$322, customerSessionOperationExecutor$execute$1);
                            if (obj == coroutine_suspended) {
                            }
                        }
                        break;
                    case 4:
                        ResultKt.throwOnFailure(obj);
                    case 5:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor3 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            Result.Companion companion62 = Result.INSTANCE;
                            m4812constructorimpl3 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            MainCoroutineDispatcher main522 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$4 customerSessionOperationExecutor$execute$422 = new CustomerSessionOperationExecutor$execute$4(customerSessionOperationExecutor3, ephemeralOperation2, m4812constructorimpl3, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 6;
                            obj = BuildersKt.withContext(main522, customerSessionOperationExecutor$execute$422, customerSessionOperationExecutor$execute$1);
                            if (obj == coroutine_suspended) {
                            }
                        }
                        break;
                    case 6:
                        ResultKt.throwOnFailure(obj);
                    case 7:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor4 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            Result.Companion companion82 = Result.INSTANCE;
                            m4812constructorimpl4 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            MainCoroutineDispatcher main622 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$5 customerSessionOperationExecutor$execute$522 = new CustomerSessionOperationExecutor$execute$5(customerSessionOperationExecutor4, ephemeralOperation2, m4812constructorimpl4, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 8;
                            obj = BuildersKt.withContext(main622, customerSessionOperationExecutor$execute$522, customerSessionOperationExecutor$execute$1);
                            if (obj == coroutine_suspended) {
                            }
                        }
                        break;
                    case 8:
                        ResultKt.throwOnFailure(obj);
                    case 9:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor5 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            Result.Companion companion102 = Result.INSTANCE;
                            m4812constructorimpl5 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            MainCoroutineDispatcher main722 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$6 customerSessionOperationExecutor$execute$622 = new CustomerSessionOperationExecutor$execute$6(customerSessionOperationExecutor5, ephemeralOperation2, m4812constructorimpl5, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 10;
                            obj = BuildersKt.withContext(main722, customerSessionOperationExecutor$execute$622, customerSessionOperationExecutor$execute$1);
                            if (obj == coroutine_suspended) {
                            }
                        }
                        break;
                    case 10:
                        ResultKt.throwOnFailure(obj);
                    case 11:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor6 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            m4812constructorimpl6 = Result.m4812constructorimpl((List) obj);
                        } catch (Throwable th14) {
                            th = th14;
                            Result.Companion companion122 = Result.INSTANCE;
                            m4812constructorimpl6 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            MainCoroutineDispatcher main822 = Dispatchers.getMain();
                            CustomerSessionOperationExecutor$execute$7 customerSessionOperationExecutor$execute$722 = new CustomerSessionOperationExecutor$execute$7(customerSessionOperationExecutor6, ephemeralOperation2, m4812constructorimpl6, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 12;
                            obj = BuildersKt.withContext(main822, customerSessionOperationExecutor$execute$722, customerSessionOperationExecutor$execute$1);
                            if (obj != coroutine_suspended) {
                            }
                        }
                        MainCoroutineDispatcher main8222 = Dispatchers.getMain();
                        CustomerSessionOperationExecutor$execute$7 customerSessionOperationExecutor$execute$7222 = new CustomerSessionOperationExecutor$execute$7(customerSessionOperationExecutor6, ephemeralOperation2, m4812constructorimpl6, null);
                        customerSessionOperationExecutor$execute$1.L$0 = null;
                        customerSessionOperationExecutor$execute$1.L$1 = null;
                        customerSessionOperationExecutor$execute$1.label = 12;
                        obj = BuildersKt.withContext(main8222, customerSessionOperationExecutor$execute$7222, customerSessionOperationExecutor$execute$1);
                        if (obj != coroutine_suspended) {
                        }
                        break;
                    case 12:
                        ResultKt.throwOnFailure(obj);
                    case 13:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor7 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th15) {
                            th = th15;
                            Result.Companion companion142 = Result.INSTANCE;
                            m4812constructorimpl7 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            main2 = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$8 = new CustomerSessionOperationExecutor$execute$8(customerSessionOperationExecutor7, ephemeralOperation2, m4812constructorimpl7, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 14;
                            if (BuildersKt.withContext(main2, customerSessionOperationExecutor$execute$8, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        break;
                    case 14:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 15:
                        ephemeralOperation2 = (EphemeralOperation) customerSessionOperationExecutor$execute$1.L$1;
                        customerSessionOperationExecutor8 = (CustomerSessionOperationExecutor) customerSessionOperationExecutor$execute$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            if (obj != null) {
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            Result.Companion companion162 = Result.INSTANCE;
                            m4812constructorimpl8 = Result.m4812constructorimpl(ResultKt.createFailure(th));
                            main3 = Dispatchers.getMain();
                            customerSessionOperationExecutor$execute$9 = new CustomerSessionOperationExecutor$execute$9(customerSessionOperationExecutor8, ephemeralOperation2, m4812constructorimpl8, null);
                            customerSessionOperationExecutor$execute$1.L$0 = null;
                            customerSessionOperationExecutor$execute$1.L$1 = null;
                            customerSessionOperationExecutor$execute$1.label = 16;
                            if (BuildersKt.withContext(main3, customerSessionOperationExecutor$execute$9, customerSessionOperationExecutor$execute$1) == coroutine_suspended) {
                            }
                            return Unit.INSTANCE;
                        }
                        break;
                    case 16:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        customerSessionOperationExecutor$execute$1 = new CustomerSessionOperationExecutor$execute$1(this, continuation);
        Object obj2 = customerSessionOperationExecutor$execute$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (customerSessionOperationExecutor$execute$1.label) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCustomerRetrieved(EphemeralOperation operation, Object result) {
        CustomerSession.CustomerRetrievalListener customerRetrievalListener = (CustomerSession.CustomerRetrievalListener) getListener(operation.getId());
        Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(result);
        if (m4815exceptionOrNullimpl == null) {
            Customer customer = (Customer) result;
            this.onCustomerUpdated.invoke(customer);
            if (customerRetrievalListener == null) {
                return;
            }
            customerRetrievalListener.onCustomerRetrieved(customer);
            return;
        }
        onError(customerRetrievalListener, m4815exceptionOrNullimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(CustomerSession.RetrievalListener listener, Throwable error) {
        if (!(error instanceof StripeException)) {
            if (listener == null) {
                return;
            }
            String message = error.getMessage();
            listener.onError(0, message != null ? message : "", null);
            return;
        }
        if (listener == null) {
            return;
        }
        StripeException stripeException = (StripeException) error;
        int statusCode = stripeException.getStatusCode();
        String message2 = error.getMessage();
        listener.onError(statusCode, message2 != null ? message2 : "", stripeException.getStripeError());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final <L extends CustomerSession.RetrievalListener> L getListener(String operationId) {
        return (L) this.listeners.remove(operationId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object retrieveCustomerWithKey(EphemeralKey ephemeralKey, Set<String> set, Continuation<? super Customer> continuation) throws StripeException {
        return this.stripeRepository.retrieveCustomer$payments_core_release(ephemeralKey.getObjectId$payments_core_release(), set, new ApiRequest.Options(ephemeralKey.getSecret(), this.stripeAccountId, null, 4, null), continuation);
    }

    /* compiled from: CustomerSessionOperationExecutor.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/stripe/android/CustomerSessionOperationExecutor$Companion;", "", "()V", "REQUIRED_ERROR", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* loaded from: classes5.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
