package X9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessagesManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.inAppMessages.internal.InAppMessagesManager", f = "InAppMessagesManager.kt", l = {675}, m = "persistInAppMessage")
public final class x extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u f9803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1277a f9804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f9806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(u uVar, p045cd.b<? super x> bVar) {
        super(bVar);
        this.f9806d = uVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9805c = obj;
        this.f9807e |= Integer.MIN_VALUE;
        return this.f9806d.R(null, this);
    }
}
