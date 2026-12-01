package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.grupopakar.zapateriaspakarapp.dto.LoyaltyClientDTO;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.viewmodel.LoyaltyStatus;
import com.grupopakar.zapateriaspakarapp.viewmodel.UserState;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PointsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$6$1", f = "PointsScreen.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PointsScreenKt$PointsScreen$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ State<UserState> $state$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PointsScreenKt$PointsScreen$6$1(State<UserState> state, DataStoreManager dataStoreManager, Continuation<? super PointsScreenKt$PointsScreen$6$1> continuation) {
        super(2, continuation);
        this.$state$delegate = state;
        this.$dataUser = dataStoreManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PointsScreenKt$PointsScreen$6$1(this.$state$delegate, this.$dataUser, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PointsScreenKt$PointsScreen$6$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            System.out.println((Object) "***************** se guardo el telefono1 ");
            final State<UserState> state = this.$state$delegate;
            Flow distinctUntilChanged = FlowKt.distinctUntilChanged(SnapshotStateKt.snapshotFlow(new Function0() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$6$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = PointsScreenKt$PointsScreen$6$1.invokeSuspend$lambda$0(State.this);
                    return invokeSuspend$lambda$0;
                }
            }));
            final DataStoreManager dataStoreManager = this.$dataUser;
            this.label = 1;
            if (distinctUntilChanged.collect(new FlowCollector() { // from class: com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$6$1.2
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((String) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(String str, Continuation<? super Unit> continuation) {
                    if (str != null) {
                        Object savePhone = DataStoreManager.this.savePhone(str, continuation);
                        return savePhone == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? savePhone : Unit.INSTANCE;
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
        System.out.println((Object) "***************** se guardo el telefono 2");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invokeSuspend$lambda$0(State state) {
        UserState PointsScreen$lambda$2;
        LoyaltyClientDTO data;
        PointsScreen$lambda$2 = PointsScreenKt.PointsScreen$lambda$2(state);
        LoyaltyStatus loyaltyStatus = PointsScreen$lambda$2.getLoyaltyStatus();
        LoyaltyStatus.Success success = loyaltyStatus instanceof LoyaltyStatus.Success ? (LoyaltyStatus.Success) loyaltyStatus : null;
        if (success == null || (data = success.getData()) == null) {
            return null;
        }
        return data.getTelefono();
    }
}
