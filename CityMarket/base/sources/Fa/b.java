package Fa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function1;
import p316te.M;

/* JADX INFO: compiled from: LogExportRetry.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.ExportRetrier", f = "LogExportRetry.kt", l = {115, 132}, m = "execute")
public final class b extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f2194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f2195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function1 f2196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f2198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f2199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f2200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f2201h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2202i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f2201h = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2200g = obj;
        this.f2202i |= Integer.MIN_VALUE;
        return this.f2201h.a(null, null, this);
    }
}
