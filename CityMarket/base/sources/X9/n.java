package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {1130, 359, 361, 386}, m = "fetchMessages")
public final class n extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p057d9.b f9689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ce.d f9692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f9693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u f9694g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9695h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(u uVar, p045cd.b<? super n> bVar) {
        super(bVar);
        this.f9694g = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9693f = obj;
        this.f9695h |= Integer.MIN_VALUE;
        return u.F(this.f9694g, null, this);
    }
}
