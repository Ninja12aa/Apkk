package com.onesignal.common.threading;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: ThreadUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
public final /* synthetic */ class I extends C2986p implements Function1<Function1<? super p045cd.b<? super Unit>, ? extends Object>, InterfaceC3301r0> {
    public I(Object obj) {
        super(1, obj, z.class, "launchOnDefault", "launchOnDefault(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", 0);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final InterfaceC3301r0 invoke(Function1<? super p045cd.b<? super Unit>, ? extends Object> function1) {
        Function1<? super p045cd.b<? super Unit>, ? extends Object> p10 = function1;
        Intrinsics.checkNotNullParameter(p10, "p0");
        ((z) this.receiver).getClass();
        return z.b(p10);
    }
}
