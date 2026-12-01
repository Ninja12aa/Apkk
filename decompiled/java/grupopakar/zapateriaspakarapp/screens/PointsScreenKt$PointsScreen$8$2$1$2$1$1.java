package com.grupopakar.zapateriaspakarapp.screens;

import androidx.compose.runtime.MutableState;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PointsScreen.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.screens.PointsScreenKt$PointsScreen$8$2$1$2$1$1", f = "PointsScreen.kt", i = {}, l = {241}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
final class PointsScreenKt$PointsScreen$8$2$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataUser;
    final /* synthetic */ MutableState<String> $phone$delegate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PointsScreenKt$PointsScreen$8$2$1$2$1$1(DataStoreManager dataStoreManager, MutableState<String> mutableState, Continuation<? super PointsScreenKt$PointsScreen$8$2$1$2$1$1> continuation) {
        super(2, continuation);
        this.$dataUser = dataStoreManager;
        this.$phone$delegate = mutableState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PointsScreenKt$PointsScreen$8$2$1$2$1$1(this.$dataUser, this.$phone$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PointsScreenKt$PointsScreen$8$2$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String PointsScreen$lambda$4;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataStoreManager dataStoreManager = this.$dataUser;
            PointsScreen$lambda$4 = PointsScreenKt.PointsScreen$lambda$4(this.$phone$delegate);
            this.label = 1;
            if (dataStoreManager.savePhone(PointsScreen$lambda$4, this) == coroutine_suspended) {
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
