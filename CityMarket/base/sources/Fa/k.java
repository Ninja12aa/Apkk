package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", l = {113}, m = "attemptPost")
public final class k extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f2261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2262c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, p045cd.b<? super k> bVar) {
        super(bVar);
        this.f2261b = jVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2260a = obj;
        this.f2262c |= Integer.MIN_VALUE;
        return j.d(this.f2261b, null, this);
    }
}
