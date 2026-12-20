package p263q9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ParamsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.backend.impl.ParamsBackendService", f = "ParamsBackendService.kt", l = {37}, m = "fetchParams")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f35280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f35282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n nVar, b<? super e> bVar) {
        super(bVar);
        this.f35282c = nVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35281b = obj;
        this.f35283d |= Integer.MIN_VALUE;
        return this.f35282c.a(null, null, this);
    }
}
