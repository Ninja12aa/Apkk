package com.onesignal.inAppMessages.internal.prompt.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageLocationPrompt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/onesignal/inAppMessages/internal/prompt/impl/a;", "Lcom/onesignal/inAppMessages/internal/prompt/impl/InAppMessagePrompt;", "Lra/a;", "_locationManager", "<init>", "(Lra/a;)V", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a extends InAppMessagePrompt {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p280ra.a f25905b;

    public a(@NotNull p280ra.a _locationManager) {
        Intrinsics.checkNotNullParameter(_locationManager, "_locationManager");
        this.f25905b = _locationManager;
    }

    @Override // com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt
    @NotNull
    public final String a() {
        return "location";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.inAppMessages.internal.prompt.impl.InAppMessagePrompt
    @Nullable
    public final Enum b(@NotNull c cVar) {
        p169ka.a aVar;
        if (cVar instanceof p169ka.a) {
            aVar = (p169ka.a) cVar;
            int i10 = aVar.f31084c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f31084c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new p169ka.a(this, cVar);
            }
        } else {
            aVar = new p169ka.a(this, cVar);
        }
        Object objA = aVar.f31082a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f31084c;
        if (i11 == 0) {
            q.b(objA);
            aVar.f31084c = 1;
            objA = this.f25905b.a(aVar);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objA);
        }
        boolean zBooleanValue = ((Boolean) objA).booleanValue();
        if (zBooleanValue) {
            return InAppMessagePrompt.PromptActionResult.PERMISSION_GRANTED;
        }
        if (zBooleanValue) {
            throw new NoWhenBranchMatchedException();
        }
        return InAppMessagePrompt.PromptActionResult.PERMISSION_DENIED;
    }
}
