package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.ProductDTO;
import com.grupopakar.zapateriaspakarapp.utils.Util;
import com.grupopakar.zapateriaspakarapp.viewmodel.LisProductState;
import com.grupopakar.zapateriaspakarapp.viewmodel.ListProductViewModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.NavigationViewModel;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: SearchScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$SearchScreen$2$1", f = "SearchScreen.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class SearchScreenKt$SearchScreen$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ListProductViewModel $listProductViewModel;
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ NavigationViewModel $navigationViewModel;
    final /* synthetic */ State<LisProductState> $state$delegate;
    final /* synthetic */ MutableState<String> $user$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchScreenKt$SearchScreen$2$1(LazyListState lazyListState, ListProductViewModel listProductViewModel, NavigationViewModel navigationViewModel, State<LisProductState> state, MutableState<String> mutableState, Continuation<? super SearchScreenKt$SearchScreen$2$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$listProductViewModel = listProductViewModel;
        this.$navigationViewModel = navigationViewModel;
        this.$state$delegate = state;
        this.$user$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchScreenKt$SearchScreen$2$1(this.$listState, this.$listProductViewModel, this.$navigationViewModel, this.$state$delegate, this.$user$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SearchScreenKt$SearchScreen$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$listState;
            Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$SearchScreen$2$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Integer invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = SearchScreenKt$SearchScreen$2$1.invokeSuspend$lambda$0(LazyListState.this);
                    return invokeSuspend$lambda$0;
                }
            });
            final ListProductViewModel listProductViewModel = this.$listProductViewModel;
            final NavigationViewModel navigationViewModel = this.$navigationViewModel;
            final State<LisProductState> state = this.$state$delegate;
            final MutableState<String> mutableState = this.$user$delegate;
            this.label = 1;
            if (snapshotFlow.collect(new FlowCollector() { // from class: com.grupopakar.zapateriaspakarapp.screens.SearchScreenKt$SearchScreen$2$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                    LisProductState SearchScreen$lambda$2;
                    LisProductState SearchScreen$lambda$22;
                    LisProductState SearchScreen$lambda$23;
                    String SearchScreen$lambda$5;
                    LisProductState SearchScreen$lambda$24;
                    LisProductState SearchScreen$lambda$25;
                    SearchScreen$lambda$2 = SearchScreenKt.SearchScreen$lambda$2(state);
                    List<ProductDTO> productsSearch = SearchScreen$lambda$2.getProductsSearch();
                    int size = productsSearch != null ? productsSearch.size() : 0;
                    if (num != null && num.intValue() >= size - 1) {
                        SearchScreen$lambda$22 = SearchScreenKt.SearchScreen$lambda$2(state);
                        if (!SearchScreen$lambda$22.getProgressBar()) {
                            SearchScreen$lambda$23 = SearchScreenKt.SearchScreen$lambda$2(state);
                            if (!SearchScreen$lambda$23.getNoMoreResults()) {
                                ListProductViewModel listProductViewModel2 = ListProductViewModel.this;
                                NavigationViewModel navigationViewModel2 = navigationViewModel;
                                SearchScreen$lambda$5 = SearchScreenKt.SearchScreen$lambda$5(mutableState);
                                SearchScreen$lambda$24 = SearchScreenKt.SearchScreen$lambda$2(state);
                                String lastSearchQuery = SearchScreen$lambda$24.getLastSearchQuery();
                                Util util = Util.INSTANCE;
                                SearchScreen$lambda$25 = SearchScreenKt.SearchScreen$lambda$2(state);
                                ListProductViewModel.getProductsSearch$default(listProductViewModel2, navigationViewModel2, SearchScreen$lambda$5, lastSearchQuery, util.formatQuerySearch(SearchScreen$lambda$25.getLastSearchQuery()), false, 16, null);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer invokeSuspend$lambda$0(LazyListState lazyListState) {
        LazyListItemInfo lazyListItemInfo = (LazyListItemInfo) CollectionsKt.lastOrNull((List) lazyListState.getLayoutInfo().getVisibleItemsInfo());
        if (lazyListItemInfo != null) {
            return Integer.valueOf(lazyListItemInfo.getIndex());
        }
        return null;
    }
}
