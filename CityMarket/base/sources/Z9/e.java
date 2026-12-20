package Z9;

import io.flutter.Build;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.backend.impl.InAppBackendService", f = "InAppBackendService.kt", l = {Build.API_LEVELS.API_34, 37}, m = "listInAppMessages")
public final class e extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f10275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f10276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f10277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p057d9.b f10278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f10279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f10280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f10281g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m mVar, p045cd.b<? super e> bVar) {
        super(bVar);
        this.f10281g = mVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10280f = obj;
        this.f10282h |= Integer.MIN_VALUE;
        return this.f10281g.a(null, null, null, null, this);
    }
}
