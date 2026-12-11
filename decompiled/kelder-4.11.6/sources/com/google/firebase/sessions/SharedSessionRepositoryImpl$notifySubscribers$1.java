package com.google.firebase.sessions;

import I4.f;

@K4.e(c = "com.google.firebase.sessions.SharedSessionRepositoryImpl", f = "SharedSessionRepository.kt", l = {206}, m = "notifySubscribers")
/* loaded from: classes.dex */
public final class SharedSessionRepositoryImpl$notifySubscribers$1 extends K4.c {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SharedSessionRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedSessionRepositoryImpl$notifySubscribers$1(SharedSessionRepositoryImpl sharedSessionRepositoryImpl, f fVar) {
        super(fVar);
        this.this$0 = sharedSessionRepositoryImpl;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.notifySubscribers(null, null, this);
    }
}
