package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {1130, 540}, m = "queueMessageForDisplay")
public final class y extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f9809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.d f9810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f9812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(u uVar, p045cd.b<? super y> bVar) {
        super(bVar);
        this.f9812e = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9811d = obj;
        this.f9813f |= Integer.MIN_VALUE;
        return this.f9812e.S(null, this);
    }
}
