package com.easytrip.user.core.datasource.removeDevice;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RemoveDeviceDatasource.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.easytrip.user.core.datasource.removeDevice.RemoveDeviceDatasource", f = "RemoveDeviceDatasource.kt", i = {}, l = {21, 28}, m = "removeDevice", n = {}, s = {})
/* loaded from: classes3.dex */
public final class RemoveDeviceDatasource$removeDevice$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RemoveDeviceDatasource this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoveDeviceDatasource$removeDevice$1(RemoveDeviceDatasource removeDeviceDatasource, Continuation<? super RemoveDeviceDatasource$removeDevice$1> continuation) {
        super(continuation);
        this.this$0 = removeDeviceDatasource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.removeDevice(null, this);
    }
}
