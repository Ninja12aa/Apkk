package com.stripe.android;

import com.stripe.android.core.networking.StripeNetworkClient;
import com.stripe.android.core.networking.StripeResponse;
import com.stripe.android.networking.FraudDetectionData;
import com.stripe.android.networking.FraudDetectionDataRequest;
import com.stripe.android.networking.FraudDetectionDataRequestFactory;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FraudDetectionDataRepository.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/stripe/android/networking/FraudDetectionData;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.DefaultFraudDetectionDataRepository$getLatest$2", f = "FraudDetectionDataRepository.kt", i = {0}, l = {70, 76}, m = "invokeSuspend", n = {"$this$withContext"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class DefaultFraudDetectionDataRepository$getLatest$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FraudDetectionData>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ DefaultFraudDetectionDataRepository this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultFraudDetectionDataRepository$getLatest$2(DefaultFraudDetectionDataRepository defaultFraudDetectionDataRepository, Continuation<? super DefaultFraudDetectionDataRepository$getLatest$2> continuation) {
        super(2, continuation);
        this.this$0 = defaultFraudDetectionDataRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DefaultFraudDetectionDataRepository$getLatest$2 defaultFraudDetectionDataRepository$getLatest$2 = new DefaultFraudDetectionDataRepository$getLatest$2(this.this$0, continuation);
        defaultFraudDetectionDataRepository$getLatest$2.L$0 = obj;
        return defaultFraudDetectionDataRepository$getLatest$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FraudDetectionData> continuation) {
        return ((DefaultFraudDetectionDataRepository$getLatest$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        if (r7.isExpired(((java.lang.Number) r4.invoke()).longValue()) != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0091  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object m4812constructorimpl;
        FraudDetectionData fraudDetectionData;
        FraudDetectionData fraudDetectionData2;
        FraudDetectionDataStore fraudDetectionDataStore;
        StripeNetworkClient stripeNetworkClient;
        FraudDetectionDataRequestFactory fraudDetectionDataRequestFactory;
        Function0 function0;
        FraudDetectionData fraudDetectionData3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            Result.Companion companion = Result.INSTANCE;
            m4812constructorimpl = Result.m4812constructorimpl(ResultKt.createFailure(th));
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            fraudDetectionDataStore = this.this$0.localStore;
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = fraudDetectionDataStore.get(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                fraudDetectionData3 = FraudDetectionDataRepositoryKt.fraudDetectionData((StripeResponse) obj);
                m4812constructorimpl = Result.m4812constructorimpl(fraudDetectionData3);
                fraudDetectionData = (FraudDetectionData) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
                fraudDetectionData2 = this.this$0.cachedFraudDetectionData;
                if (!Intrinsics.areEqual(fraudDetectionData2, fraudDetectionData) && fraudDetectionData != null) {
                    this.this$0.save(fraudDetectionData);
                }
                return fraudDetectionData;
            }
            ResultKt.throwOnFailure(obj);
        }
        DefaultFraudDetectionDataRepository defaultFraudDetectionDataRepository = this.this$0;
        fraudDetectionData = (FraudDetectionData) obj;
        if (fraudDetectionData != null) {
            function0 = FraudDetectionDataRepositoryKt.timestampSupplier;
        }
        Result.Companion companion2 = Result.INSTANCE;
        stripeNetworkClient = defaultFraudDetectionDataRepository.stripeNetworkClient;
        fraudDetectionDataRequestFactory = defaultFraudDetectionDataRepository.fraudDetectionDataRequestFactory;
        FraudDetectionDataRequest create = fraudDetectionDataRequestFactory.create(fraudDetectionData);
        this.L$0 = null;
        this.label = 2;
        obj = stripeNetworkClient.executeRequest(create, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        fraudDetectionData3 = FraudDetectionDataRepositoryKt.fraudDetectionData((StripeResponse) obj);
        m4812constructorimpl = Result.m4812constructorimpl(fraudDetectionData3);
        fraudDetectionData = (FraudDetectionData) (Result.m4818isFailureimpl(m4812constructorimpl) ? null : m4812constructorimpl);
        fraudDetectionData2 = this.this$0.cachedFraudDetectionData;
        if (!Intrinsics.areEqual(fraudDetectionData2, fraudDetectionData)) {
            this.this$0.save(fraudDetectionData);
        }
        return fraudDetectionData;
    }
}
