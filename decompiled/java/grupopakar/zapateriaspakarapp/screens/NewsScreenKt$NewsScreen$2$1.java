package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: NewsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.NewsScreenKt$NewsScreen$2$1", f = "NewsScreen.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class NewsScreenKt$NewsScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<LisProductState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NewsScreenKt$NewsScreen$2$1(ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, State<LisProductState> state, MutableState<String> mutableState, Continuation<? super NewsScreenKt$NewsScreen$2$1> continuation) {
        super(2, continuation);
        this.$listProductViewModel = listProductViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$state$delegate = state;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NewsScreenKt$NewsScreen$2$1(this.$listProductViewModel, this.$navigationViewModel, this.$state$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NewsScreenKt$NewsScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LisProductState NewsScreen$lambda$2;
        String NewsScreen$lambda$5;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            NewsScreen$lambda$2 = NewsScreenKt.NewsScreen$lambda$2(this.$state$delegate);
            if (NewsScreen$lambda$2.getProductsNews() == null) {
                ListProductViewModel listProductViewModel = this.$listProductViewModel;
                NavigationViewModel navigationViewModel = this.$navigationViewModel;
                NewsScreen$lambda$5 = NewsScreenKt.NewsScreen$lambda$5(this.$user$delegate);
                listProductViewModel.getProductsNews(navigationViewModel, NewsScreen$lambda$5);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
