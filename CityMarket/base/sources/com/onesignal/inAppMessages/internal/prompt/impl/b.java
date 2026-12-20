package com.onesignal.inAppMessages.internal.prompt.impl;

import Ha.i;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessagePushPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/inAppMessages/internal/prompt/impl/b;", "Lcom/onesignal/inAppMessages/internal/prompt/impl/InAppMessagePrompt;", "LHa/i;", "_notificationsManager", "<init>", "(LHa/i;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b extends InAppMessagePrompt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i f25906b;

    public b(@NotNull i _notificationsManager) {
        Intrinsics.checkNotNullParameter(_notificationsManager, "_notificationsManager");
        this.f25906b = _notificationsManager;
    }

    @Override // com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt
    @NotNull
    public final String a() {
        return "push";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt
    @Nullable
    public final Enum b(@NotNull c cVar) {
        p169ka.c cVar2;
        if (cVar instanceof p169ka.c) {
            cVar2 = (p169ka.c) cVar;
            int i10 = cVar2.f31089c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f31089c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new p169ka.c(this, cVar);
            }
        } else {
            cVar2 = new p169ka.c(this, cVar);
        }
        Object objK = cVar2.f31087a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f31089c;
        if (i11 == 0) {
            q.b(objK);
            cVar2.f31089c = 1;
            objK = this.f25906b.k(true, cVar2);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objK);
        }
        return ((Boolean) objK).booleanValue() ? InAppMessagePrompt.PromptActionResult.PERMISSION_GRANTED : InAppMessagePrompt.PromptActionResult.PERMISSION_DENIED;
    }
}
