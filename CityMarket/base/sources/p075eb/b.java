package p075eb;

import Ya.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {336, 339}, m = "markNotificationAsDismissed")
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f26856a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f26857b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f26859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26860e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, p045cd.b<? super b> bVar) {
        super(bVar);
        this.f26859d = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26858c = obj;
        this.f26860e |= Integer.MIN_VALUE;
        return this.f26859d.b(null, this);
    }
}
