package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogBatchProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogBatchProcessor", f = "LogBatchProcessor.kt", l = {100, 108, 90}, m = "drainAndExport")
public final class e extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.a f2220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.a f2221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d<Object> f2223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2224f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d<Object> dVar, p045cd.b<? super e> bVar) {
        super(bVar);
        this.f2223e = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2222d = obj;
        this.f2224f |= Integer.MIN_VALUE;
        return this.f2223e.a(this);
    }
}
