package com.mastercard.gateway.android.sdk;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Authentication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.mastercard.gateway.android.sdk.AuthenticationHandler", f = "Authentication.kt", l = {321}, m = "initiateAuthentication$gateway_android_release")
public final class AuthenticationHandler$initiateAuthentication$1 extends c {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AuthenticationHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationHandler$initiateAuthentication$1(AuthenticationHandler authenticationHandler, b<? super AuthenticationHandler$initiateAuthentication$1> bVar) {
        super(bVar);
        this.this$0 = authenticationHandler;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initiateAuthentication$gateway_android_release(null, null, this);
    }
}
