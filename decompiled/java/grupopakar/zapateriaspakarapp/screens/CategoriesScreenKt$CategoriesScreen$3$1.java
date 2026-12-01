package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.navigation.NavHostController;
import com.grupopakar.zapateriaspakarapp.dto.ItemMenuDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CategoriesScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$CategoriesScreen$3$1", f = "CategoriesScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class CategoriesScreenKt$CategoriesScreen$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<List<ItemMenuDTO>> $currentItems$delegate;
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ List<List<ItemMenuDTO>> $navigationStack;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $setOnBackClick;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    CategoriesScreenKt$CategoriesScreen$3$1(Function1<? super Function0<Unit>, Unit> function1, List<List<ItemMenuDTO>> list, NavHostController navHostController, MutableState<List<ItemMenuDTO>> mutableState, Continuation<? super CategoriesScreenKt$CategoriesScreen$3$1> continuation) {
        super(2, continuation);
        this.$setOnBackClick = function1;
        this.$navigationStack = list;
        this.$navController = navHostController;
        this.$currentItems$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CategoriesScreenKt$CategoriesScreen$3$1(this.$setOnBackClick, this.$navigationStack, this.$navController, this.$currentItems$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CategoriesScreenKt$CategoriesScreen$3$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Function1<Function0<Unit>, Unit> function1 = this.$setOnBackClick;
        final List<List<ItemMenuDTO>> list = this.$navigationStack;
        final NavHostController navHostController = this.$navController;
        final MutableState<List<ItemMenuDTO>> mutableState = this.$currentItems$delegate;
        function1.invoke(new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.CategoriesScreenKt$CategoriesScreen$3$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit invokeSuspend$lambda$0;
                invokeSuspend$lambda$0 = CategoriesScreenKt$CategoriesScreen$3$1.invokeSuspend$lambda$0(list, navHostController, mutableState);
                return invokeSuspend$lambda$0;
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(List list, NavHostController navHostController, MutableState mutableState) {
        List CategoriesScreen$lambda$5;
        CategoriesScreen$lambda$5 = CategoriesScreenKt.CategoriesScreen$lambda$5(mutableState);
        if (CategoriesScreen$lambda$5 != null) {
            if (list.isEmpty()) {
                navHostController.popBackStack();
            } else {
                mutableState.setValue((List) list.remove(CollectionsKt.getLastIndex(list)));
            }
        } else {
            navHostController.popBackStack();
        }
        return Unit.INSTANCE;
    }
}
