package p329ub;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationRestoreProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.restoration.impl.NotificationRestoreProcessor", f = "NotificationRestoreProcessor.kt", l = {77}, m = "processNotification")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f36571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36572d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, b<? super c> bVar) {
        super(bVar);
        this.f36571c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36570b = obj;
        this.f36572d |= Integer.MIN_VALUE;
        return this.f36571c.a(null, null, 0, this);
    }
}
