package p297sb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: PushRegistratorHMS.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.registration.impl.PushRegistratorHMS", f = "PushRegistratorHMS.kt", l = {76}, m = "getHMSTokenTask")
public final class B extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f35876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A f35878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(A a10, b<? super B> bVar) {
        super(bVar);
        this.f35878c = a10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35877b = obj;
        this.f35879d |= Integer.MIN_VALUE;
        int i10 = A.f35869d;
        return this.f35878c.c(null, this);
    }
}
