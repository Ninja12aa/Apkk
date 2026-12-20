package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", l = {136}, m = "post")
public final class o extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f2278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2279c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(j jVar, p045cd.b<? super o> bVar) {
        super(bVar);
        this.f2278b = jVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2277a = obj;
        this.f2279c |= Integer.MIN_VALUE;
        int i10 = j.f2241m;
        return this.f2278b.g(null, this);
    }
}
