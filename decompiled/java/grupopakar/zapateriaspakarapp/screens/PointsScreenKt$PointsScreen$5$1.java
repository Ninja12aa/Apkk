package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.foundation.lazy.LazyListItemInfo;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.PointsHistoryDTO;
import com.grupopakar.zapateriaspakarapp.models.UserModel;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserViewModel;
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

/* compiled from: PointsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$5$1", f = "PointsScreen.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PointsScreenKt$PointsScreen$5$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ LazyListState $listState;
    final /* synthetic */ State<UserState> $state$delegate;
    final /* synthetic */ UserViewModel $userViewModel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PointsScreenKt$PointsScreen$5$1(LazyListState lazyListState, UserViewModel userViewModel, State<UserState> state, Continuation<? super PointsScreenKt$PointsScreen$5$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$userViewModel = userViewModel;
        this.$state$delegate = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PointsScreenKt$PointsScreen$5$1(this.$listState, this.$userViewModel, this.$state$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PointsScreenKt$PointsScreen$5$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LazyListState lazyListState = this.$listState;
            Flow snapshotFlow = SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$5$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Integer invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = PointsScreenKt$PointsScreen$5$1.invokeSuspend$lambda$0(LazyListState.this);
                    return invokeSuspend$lambda$0;
                }
            });
            final UserViewModel userViewModel = this.$userViewModel;
            final State<UserState> state = this.$state$delegate;
            this.label = 1;
            if (snapshotFlow.collect(new FlowCollector() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$5$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Integer) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(Integer num, Continuation<? super Unit> continuation) {
                    UserState PointsScreen$lambda$2;
                    UserState PointsScreen$lambda$22;
                    UserState PointsScreen$lambda$23;
                    PointsScreen$lambda$2 = PointsScreenKt.PointsScreen$lambda$2(state);
                    List<PointsHistoryDTO> historyPoints = PointsScreen$lambda$2.getHistoryPoints();
                    int size = historyPoints != null ? historyPoints.size() : 0;
                    PointsScreen$lambda$22 = PointsScreenKt.PointsScreen$lambda$2(state);
                    boolean z = PointsScreen$lambda$22.getLoyaltyStatus() instanceof LoyaltyStatus.Success;
                    if (num != null && num.intValue() >= size - 1) {
                        PointsScreen$lambda$23 = PointsScreenKt.PointsScreen$lambda$2(state);
                        if (!PointsScreen$lambda$23.getNoMoreResults() && z) {
                            UserViewModel.getHistoryPoints$default(UserViewModel.this, UserModel.INSTANCE.getIdUser(), false, 2, null);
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
