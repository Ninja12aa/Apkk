package Z9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {132}, m = "sendIAMClick")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10292b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f10293c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10294d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f10293c = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10292b = obj;
        this.f10294d |= Integer.MIN_VALUE;
        return this.f10293c.c(null, null, null, null, null, false, this);
    }
}
