package p073e9;

import Ce.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ConsistencyManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.common.consistency.impl.ConsistencyManager", f = "ConsistencyManager.kt", l = {100}, m = "setRywData")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f26837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f26838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p088f9.b f26839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p057d9.b f26840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f26841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f26842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c f26843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f26844h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f26843g = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26842f = obj;
        this.f26844h |= Integer.MIN_VALUE;
        return this.f26843g.a(null, null, null, this);
    }
}
