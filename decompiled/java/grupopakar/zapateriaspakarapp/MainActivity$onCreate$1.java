package com.grupopakar.zapateriaspakarapp;

import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.MainActivity$onCreate$1", f = "MainActivity.kt", i = {1}, l = {25, 26}, m = "invokeSuspend", n = {"idUser"}, s = {"L$0"})
/* loaded from: classes3.dex */
final class MainActivity$onCreate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MainActivity$onCreate$1(MainActivity mainActivity, Continuation<? super MainActivity$onCreate$1> continuation) {
        super(2, continuation);
        this.this$0 = mainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$onCreate$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((MainActivity$onCreate$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DataStoreManager dataStoreManager;
        DataStoreManager dataStoreManager2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        DataStoreManager dataStoreManager3 = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            dataStoreManager = this.this$0.dataStoreManager;
            if (dataStoreManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataStoreManager");
                dataStoreManager = null;
            }
            this.label = 1;
            obj = FlowKt.first(dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_USUARIO(), ""), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        dataStoreManager2 = this.this$0.dataStoreManager;
        if (dataStoreManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataStoreManager");
        } else {
            dataStoreManager3 = dataStoreManager2;
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.label = 2;
        if (SharedConfiguration_androidKt.subscripeTopicFirebase(dataStoreManager3, this.this$0, str, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
