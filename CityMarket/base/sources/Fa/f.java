package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogBatchProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogBatchProcessor", f = "LogBatchProcessor.kt", l = {100}, m = "enqueue")
public final class f extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f2225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ga.a f2226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.d f2227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d<Object> f2229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2230f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d<Object> dVar, p045cd.b<? super f> bVar) {
        super(bVar);
        this.f2229e = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2228d = obj;
        this.f2230f |= Integer.MIN_VALUE;
        return this.f2229e.b(null, this);
    }
}
