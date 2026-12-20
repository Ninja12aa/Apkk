package Z9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {101}, m = "getIAMPreviewData")
public final class d extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f10273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(m mVar, p045cd.b<? super d> bVar) {
        super(bVar);
        this.f10273c = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10272b = obj;
        this.f10274d |= Integer.MIN_VALUE;
        return this.f10273c.d(null, null, this);
    }
}
