package com.onesignal.inAppMessages.internal;

import com.nimbusds.jose.shaded.ow2asm.Opcodes;
import com.onesignal.inAppMessages.internal.repositories.IInAppRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: InAppMessagesManager.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager$start$1", f = "InAppMessagesManager.kt", i = {}, l = {Opcodes.F2D, Opcodes.D2F, Opcodes.DCMPG}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class InAppMessagesManager$start$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ InAppMessagesManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppMessagesManager$start$1(InAppMessagesManager inAppMessagesManager, Continuation<? super InAppMessagesManager$start$1> continuation) {
        super(1, continuation);
        this.this$0 = inAppMessagesManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new InAppMessagesManager$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((InAppMessagesManager$start$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x006e A[LOOP:0: B:14:0x0068->B:16:0x006e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        IInAppRepository iInAppRepository;
        List list;
        IInAppRepository iInAppRepository2;
        List list2;
        Iterator it;
        Object fetchMessages;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            iInAppRepository = this.this$0._repository;
            this.label = 1;
            if (iInAppRepository.cleanCachedInAppMessages(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                list.addAll((Collection) obj);
                list2 = this.this$0.redisplayedInAppMessages;
                it = list2.iterator();
                while (it.hasNext()) {
                    ((InAppMessage) it.next()).setDisplayedInSession(false);
                }
                this.L$0 = null;
                this.label = 3;
                fetchMessages = this.this$0.fetchMessages(this);
                if (fetchMessages == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        list = this.this$0.redisplayedInAppMessages;
        iInAppRepository2 = this.this$0._repository;
        this.L$0 = list;
        this.label = 2;
        obj = iInAppRepository2.listInAppMessages(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        list.addAll((Collection) obj);
        list2 = this.this$0.redisplayedInAppMessages;
        it = list2.iterator();
        while (it.hasNext()) {
        }
        this.L$0 = null;
        this.label = 3;
        fetchMessages = this.this$0.fetchMessages(this);
        if (fetchMessages == coroutine_suspended) {
        }
        return Unit.INSTANCE;
    }
}
