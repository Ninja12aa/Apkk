package Ib;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: LoginHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.LoginHelper", f = "LoginHelper.kt", l = {105}, m = "enqueueLogin$com_onesignal_core")
public final class e extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d.a f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f3162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, p045cd.b<? super e> bVar) {
        super(bVar);
        this.f3162c = dVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f3161b = obj;
        this.f3163d |= Integer.MIN_VALUE;
        return this.f3162c.a(null, null, this);
    }
}
