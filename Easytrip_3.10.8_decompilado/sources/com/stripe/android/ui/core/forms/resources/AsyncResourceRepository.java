package com.stripe.android.ui.core.forms.resources;

import android.content.res.Resources;
import com.stripe.android.core.injection.IOContext;
import com.stripe.android.core.model.CountryUtils;
import com.stripe.android.ui.core.address.AddressFieldElementRepository;
import com.stripe.android.ui.core.elements.BankRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* compiled from: AsyncResourceRepository.kt */
@Singleton
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0011\u0010\u0014\u001a\u00020\u0015H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, d2 = {"Lcom/stripe/android/ui/core/forms/resources/AsyncResourceRepository;", "Lcom/stripe/android/ui/core/forms/resources/ResourceRepository;", "resources", "Landroid/content/res/Resources;", "workContext", "Lkotlin/coroutines/CoroutineContext;", "locale", "Ljava/util/Locale;", "(Landroid/content/res/Resources;Lkotlin/coroutines/CoroutineContext;Ljava/util/Locale;)V", "addressRepository", "Lcom/stripe/android/ui/core/address/AddressFieldElementRepository;", "bankRepository", "Lcom/stripe/android/ui/core/elements/BankRepository;", "loadingJobs", "", "Lkotlinx/coroutines/Job;", "getAddressRepository", "getBankRepository", "isLoaded", "", "waitUntilLoaded", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "payments-ui-core_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AsyncResourceRepository implements ResourceRepository {
    public static final int $stable = 8;
    private AddressFieldElementRepository addressRepository;
    private BankRepository bankRepository;
    private final List<Job> loadingJobs;
    private final Locale locale;
    private final Resources resources;
    private final CoroutineContext workContext;

    @Inject
    public AsyncResourceRepository(Resources resources, @IOContext CoroutineContext workContext, Locale locale) {
        Intrinsics.checkNotNullParameter(workContext, "workContext");
        this.resources = resources;
        this.workContext = workContext;
        this.locale = locale;
        ArrayList arrayList = new ArrayList();
        this.loadingJobs = arrayList;
        arrayList.add(BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(workContext), null, null, new AnonymousClass1(null), 3, null));
        arrayList.add(BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(workContext), null, null, new AnonymousClass2(null), 3, null));
        arrayList.add(BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(workContext), null, null, new AnonymousClass3(null), 3, null));
    }

    /* compiled from: AsyncResourceRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$1", f = "AsyncResourceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AsyncResourceRepository.this.bankRepository = new BankRepository(AsyncResourceRepository.this.resources);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AsyncResourceRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$2", f = "AsyncResourceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AsyncResourceRepository.this.addressRepository = new AddressFieldElementRepository(AsyncResourceRepository.this.resources);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: AsyncResourceRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$3", f = "AsyncResourceRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.stripe.android.ui.core.forms.resources.AsyncResourceRepository$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CountryUtils countryUtils = CountryUtils.INSTANCE;
            Locale locale = AsyncResourceRepository.this.locale;
            if (locale == null) {
                locale = Locale.US;
            }
            Intrinsics.checkNotNullExpressionValue(locale, "locale ?: Locale.US");
            countryUtils.getOrderedCountries(locale);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.stripe.android.ui.core.forms.resources.ResourceRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object waitUntilLoaded(Continuation<? super Unit> continuation) {
        AsyncResourceRepository$waitUntilLoaded$1 asyncResourceRepository$waitUntilLoaded$1;
        int i;
        AsyncResourceRepository asyncResourceRepository;
        if (continuation instanceof AsyncResourceRepository$waitUntilLoaded$1) {
            asyncResourceRepository$waitUntilLoaded$1 = (AsyncResourceRepository$waitUntilLoaded$1) continuation;
            if ((asyncResourceRepository$waitUntilLoaded$1.label & Integer.MIN_VALUE) != 0) {
                asyncResourceRepository$waitUntilLoaded$1.label -= Integer.MIN_VALUE;
                Object obj = asyncResourceRepository$waitUntilLoaded$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = asyncResourceRepository$waitUntilLoaded$1.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    List<Job> list = this.loadingJobs;
                    asyncResourceRepository$waitUntilLoaded$1.L$0 = this;
                    asyncResourceRepository$waitUntilLoaded$1.label = 1;
                    if (AwaitKt.joinAll(list, asyncResourceRepository$waitUntilLoaded$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    asyncResourceRepository = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    asyncResourceRepository = (AsyncResourceRepository) asyncResourceRepository$waitUntilLoaded$1.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                asyncResourceRepository.loadingJobs.clear();
                return Unit.INSTANCE;
            }
        }
        asyncResourceRepository$waitUntilLoaded$1 = new AsyncResourceRepository$waitUntilLoaded$1(this, continuation);
        Object obj2 = asyncResourceRepository$waitUntilLoaded$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = asyncResourceRepository$waitUntilLoaded$1.label;
        if (i != 0) {
        }
        asyncResourceRepository.loadingJobs.clear();
        return Unit.INSTANCE;
    }

    @Override // com.stripe.android.ui.core.forms.resources.ResourceRepository
    public boolean isLoaded() {
        return this.loadingJobs.isEmpty();
    }

    @Override // com.stripe.android.ui.core.forms.resources.ResourceRepository
    public BankRepository getBankRepository() {
        BankRepository bankRepository = this.bankRepository;
        if (bankRepository != null) {
            return bankRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bankRepository");
        return null;
    }

    @Override // com.stripe.android.ui.core.forms.resources.ResourceRepository
    public AddressFieldElementRepository getAddressRepository() {
        AddressFieldElementRepository addressFieldElementRepository = this.addressRepository;
        if (addressFieldElementRepository != null) {
            return addressFieldElementRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("addressRepository");
        return null;
    }
}
