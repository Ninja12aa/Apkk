package Z9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {165}, m = "sendIAMPageImpression")
public final class k extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f10301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10302d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, p045cd.b<? super k> bVar) {
        super(bVar);
        this.f10301c = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10300b = obj;
        this.f10302d |= Integer.MIN_VALUE;
        return this.f10301c.b(null, null, null, null, null, this);
    }
}
