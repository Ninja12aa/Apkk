package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {1086}, m = "fireRESTCallForClick")
public final class s extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f9707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f9710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(u uVar, p045cd.b<? super s> bVar) {
        super(bVar);
        this.f9710e = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9709d = obj;
        this.f9711f |= Integer.MIN_VALUE;
        return u.J(this.f9710e, null, null, this);
    }
}
