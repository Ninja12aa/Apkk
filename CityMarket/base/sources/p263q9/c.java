package p263q9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.core.internal.backend.impl.FeatureFlagsHttpAdapter", f = "FeatureFlagsBackendService.kt", l = {90}, m = "get")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f35277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35278c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, b<? super c> bVar) {
        super(bVar);
        this.f35277b = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35276a = obj;
        this.f35278c |= Integer.MIN_VALUE;
        return this.f35277b.a(null, this);
    }
}
