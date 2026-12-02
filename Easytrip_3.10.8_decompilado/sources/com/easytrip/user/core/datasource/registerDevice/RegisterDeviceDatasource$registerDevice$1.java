package com.easytrip.user.core.datasource.registerDevice;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RegisterDeviceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.registerDevice.RegisterDeviceDatasource", f = "RegisterDeviceDatasource.kt", i = {}, l = {20, 27}, m = "registerDevice", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RegisterDeviceDatasource$registerDevice$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RegisterDeviceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegisterDeviceDatasource$registerDevice$1(RegisterDeviceDatasource registerDeviceDatasource, Continuation<? super RegisterDeviceDatasource$registerDevice$1> continuation) {
        super(continuation);
        this.this$0 = registerDeviceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.registerDevice(null, this);
    }
}
