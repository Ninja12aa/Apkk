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
@e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorAbstractGoogle", f = "PushRegistratorAbstractGoogle.kt", l = {132}, m = "attemptRegistration")
public final class o extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f35921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f35924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35925e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(n nVar, b<? super o> bVar) {
        super(bVar);
        this.f35924d = nVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35923c = obj;
        this.f35925e |= Integer.MIN_VALUE;
        int i10 = n.f35917d;
        return this.f35924d.c(0, this, null);
    }
}
