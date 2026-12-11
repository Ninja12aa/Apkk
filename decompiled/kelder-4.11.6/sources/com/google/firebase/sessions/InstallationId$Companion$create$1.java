package com.google.firebase.sessions;

import I4.f;
import com.google.firebase.sessions.InstallationId;
import io.flutter.Build;

@K4.e(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", l = {Build.API_LEVELS.API_31, 39}, m = "create")
/* loaded from: classes.dex */
public final class InstallationId$Companion$create$1 extends K4.c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ InstallationId.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstallationId$Companion$create$1(InstallationId.Companion companion, f fVar) {
        super(fVar);
        this.this$0 = companion;
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.create(null, this);
    }
}
