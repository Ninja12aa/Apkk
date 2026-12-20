package p265qb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ReceiveReceiptProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptProcessor", f = "ReceiveReceiptProcessor.kt", l = {21}, m = "sendReceiveReceipt")
public final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f35407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35408c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, b<? super a> bVar2) {
        super(bVar2);
        this.f35407b = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35406a = obj;
        this.f35408c |= Integer.MIN_VALUE;
        return this.f35407b.a(null, null, null, this);
    }
}
