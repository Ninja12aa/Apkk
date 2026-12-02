package com.stripe.android.paymentsheet.repositories;

import com.stripe.android.core.Logger;
import com.stripe.android.model.PaymentMethod;
import com.stripe.android.paymentsheet.PaymentSheet;
import java.util.ArrayList;
import java.util.Collection;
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
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.SupervisorKt;

/* compiled from: CustomerApiRepository.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/stripe/android/model/PaymentMethod;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.paymentsheet.repositories.CustomerApiRepository$getPaymentMethods$2", f = "CustomerApiRepository.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class CustomerApiRepository$getPaymentMethods$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PaymentMethod>>, Object> {
    final /* synthetic */ PaymentSheet.CustomerConfiguration $customerConfig;
    final /* synthetic */ List<PaymentMethod.Type> $types;
    int label;
    final /* synthetic */ CustomerApiRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CustomerApiRepository$getPaymentMethods$2(List<? extends PaymentMethod.Type> list, CustomerApiRepository customerApiRepository, PaymentSheet.CustomerConfiguration customerConfiguration, Continuation<? super CustomerApiRepository$getPaymentMethods$2> continuation) {
        super(2, continuation);
        this.$types = list;
        this.this$0 = customerApiRepository;
        this.$customerConfig = customerConfiguration;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomerApiRepository$getPaymentMethods$2(this.$types, this.this$0, this.$customerConfig, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PaymentMethod>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<PaymentMethod>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PaymentMethod>> continuation) {
        return ((CustomerApiRepository$getPaymentMethods$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomerApiRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/stripe/android/model/PaymentMethod;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.stripe.android.paymentsheet.repositories.CustomerApiRepository$getPaymentMethods$2$1", f = "CustomerApiRepository.kt", i = {0, 0}, l = {55}, m = "invokeSuspend", n = {"$this$supervisorScope", "destination$iv$iv"}, s = {"L$0", "L$2"})
    /* renamed from: com.stripe.android.paymentsheet.repositories.CustomerApiRepository$getPaymentMethods$2$1, reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends PaymentMethod>>, Object> {
        final /* synthetic */ PaymentSheet.CustomerConfiguration $customerConfig;
        final /* synthetic */ List<PaymentMethod.Type> $types;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ CustomerApiRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(List<? extends PaymentMethod.Type> list, CustomerApiRepository customerApiRepository, PaymentSheet.CustomerConfiguration customerConfiguration, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$types = list;
            this.this$0 = customerApiRepository;
            this.$customerConfig = customerConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$types, this.this$0, this.$customerConfig, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends PaymentMethod>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<PaymentMethod>>) continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<PaymentMethod>> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x00c6  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00e1  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ab -> B:7:0x00ac). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            CustomerApiRepository customerApiRepository;
            Collection arrayList;
            Iterator it;
            Deferred async$default;
            Object m4812constructorimpl;
            Logger logger;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                List<PaymentMethod.Type> list = this.$types;
                CustomerApiRepository customerApiRepository2 = this.this$0;
                PaymentSheet.CustomerConfiguration customerConfiguration = this.$customerConfig;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new CustomerApiRepository$getPaymentMethods$2$1$1$1(customerApiRepository2, customerConfiguration, (PaymentMethod.Type) it2.next(), null), 3, null);
                    arrayList2.add(async$default);
                }
                ArrayList arrayList3 = arrayList2;
                CustomerApiRepository customerApiRepository3 = this.this$0;
                coroutineScope = coroutineScope2;
                customerApiRepository = customerApiRepository3;
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                it = arrayList3.iterator();
                if (it.hasNext()) {
                }
            } else if (i == 1) {
                arrayList = (Collection) this.L$4;
                it = (Iterator) this.L$3;
                Collection collection = (Collection) this.L$2;
                customerApiRepository = (CustomerApiRepository) this.L$1;
                coroutineScope = (CoroutineScope) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Throwable th) {
                    Result.Companion companion = Result.INSTANCE;
                    m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
                }
                m4812constructorimpl = Result.m4812constructorimpl((List) obj);
                Throwable m4815exceptionOrNullimpl = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                if (m4815exceptionOrNullimpl != null) {
                    logger = customerApiRepository.logger;
                    logger.error("Failed to retrieve payment methods.", m4815exceptionOrNullimpl);
                }
                List emptyList = CollectionsKt.emptyList();
                if (Result.m4818isFailureimpl(m4812constructorimpl)) {
                    m4812constructorimpl = emptyList;
                }
                arrayList.add((List) m4812constructorimpl);
                arrayList = collection;
                if (it.hasNext()) {
                    Deferred deferred = (Deferred) it.next();
                    try {
                    } catch (Throwable th2) {
                        collection = arrayList;
                        Result.Companion companion2 = Result.INSTANCE;
                        m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.Companion companion3 = Result.INSTANCE;
                    this.L$0 = coroutineScope;
                    this.L$1 = customerApiRepository;
                    this.L$2 = arrayList;
                    this.L$3 = it;
                    this.L$4 = arrayList;
                    this.label = 1;
                    obj = deferred.await(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    collection = arrayList;
                    m4812constructorimpl = Result.m4812constructorimpl((List) obj);
                    Throwable m4815exceptionOrNullimpl2 = Result.m4815exceptionOrNullimpl(m4812constructorimpl);
                    if (m4815exceptionOrNullimpl2 != null) {
                    }
                    List emptyList2 = CollectionsKt.emptyList();
                    if (Result.m4818isFailureimpl(m4812constructorimpl)) {
                    }
                    arrayList.add((List) m4812constructorimpl);
                    arrayList = collection;
                    if (it.hasNext()) {
                        return CollectionsKt.flatten((List) arrayList);
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = SupervisorKt.supervisorScope(new AnonymousClass1(this.$types, this.this$0, this.$customerConfig, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
