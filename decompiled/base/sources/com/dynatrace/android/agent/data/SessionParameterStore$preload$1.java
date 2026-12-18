package com.dynatrace.android.agent.data;

import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import com.dynatrace.android.agent.util.Utility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SessionParameterStore.kt */
/* loaded from: classes.dex */
public final class SessionParameterStore$preload$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ SessionParameterStore this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SessionParameterStore$preload$1(SessionParameterStore sessionParameterStore, Continuation continuation) {
        super(2, continuation);
        this.this$0 = sessionParameterStore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SessionParameterStore$preload$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SessionParameterStore$preload$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DataStore dataStore;
        Preferences.Key key;
        Preferences.Key key2;
        Integer num;
        Long l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            dataStore = this.this$0.dataStore;
            Flow m514catch = FlowKt.m514catch(dataStore.getData(), new SessionParameterStore$preload$1$sessionParameters$1(null));
            this.label = 1;
            obj = FlowKt.first(m514catch, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Preferences preferences = (Preferences) obj;
        SessionParameterStore sessionParameterStore = this.this$0;
        key = SessionParameterStore.KEY_SESSION_ID;
        Integer num2 = (Integer) preferences.get(key);
        sessionParameterStore.sessionId = Boxing.boxInt(num2 != null ? this.this$0.sanitizeSessionId(num2.intValue()) : 0);
        SessionParameterStore sessionParameterStore2 = this.this$0;
        key2 = SessionParameterStore.KEY_VISITOR_ID;
        Long l2 = (Long) preferences.get(key2);
        if (l2 == null) {
            l2 = Boxing.boxLong(0L);
        }
        sessionParameterStore2.visitorId = l2;
        StringBuilder sb = new StringBuilder();
        sb.append("preloading completed: sessionId: ");
        num = this.this$0.sessionId;
        sb.append(num);
        sb.append(", visitorId: ");
        l = this.this$0.visitorId;
        sb.append(l);
        Utility.devLog("dtxSessionParameter", sb.toString());
        return Unit.INSTANCE;
    }
}
