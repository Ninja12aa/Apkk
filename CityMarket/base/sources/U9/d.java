package U9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagsClient.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.features.FeatureFlagsClient", f = "FeatureFlagsClient.kt", l = {42}, m = "fetchRemoteFeatureFlags")
public final class d extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f8348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f8349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8350c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, p045cd.b<? super d> bVar) {
        super(bVar);
        this.f8349b = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8348a = obj;
        this.f8350c |= Integer.MIN_VALUE;
        return this.f8349b.a(null, null, null, this);
    }
}
