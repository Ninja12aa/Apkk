package com.onesignal.core.internal.preferences.impl;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PreferencesService.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.onesignal.core.internal.preferences.impl.PreferencesService$doWorkAsync$1", f = "PreferencesService.kt", i = {0, 1}, l = {232, 236}, m = "invokeSuspend", n = {"lastSyncTime", "lastSyncTime"}, s = {"J$0", "J$0"})
/* loaded from: classes4.dex */
final class PreferencesService$doWorkAsync$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    long J$0;
    int label;
    final /* synthetic */ PreferencesService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesService$doWorkAsync$1(PreferencesService preferencesService, Continuation<? super PreferencesService$doWorkAsync$1> continuation) {
        super(1, continuation);
        this.this$0 = preferencesService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PreferencesService$doWorkAsync$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((PreferencesService$doWorkAsync$1) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0128, code lost:
    
        if (kotlinx.coroutines.DelayKt.delay(r5, r12) == r0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012e, code lost:
    
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0140, code lost:
    
        if (r13.waitForWake(r12) == r0) goto L68;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0140 -> B:8:0x0039). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.preferences.impl.PreferencesService$doWorkAsync$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
