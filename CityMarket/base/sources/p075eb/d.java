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
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {351}, m = "processCollapseKey")
public final class d extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ya.d f26867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f26869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26870d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar, b<? super d> bVar) {
        super(bVar);
        this.f26869c = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26868b = obj;
        this.f26870d |= Integer.MIN_VALUE;
        return this.f26869c.d(null, this);
    }
}
