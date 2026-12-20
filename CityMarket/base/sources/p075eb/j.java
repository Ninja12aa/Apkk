package p075eb;

import Ya.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {224, 226}, m = "suppressRestoredNotification")
public final class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f26910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f26911b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f26913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26914e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a aVar, b<? super j> bVar) {
        super(bVar);
        this.f26913d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26912c = obj;
        this.f26914e |= Integer.MIN_VALUE;
        return this.f26913d.g(null, this);
    }
}
