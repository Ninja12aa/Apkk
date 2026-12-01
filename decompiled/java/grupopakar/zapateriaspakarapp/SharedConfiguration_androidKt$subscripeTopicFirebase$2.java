package com.grupopakar.zapateriaspakarapp;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.grupopakar.zapateriaspakarapp.enums.OriginToken;
import com.grupopakar.zapateriaspakarapp.utils.DataStoreManager;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SharedConfiguration.android.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$subscripeTopicFirebase$2", f = "SharedConfiguration.android.kt", i = {0, 1, 1, 2, 2}, l = {210, 212, 232}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$coroutineScope", "idOrigin", "$this$coroutineScope", "idOrigin"}, s = {"L$0", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes3.dex */
final class SharedConfiguration_androidKt$subscripeTopicFirebase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DataStoreManager $dataStoreManager;
    final /* synthetic */ String $idUser;
    final /* synthetic */ String $tokenFireBaseGuardado;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SharedConfiguration_androidKt$subscripeTopicFirebase$2(DataStoreManager dataStoreManager, String str, String str2, Continuation<? super SharedConfiguration_androidKt$subscripeTopicFirebase$2> continuation) {
        super(2, continuation);
        this.$dataStoreManager = dataStoreManager;
        this.$tokenFireBaseGuardado = str;
        this.$idUser = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SharedConfiguration_androidKt$subscripeTopicFirebase$2 sharedConfiguration_androidKt$subscripeTopicFirebase$2 = new SharedConfiguration_androidKt$subscripeTopicFirebase$2(this.$dataStoreManager, this.$tokenFireBaseGuardado, this.$idUser, continuation);
        sharedConfiguration_androidKt$subscripeTopicFirebase$2.L$0 = obj;
        return sharedConfiguration_androidKt$subscripeTopicFirebase$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SharedConfiguration_androidKt$subscripeTopicFirebase$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00bd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object first;
        int intValue;
        Object first2;
        final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            first = FlowKt.first(this.$dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getID_ORIGEN(), Boxing.boxInt(0)), this);
            if (first == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                intValue = this.I$0;
                ResultKt.throwOnFailure(obj);
                first2 = obj;
                if (((String) first2).length() == 0) {
                    Task<Void> subscribeToTopic = FirebaseMessaging.getInstance().subscribeToTopic(Strings.topic_general);
                    final DataStoreManager dataStoreManager = this.$dataStoreManager;
                    subscribeToTopic.addOnCompleteListener(new OnCompleteListener() { // from class: com.grupopakar.zapateriaspakarapp.SharedConfiguration_androidKt$subscripeTopicFirebase$2$$ExternalSyntheticLambda0
                        @Override // com.google.android.gms.tasks.OnCompleteListener
                        public final void onComplete(Task task) {
                            SharedConfiguration_androidKt$subscripeTopicFirebase$2.invokeSuspend$lambda$0(CoroutineScope.this, dataStoreManager, task);
                        }
                    });
                }
                if (this.$idUser.length() <= 0) {
                    FirebaseMessaging.getInstance().unsubscribeFromTopic(Strings.topic_invitado);
                    FirebaseMessaging.getInstance().subscribeToTopic(Strings.topic_clientes);
                } else {
                    FirebaseMessaging.getInstance().unsubscribeFromTopic(Strings.topic_clientes);
                    FirebaseMessaging.getInstance().subscribeToTopic(Strings.topic_invitado);
                }
                if (intValue == 0) {
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.I$0 = intValue;
                    this.label = 3;
                    if (DataStoreManager.setDataStore$default(this.$dataStoreManager, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boxing.boxInt(OriginToken.ANDROID.getIdToken()), this, 8388607, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            first = obj;
        }
        intValue = ((Number) first).intValue();
        if (this.$tokenFireBaseGuardado.length() > 0) {
            this.L$0 = coroutineScope;
            this.I$0 = intValue;
            this.label = 2;
            first2 = FlowKt.first(this.$dataStoreManager.getDataUser(DataStoreManager.INSTANCE.getGENERAL_TOPIC(), ""), this);
            if (first2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (((String) first2).length() == 0) {
            }
            if (this.$idUser.length() <= 0) {
            }
        }
        if (intValue == 0) {
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(CoroutineScope coroutineScope, DataStoreManager dataStoreManager, Task task) {
        if (task.isSuccessful()) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SharedConfiguration_androidKt$subscripeTopicFirebase$2$1$1(dataStoreManager, null), 3, null);
        }
    }
}
