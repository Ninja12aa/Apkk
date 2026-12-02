package com.stripe.android.cards;

import com.stripe.android.cards.CardNumber;
import com.stripe.android.model.AccountRange;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: InMemoryCardAccountRangeSource.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/stripe/android/cards/InMemoryCardAccountRangeSource;", "Lcom/stripe/android/cards/CardAccountRangeSource;", "store", "Lcom/stripe/android/cards/CardAccountRangeStore;", "(Lcom/stripe/android/cards/CardAccountRangeStore;)V", "loading", "Lkotlinx/coroutines/flow/Flow;", "", "getLoading", "()Lkotlinx/coroutines/flow/Flow;", "getAccountRange", "Lcom/stripe/android/model/AccountRange;", "cardNumber", "Lcom/stripe/android/cards/CardNumber$Unvalidated;", "(Lcom/stripe/android/cards/CardNumber$Unvalidated;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InMemoryCardAccountRangeSource implements CardAccountRangeSource {
    private final Flow<Boolean> loading;
    private final CardAccountRangeStore store;

    public InMemoryCardAccountRangeSource(CardAccountRangeStore store) {
        Intrinsics.checkNotNullParameter(store, "store");
        this.store = store;
        this.loading = FlowKt.flowOf(false);
    }

    @Override // com.stripe.android.cards.CardAccountRangeSource
    public Flow<Boolean> getLoading() {
        return this.loading;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006c A[EDGE_INSN: B:21:0x006c->B:17:0x006c BREAK  A[LOOP:0: B:11:0x0054->B:20:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.stripe.android.cards.CardAccountRangeSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccountRange(CardNumber.Unvalidated unvalidated, Continuation<? super AccountRange> continuation) {
        InMemoryCardAccountRangeSource$getAccountRange$1 inMemoryCardAccountRangeSource$getAccountRange$1;
        int i;
        Iterator it;
        if (continuation instanceof InMemoryCardAccountRangeSource$getAccountRange$1) {
            inMemoryCardAccountRangeSource$getAccountRange$1 = (InMemoryCardAccountRangeSource$getAccountRange$1) continuation;
            if ((inMemoryCardAccountRangeSource$getAccountRange$1.label & Integer.MIN_VALUE) != 0) {
                inMemoryCardAccountRangeSource$getAccountRange$1.label -= Integer.MIN_VALUE;
                Object obj = inMemoryCardAccountRangeSource$getAccountRange$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = inMemoryCardAccountRangeSource$getAccountRange$1.label;
                Object obj2 = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Bin bin = unvalidated.getBin();
                    if (bin == null) {
                        return null;
                    }
                    CardAccountRangeStore cardAccountRangeStore = this.store;
                    inMemoryCardAccountRangeSource$getAccountRange$1.L$0 = unvalidated;
                    inMemoryCardAccountRangeSource$getAccountRange$1.label = 1;
                    obj = cardAccountRangeStore.get(bin, inMemoryCardAccountRangeSource$getAccountRange$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    unvalidated = (CardNumber.Unvalidated) inMemoryCardAccountRangeSource$getAccountRange$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                it = ((Iterable) obj).iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((AccountRange) next).getBinRange().matches$payments_core_release(unvalidated)) {
                        obj2 = next;
                        break;
                    }
                }
                return (AccountRange) obj2;
            }
        }
        inMemoryCardAccountRangeSource$getAccountRange$1 = new InMemoryCardAccountRangeSource$getAccountRange$1(this, continuation);
        Object obj3 = inMemoryCardAccountRangeSource$getAccountRange$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = inMemoryCardAccountRangeSource$getAccountRange$1.label;
        Object obj22 = null;
        if (i != 0) {
        }
        it = ((Iterable) obj3).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return (AccountRange) obj22;
    }
}
