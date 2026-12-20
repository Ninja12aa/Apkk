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
@e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorAbstractGoogle", f = "PushRegistratorAbstractGoogle.kt", l = {87, 89}, m = "internalRegisterForPush")
public final class p extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f35926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f35928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35929d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(n nVar, b<? super p> bVar) {
        super(bVar);
        this.f35928c = nVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35927b = obj;
        this.f35929d |= Integer.MIN_VALUE;
        int i10 = n.f35917d;
        return this.f35928c.e(null, this);
    }
}
