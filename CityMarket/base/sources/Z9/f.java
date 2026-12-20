package Z9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {54, 58, 59}, m = "listInAppMessagesIv")
public final class f extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p057d9.b f10284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f10285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f10286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f10287e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10288f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f10289g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10290h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(m mVar, p045cd.b<? super f> bVar) {
        super(bVar);
        this.f10289g = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10288f = obj;
        this.f10290h |= Integer.MIN_VALUE;
        return this.f10289g.e(null, null, null, null, null, null, null, this);
    }
}
