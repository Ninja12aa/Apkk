package Y7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: Y7.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: InstallationId.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", l = {31, 39}, m = "create", v = 1)
public final class C1297t extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1298u.a f10077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10078d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1297t(C1298u.a aVar, p045cd.b<? super C1297t> bVar) {
        super(bVar);
        this.f10077c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f10076b = obj;
        this.f10078d |= Integer.MIN_VALUE;
        return this.f10077c.a(null, this);
    }
}
