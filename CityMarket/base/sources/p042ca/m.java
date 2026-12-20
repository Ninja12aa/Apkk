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
@e(c = "com.onesignal.inAppMessages.internal.display.impl.InAppMessageView", f = "InAppMessageView.kt", l = {240}, m = "showInAppMessageView")
public final class m extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.onesignal.inAppMessages.internal.display.impl.c f16611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f16612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.onesignal.inAppMessages.internal.display.impl.c f16613c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16614d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(com.onesignal.inAppMessages.internal.display.impl.c cVar, b<? super m> bVar) {
        super(bVar);
        this.f16613c = cVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16612b = obj;
        this.f16614d |= Integer.MIN_VALUE;
        int i10 = com.onesignal.inAppMessages.internal.display.impl.c.f25861w;
        return this.f16613c.k(null, this);
    }
}
