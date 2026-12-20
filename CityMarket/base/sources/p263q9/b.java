package p263q9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService", f = "FeatureFlagsBackendService.kt", l = {31}, m = "fetchRemoteFeatureFlags")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f35270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f35272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f35274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35275f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f35274e = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35273d = obj;
        this.f35275f |= Integer.MIN_VALUE;
        return this.f35274e.a(null, this);
    }
}
