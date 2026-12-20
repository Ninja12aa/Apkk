package p024b8;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SettingsCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.google.firebase.sessions.settings.SettingsCacheImpl", f = "SettingsCache.kt", l = {98}, m = "updateConfigs", v = 1)
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f16357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16358c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(o oVar, b<? super p> bVar) {
        super(bVar);
        this.f16357b = oVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16356a = obj;
        this.f16358c |= Integer.MIN_VALUE;
        return this.f16357b.c(null, this);
    }
}
