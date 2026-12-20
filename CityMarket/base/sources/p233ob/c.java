package p233ob;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: PushTokenManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.pushtoken.PushTokenManager", f = "PushTokenManager.kt", l = {31}, m = "retrievePushToken")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f33994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f33996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33997d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, b<? super c> bVar2) {
        super(bVar2);
        this.f33996c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33995b = obj;
        this.f33997d |= Integer.MIN_VALUE;
        return this.f33996c.a(this);
    }
}
