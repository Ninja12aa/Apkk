package com.stripe.android.cards;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InMemoryCardAccountRangeSource.kt */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.stripe.android.cards.InMemoryCardAccountRangeSource", f = "InMemoryCardAccountRangeSource.kt", i = {0}, l = {16}, m = "getAccountRange", n = {"cardNumber"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class InMemoryCardAccountRangeSource$getAccountRange$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InMemoryCardAccountRangeSource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InMemoryCardAccountRangeSource$getAccountRange$1(InMemoryCardAccountRangeSource inMemoryCardAccountRangeSource, Continuation<? super InMemoryCardAccountRangeSource$getAccountRange$1> continuation) {
        super(continuation);
        this.this$0 = inMemoryCardAccountRangeSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.getAccountRange(null, this);
    }
}
