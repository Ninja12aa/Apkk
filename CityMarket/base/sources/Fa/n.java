package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", l = {175, 79}, m = "getResourceAttributes")
public final class n extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ce.a f2273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f2275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2276e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(j jVar, p045cd.b<? super n> bVar) {
        super(bVar);
        this.f2275d = jVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2274c = obj;
        this.f2276e |= Integer.MIN_VALUE;
        int i10 = j.f2241m;
        return this.f2275d.f(this);
    }
}
