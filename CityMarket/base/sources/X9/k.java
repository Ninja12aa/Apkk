package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {545, 1130, 575, 582, 586}, m = "attemptToShowInAppMessage")
public final class k extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f9672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.a f9673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f9674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f9675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9676f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(u uVar, p045cd.b<? super k> bVar) {
        super(bVar);
        this.f9675e = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9674d = obj;
        this.f9676f |= Integer.MIN_VALUE;
        return this.f9675e.M(this);
    }
}
