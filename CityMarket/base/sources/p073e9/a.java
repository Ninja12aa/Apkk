package p073e9;

import Ce.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ConsistencyManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.common.consistency.impl.ConsistencyManager", f = "ConsistencyManager.kt", l = {100}, m = "getRywDataFromAwaitableCondition")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f26831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p088f9.a f26832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f26833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f26834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f26835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26836f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, b<? super a> bVar) {
        super(bVar);
        this.f26835e = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26834d = obj;
        this.f26836f |= Integer.MIN_VALUE;
        return this.f26835e.b(null, this);
    }
}
