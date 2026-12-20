package p297sb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: PushRegistratorAbstractGoogle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorAbstractGoogle", f = "PushRegistratorAbstractGoogle.kt", l = {111, 116}, m = "registerInBackground")
public final class q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f35930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f35934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35935f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n nVar, b<? super q> bVar) {
        super(bVar);
        this.f35934e = nVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35933d = obj;
        this.f35935f |= Integer.MIN_VALUE;
        int i10 = n.f35917d;
        return this.f35934e.f(null, this);
    }
}
