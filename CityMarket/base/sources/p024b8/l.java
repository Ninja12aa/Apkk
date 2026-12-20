package p024b8;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SessionsSettings.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@e(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", l = {98, 99}, m = "updateSettings", v = 1)
public final class l extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f16343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(k kVar, b<? super l> bVar) {
        super(bVar);
        this.f16343b = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16342a = obj;
        this.f16344c |= Integer.MIN_VALUE;
        return this.f16343b.b(this);
    }
}
