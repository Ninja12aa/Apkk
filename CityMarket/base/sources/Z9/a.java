package Z9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {248, 259, 275}, m = "attemptFetchWithRetries")
public final class a extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p057d9.b f10255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f10256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f10258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f10260h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f10261i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10262j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(m mVar, p045cd.b<? super a> bVar) {
        super(bVar);
        this.f10261i = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10260h = obj;
        this.f10262j |= Integer.MIN_VALUE;
        return this.f10261i.h(null, null, null, null, this);
    }
}
