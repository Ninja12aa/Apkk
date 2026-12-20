package p327u9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService", f = "FeatureFlagsRefreshService.kt", l = {152}, m = "fetchAndApply")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f36551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f36553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, b<? super c> bVar2) {
        super(bVar2);
        this.f36553c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36552b = obj;
        this.f36554d |= Integer.MIN_VALUE;
        return b.b(this.f36553c, null, this);
    }
}
