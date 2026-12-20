package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {608, 634, 637}, m = "messageWasDismissed")
public final class v extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f9798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f9800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9801e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(u uVar, p045cd.b<? super v> bVar) {
        super(bVar);
        this.f9800d = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9799c = obj;
        this.f9801e |= Integer.MIN_VALUE;
        return this.f9800d.Q(null, false, this);
    }
}
