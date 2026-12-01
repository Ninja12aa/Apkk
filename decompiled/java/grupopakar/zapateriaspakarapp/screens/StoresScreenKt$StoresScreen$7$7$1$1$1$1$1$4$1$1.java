package com.grupopakar.zapateriaspakarapp.screens;

import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StoresScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1", f = "StoresScreen.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $address;
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idStore;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ Function0<Unit> $returnProduct;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1(NavigationViewModel navigationViewModel, DataStoreManager dataStoreManager, String str, String str2, Function0<Unit> function0, Continuation<? super StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1> continuation) {
        super(2, continuation);
        this.$navigationViewModel = navigationViewModel;
        this.$dataStoreManager = dataStoreManager;
        this.$idStore = str;
        this.$address = str2;
        this.$returnProduct = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1(this.$navigationViewModel, this.$dataStoreManager, this.$idStore, this.$address, this.$returnProduct, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((StoresScreenKt$StoresScreen$7$7$1$1$1$1$1$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.$navigationViewModel.hideBottomSheet();
            this.label = 1;
            if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, this.$idStore, this.$address, null, null, null, this, 15204351, null) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$returnProduct.invoke();
        return Unit.INSTANCE;
    }
}
