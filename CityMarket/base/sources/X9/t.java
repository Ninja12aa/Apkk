package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {1049}, m = "fireRESTCallForPageChange")
public final class t extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f9715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9716e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, p045cd.b<? super t> bVar) {
        super(bVar);
        this.f9715d = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9714c = obj;
        this.f9716e |= Integer.MIN_VALUE;
        return u.K(this.f9715d, null, null, this);
    }
}
