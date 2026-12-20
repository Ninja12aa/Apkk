package p075eb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {311}, m = "saveNotification")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f26907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f26908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26909c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(a aVar, b<? super i> bVar) {
        super(bVar);
        this.f26908b = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26907a = obj;
        this.f26909c |= Integer.MIN_VALUE;
        return this.f26908b.f(null, false, this);
    }
}
