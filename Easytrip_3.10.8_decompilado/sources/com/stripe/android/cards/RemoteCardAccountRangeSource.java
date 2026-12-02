package com.stripe.android.cards;

import com.stripe.android.cards.CardNumber;
import com.stripe.android.core.networking.AnalyticsRequestExecutor;
import com.stripe.android.model.AccountRange;
import com.stripe.android.model.CardMetadata;
import com.stripe.android.networking.ApiRequest;
import com.stripe.android.networking.PaymentAnalyticsEvent;
import com.stripe.android.networking.PaymentAnalyticsRequestFactory;
import com.stripe.android.networking.StripeRepository;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: RemoteCardAccountRangeSource.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/stripe/android/cards/RemoteCardAccountRangeSource;", "Lcom/stripe/android/cards/CardAccountRangeSource;", "stripeRepository", "Lcom/stripe/android/networking/StripeRepository;", "requestOptions", "Lcom/stripe/android/networking/ApiRequest$Options;", "cardAccountRangeStore", "Lcom/stripe/android/cards/CardAccountRangeStore;", "analyticsRequestExecutor", "Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;", "paymentAnalyticsRequestFactory", "Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;", "(Lcom/stripe/android/networking/StripeRepository;Lcom/stripe/android/networking/ApiRequest$Options;Lcom/stripe/android/cards/CardAccountRangeStore;Lcom/stripe/android/core/networking/AnalyticsRequestExecutor;Lcom/stripe/android/networking/PaymentAnalyticsRequestFactory;)V", "_loading", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "loading", "Lkotlinx/coroutines/flow/Flow;", "getLoading", "()Lkotlinx/coroutines/flow/Flow;", "getAccountRange", "Lcom/stripe/android/model/AccountRange;", "cardNumber", "Lcom/stripe/android/cards/CardNumber$Unvalidated;", "(Lcom/stripe/android/cards/CardNumber$Unvalidated;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCardMetadataMissingRange", "", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RemoteCardAccountRangeSource implements CardAccountRangeSource {
    private final MutableStateFlow<Boolean> _loading;
    private final AnalyticsRequestExecutor analyticsRequestExecutor;
    private final CardAccountRangeStore cardAccountRangeStore;
    private final PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory;
    private final ApiRequest.Options requestOptions;
    private final StripeRepository stripeRepository;

    public RemoteCardAccountRangeSource(StripeRepository stripeRepository, ApiRequest.Options requestOptions, CardAccountRangeStore cardAccountRangeStore, AnalyticsRequestExecutor analyticsRequestExecutor, PaymentAnalyticsRequestFactory paymentAnalyticsRequestFactory) {
        Intrinsics.checkNotNullParameter(stripeRepository, "stripeRepository");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        Intrinsics.checkNotNullParameter(cardAccountRangeStore, "cardAccountRangeStore");
        Intrinsics.checkNotNullParameter(analyticsRequestExecutor, "analyticsRequestExecutor");
        Intrinsics.checkNotNullParameter(paymentAnalyticsRequestFactory, "paymentAnalyticsRequestFactory");
        this.stripeRepository = stripeRepository;
        this.requestOptions = requestOptions;
        this.cardAccountRangeStore = cardAccountRangeStore;
        this.analyticsRequestExecutor = analyticsRequestExecutor;
        this.paymentAnalyticsRequestFactory = paymentAnalyticsRequestFactory;
        this._loading = StateFlowKt.MutableStateFlow(false);
    }

    @Override // com.stripe.android.cards.CardAccountRangeSource
    public Flow<Boolean> getLoading() {
        return this._loading;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.cards.CardAccountRangeSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccountRange(CardNumber.Unvalidated unvalidated, Continuation<? super AccountRange> continuation) {
        RemoteCardAccountRangeSource$getAccountRange$1 remoteCardAccountRangeSource$getAccountRange$1;
        int i;
        CardNumber.Unvalidated unvalidated2;
        Bin bin;
        RemoteCardAccountRangeSource remoteCardAccountRangeSource;
        List<AccountRange> accountRanges;
        if (continuation instanceof RemoteCardAccountRangeSource$getAccountRange$1) {
            remoteCardAccountRangeSource$getAccountRange$1 = (RemoteCardAccountRangeSource$getAccountRange$1) continuation;
            if ((remoteCardAccountRangeSource$getAccountRange$1.label & Integer.MIN_VALUE) != 0) {
                remoteCardAccountRangeSource$getAccountRange$1.label -= Integer.MIN_VALUE;
                Object obj = remoteCardAccountRangeSource$getAccountRange$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = remoteCardAccountRangeSource$getAccountRange$1.label;
                Object obj2 = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Bin bin2 = unvalidated.getBin();
                    if (bin2 != null) {
                        this._loading.setValue(Boxing.boxBoolean(true));
                        StripeRepository stripeRepository = this.stripeRepository;
                        ApiRequest.Options options = this.requestOptions;
                        remoteCardAccountRangeSource$getAccountRange$1.L$0 = this;
                        remoteCardAccountRangeSource$getAccountRange$1.L$1 = unvalidated;
                        remoteCardAccountRangeSource$getAccountRange$1.L$2 = bin2;
                        remoteCardAccountRangeSource$getAccountRange$1.label = 1;
                        Object cardMetadata$payments_core_release = stripeRepository.getCardMetadata$payments_core_release(bin2, options, remoteCardAccountRangeSource$getAccountRange$1);
                        if (cardMetadata$payments_core_release == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        unvalidated2 = unvalidated;
                        bin = bin2;
                        obj = cardMetadata$payments_core_release;
                        remoteCardAccountRangeSource = this;
                    }
                    return obj2;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bin = (Bin) remoteCardAccountRangeSource$getAccountRange$1.L$2;
                unvalidated2 = (CardNumber.Unvalidated) remoteCardAccountRangeSource$getAccountRange$1.L$1;
                remoteCardAccountRangeSource = (RemoteCardAccountRangeSource) remoteCardAccountRangeSource$getAccountRange$1.L$0;
                ResultKt.throwOnFailure(obj);
                CardMetadata cardMetadata = (CardMetadata) obj;
                accountRanges = cardMetadata != null ? null : cardMetadata.getAccountRanges();
                if (accountRanges == null) {
                    accountRanges = CollectionsKt.emptyList();
                }
                remoteCardAccountRangeSource.cardAccountRangeStore.save(bin, accountRanges);
                remoteCardAccountRangeSource._loading.setValue(Boxing.boxBoolean(false));
                if (!accountRanges.isEmpty()) {
                    Iterator<T> it = accountRanges.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((AccountRange) next).getBinRange().matches$payments_core_release(unvalidated2)) {
                            obj2 = next;
                            break;
                        }
                    }
                    obj2 = (AccountRange) obj2;
                    if (obj2 == null && unvalidated2.getIsValidLuhn()) {
                        remoteCardAccountRangeSource.onCardMetadataMissingRange();
                    }
                }
                return obj2;
            }
        }
        remoteCardAccountRangeSource$getAccountRange$1 = new RemoteCardAccountRangeSource$getAccountRange$1(this, continuation);
        Object obj3 = remoteCardAccountRangeSource$getAccountRange$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = remoteCardAccountRangeSource$getAccountRange$1.label;
        Object obj22 = null;
        if (i != 0) {
        }
        CardMetadata cardMetadata2 = (CardMetadata) obj3;
        if (cardMetadata2 != null) {
        }
        if (accountRanges == null) {
        }
        remoteCardAccountRangeSource.cardAccountRangeStore.save(bin, accountRanges);
        remoteCardAccountRangeSource._loading.setValue(Boxing.boxBoolean(false));
        if (!accountRanges.isEmpty()) {
        }
        return obj22;
    }

    private final void onCardMetadataMissingRange() {
        this.analyticsRequestExecutor.executeAsync(PaymentAnalyticsRequestFactory.createRequest$payments_core_release$default(this.paymentAnalyticsRequestFactory, PaymentAnalyticsEvent.CardMetadataMissingRange, null, null, null, null, 30, null));
    }
}
