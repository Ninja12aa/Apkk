package com.stripe.android.cards;

import androidx.exifinterface.media.ExifInterface;
import com.stripe.android.cards.CardNumber;
import com.stripe.android.model.AccountRange;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: DefaultCardAccountRangeRepository.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, d2 = {"Lcom/stripe/android/cards/DefaultCardAccountRangeRepository;", "Lcom/stripe/android/cards/CardAccountRangeRepository;", "inMemorySource", "Lcom/stripe/android/cards/CardAccountRangeSource;", "remoteSource", "staticSource", "store", "Lcom/stripe/android/cards/CardAccountRangeStore;", "(Lcom/stripe/android/cards/CardAccountRangeSource;Lcom/stripe/android/cards/CardAccountRangeSource;Lcom/stripe/android/cards/CardAccountRangeSource;Lcom/stripe/android/cards/CardAccountRangeStore;)V", "loading", "Lkotlinx/coroutines/flow/Flow;", "", "getLoading", "()Lkotlinx/coroutines/flow/Flow;", "getAccountRange", "Lcom/stripe/android/model/AccountRange;", "cardNumber", "Lcom/stripe/android/cards/CardNumber$Unvalidated;", "(Lcom/stripe/android/cards/CardNumber$Unvalidated;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payments-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DefaultCardAccountRangeRepository implements CardAccountRangeRepository {
    private final CardAccountRangeSource inMemorySource;
    private final Flow<Boolean> loading;
    private final CardAccountRangeSource remoteSource;
    private final CardAccountRangeSource staticSource;
    private final CardAccountRangeStore store;

    public DefaultCardAccountRangeRepository(CardAccountRangeSource inMemorySource, CardAccountRangeSource remoteSource, CardAccountRangeSource staticSource, CardAccountRangeStore store) {
        Intrinsics.checkNotNullParameter(inMemorySource, "inMemorySource");
        Intrinsics.checkNotNullParameter(remoteSource, "remoteSource");
        Intrinsics.checkNotNullParameter(staticSource, "staticSource");
        Intrinsics.checkNotNullParameter(store, "store");
        this.inMemorySource = inMemorySource;
        this.remoteSource = remoteSource;
        this.staticSource = staticSource;
        this.store = store;
        Object[] array = CollectionsKt.toList(CollectionsKt.listOf((Object[]) new Flow[]{inMemorySource.getLoading(), remoteSource.getLoading(), staticSource.getLoading()})).toArray(new Flow[0]);
        if (array != null) {
            final Flow[] flowArr = (Flow[]) array;
            this.loading = new Flow<Boolean>() { // from class: com.stripe.android.cards.DefaultCardAccountRangeRepository$special$$inlined$combine$1
                @Override // kotlinx.coroutines.flow.Flow
                public Object collect(FlowCollector<? super Boolean> flowCollector, Continuation continuation) {
                    Flow[] flowArr2 = flowArr;
                    final Flow[] flowArr3 = flowArr;
                    Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<Boolean[]>() { // from class: com.stripe.android.cards.DefaultCardAccountRangeRepository$special$$inlined$combine$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Boolean[] invoke() {
                            return new Boolean[flowArr3.length];
                        }
                    }, new AnonymousClass3(null), continuation);
                    return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
                }

                /* compiled from: Zip.kt */
                @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@¨\u0006\u0007"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "com.stripe.android.cards.DefaultCardAccountRangeRepository$special$$inlined$combine$1$3", f = "DefaultCardAccountRangeRepository.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.stripe.android.cards.DefaultCardAccountRangeRepository$special$$inlined$combine$1$3, reason: invalid class name */
                /* loaded from: classes5.dex */
                public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Boolean>, Boolean[], Continuation<? super Unit>, Object> {
                    private /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    int label;

                    public AnonymousClass3(Continuation continuation) {
                        super(3, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(FlowCollector<? super Boolean> flowCollector, Boolean[] boolArr, Continuation<? super Unit> continuation) {
                        AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                        anonymousClass3.L$0 = flowCollector;
                        anonymousClass3.L$1 = boolArr;
                        return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            FlowCollector flowCollector = (FlowCollector) this.L$0;
                            AnonymousClass3 anonymousClass3 = this;
                            Boolean[] boolArr = (Boolean[]) ((Object[]) this.L$1);
                            int length = boolArr.length;
                            boolean z = false;
                            int i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    break;
                                }
                                Boolean bool = boolArr[i2];
                                i2++;
                                if (bool.booleanValue()) {
                                    z = true;
                                    break;
                                }
                            }
                            Boolean boxBoolean = Boxing.boxBoolean(z);
                            this.label = 1;
                            if (flowCollector.emit(boxBoolean, anonymousClass3) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        return Unit.INSTANCE;
                    }
                }
            };
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // com.stripe.android.cards.CardAccountRangeRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getAccountRange(CardNumber.Unvalidated unvalidated, Continuation<? super AccountRange> continuation) {
        DefaultCardAccountRangeRepository$getAccountRange$1 defaultCardAccountRangeRepository$getAccountRange$1;
        Object obj;
        int i;
        DefaultCardAccountRangeRepository defaultCardAccountRangeRepository;
        AccountRange accountRange;
        if (continuation instanceof DefaultCardAccountRangeRepository$getAccountRange$1) {
            defaultCardAccountRangeRepository$getAccountRange$1 = (DefaultCardAccountRangeRepository$getAccountRange$1) continuation;
            if ((defaultCardAccountRangeRepository$getAccountRange$1.label & Integer.MIN_VALUE) != 0) {
                defaultCardAccountRangeRepository$getAccountRange$1.label -= Integer.MIN_VALUE;
                obj = defaultCardAccountRangeRepository$getAccountRange$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = defaultCardAccountRangeRepository$getAccountRange$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    Bin bin = unvalidated.getBin();
                    if (bin == null) {
                        return null;
                    }
                    CardAccountRangeStore cardAccountRangeStore = this.store;
                    defaultCardAccountRangeRepository$getAccountRange$1.L$0 = this;
                    defaultCardAccountRangeRepository$getAccountRange$1.L$1 = unvalidated;
                    defaultCardAccountRangeRepository$getAccountRange$1.label = 1;
                    obj = cardAccountRangeStore.contains(bin, defaultCardAccountRangeRepository$getAccountRange$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    defaultCardAccountRangeRepository = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            unvalidated = (CardNumber.Unvalidated) defaultCardAccountRangeRepository$getAccountRange$1.L$1;
                            defaultCardAccountRangeRepository = (DefaultCardAccountRangeRepository) defaultCardAccountRangeRepository$getAccountRange$1.L$0;
                            ResultKt.throwOnFailure(obj);
                            accountRange = (AccountRange) obj;
                            if (accountRange == null) {
                            }
                            return accountRange;
                        }
                        if (i != 3) {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            accountRange = (AccountRange) obj;
                            return accountRange;
                        }
                        unvalidated = (CardNumber.Unvalidated) defaultCardAccountRangeRepository$getAccountRange$1.L$1;
                        defaultCardAccountRangeRepository = (DefaultCardAccountRangeRepository) defaultCardAccountRangeRepository$getAccountRange$1.L$0;
                        ResultKt.throwOnFailure(obj);
                        accountRange = (AccountRange) obj;
                        if (accountRange == null) {
                            CardAccountRangeSource cardAccountRangeSource = defaultCardAccountRangeRepository.staticSource;
                            defaultCardAccountRangeRepository$getAccountRange$1.L$0 = null;
                            defaultCardAccountRangeRepository$getAccountRange$1.L$1 = null;
                            defaultCardAccountRangeRepository$getAccountRange$1.label = 4;
                            obj = cardAccountRangeSource.getAccountRange(unvalidated, defaultCardAccountRangeRepository$getAccountRange$1);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            accountRange = (AccountRange) obj;
                        }
                        return accountRange;
                    }
                    unvalidated = (CardNumber.Unvalidated) defaultCardAccountRangeRepository$getAccountRange$1.L$1;
                    defaultCardAccountRangeRepository = (DefaultCardAccountRangeRepository) defaultCardAccountRangeRepository$getAccountRange$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    CardAccountRangeSource cardAccountRangeSource2 = defaultCardAccountRangeRepository.inMemorySource;
                    defaultCardAccountRangeRepository$getAccountRange$1.L$0 = defaultCardAccountRangeRepository;
                    defaultCardAccountRangeRepository$getAccountRange$1.L$1 = unvalidated;
                    defaultCardAccountRangeRepository$getAccountRange$1.label = 2;
                    obj = cardAccountRangeSource2.getAccountRange(unvalidated, defaultCardAccountRangeRepository$getAccountRange$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    accountRange = (AccountRange) obj;
                    if (accountRange == null) {
                    }
                    return accountRange;
                }
                CardAccountRangeSource cardAccountRangeSource3 = defaultCardAccountRangeRepository.remoteSource;
                defaultCardAccountRangeRepository$getAccountRange$1.L$0 = defaultCardAccountRangeRepository;
                defaultCardAccountRangeRepository$getAccountRange$1.L$1 = unvalidated;
                defaultCardAccountRangeRepository$getAccountRange$1.label = 3;
                obj = cardAccountRangeSource3.getAccountRange(unvalidated, defaultCardAccountRangeRepository$getAccountRange$1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                accountRange = (AccountRange) obj;
                if (accountRange == null) {
                }
                return accountRange;
            }
        }
        defaultCardAccountRangeRepository$getAccountRange$1 = new DefaultCardAccountRangeRepository$getAccountRange$1(this, continuation);
        obj = defaultCardAccountRangeRepository$getAccountRange$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = defaultCardAccountRangeRepository$getAccountRange$1.label;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    @Override // com.stripe.android.cards.CardAccountRangeRepository
    public Flow<Boolean> getLoading() {
        return this.loading;
    }
}
