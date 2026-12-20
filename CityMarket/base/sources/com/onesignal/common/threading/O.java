package com.onesignal.common.threading;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: Waiter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/onesignal/common/threading/O;", "TType", "", "<init>", "()V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class O<TType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p348ve.c f25665a = p348ve.k.a(-1, null, null, 6);

    @Nullable
    public final Object a(@NotNull p077ed.c cVar) {
        return this.f25665a.B(cVar);
    }

    public final void b(TType ttype) {
        Object objG = this.f25665a.g(ttype);
        ve.l.b bVar = p348ve.l.f36764b;
        if (objG instanceof ve.l.c) {
            throw new Exception("WaiterWithValue.wait failed", p348ve.l.b(objG));
        }
    }
}
