package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionState;
import com.grupopakar.zapateriaspakarapp.viewmodel.CollectionViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CategoriesScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$CategoriesScreen$2$1", f = "CategoriesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class CategoriesScreenKt$CategoriesScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CollectionViewModel $collectionViewModel;
    final /* synthetic */ MutableState<List<ItemMenuDTO>> $currentItems$delegate;
    final /* synthetic */ State<CollectionState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CategoriesScreenKt$CategoriesScreen$2$1(CollectionViewModel collectionViewModel, State<CollectionState> state, MutableState<List<ItemMenuDTO>> mutableState, Continuation<? super CategoriesScreenKt$CategoriesScreen$2$1> continuation) {
        super(2, continuation);
        this.$collectionViewModel = collectionViewModel;
        this.$state$delegate = state;
        this.$currentItems$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoriesScreenKt$CategoriesScreen$2$1(this.$collectionViewModel, this.$state$delegate, this.$currentItems$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CategoriesScreenKt$CategoriesScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CollectionState CategoriesScreen$lambda$2;
        List CategoriesScreen$lambda$5;
        CollectionState CategoriesScreen$lambda$22;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CategoriesScreen$lambda$2 = CategoriesScreenKt.CategoriesScreen$lambda$2(this.$state$delegate);
            if (!CategoriesScreen$lambda$2.getCategoriesMenu().isEmpty()) {
                CategoriesScreen$lambda$5 = CategoriesScreenKt.CategoriesScreen$lambda$5(this.$currentItems$delegate);
                if (CategoriesScreen$lambda$5 == null) {
                    MutableState<List<ItemMenuDTO>> mutableState = this.$currentItems$delegate;
                    CategoriesScreen$lambda$22 = CategoriesScreenKt.CategoriesScreen$lambda$2(this.$state$delegate);
                    mutableState.setValue(CategoriesScreen$lambda$22.getCategoriesMenu());
                    return Unit.INSTANCE;
                }
            }
            this.$collectionViewModel.getCategoriesMenu();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
