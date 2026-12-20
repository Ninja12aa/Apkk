package com.onesignal.common.threading;

import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: LazyDispatcherPools.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class s extends Lambda implements Function0<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.l<Object> f25734a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(kotlin.l<Object> lVar) {
        super(0);
        this.f25734a = lVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f25734a.getValue();
    }
}
