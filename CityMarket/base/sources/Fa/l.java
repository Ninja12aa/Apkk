package Fa;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl", f = "LogTelemetryRemoteImpl.kt", l = {104, 105}, m = "exportBatch")
public final class l extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f2263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f2264b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ga.d f2265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2266d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f2267e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(j jVar, p045cd.b<? super l> bVar) {
        super(bVar);
        this.f2267e = jVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2266d = obj;
        this.f2268f |= Integer.MIN_VALUE;
        return j.e(this.f2267e, null, this);
    }
}
