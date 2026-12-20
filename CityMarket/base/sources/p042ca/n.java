package p042ca;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppMessageView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView", f = "InAppMessageView.kt", l = {531, 542}, m = "startDismissTimerIfNeeded")
public final class n extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.onesignal.inAppMessages.internal.display.impl.c f16615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.onesignal.inAppMessages.internal.display.impl.c f16617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16618d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(com.onesignal.inAppMessages.internal.display.impl.c cVar, b<? super n> bVar) {
        super(bVar);
        this.f16617c = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16616b = obj;
        this.f16618d |= Integer.MIN_VALUE;
        return com.onesignal.inAppMessages.internal.display.impl.c.a(this.f16617c, this);
    }
}
