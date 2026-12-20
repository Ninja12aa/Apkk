package p075eb;

import Ya.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: NotificationGenerationProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.generation.impl.NotificationGenerationProcessor", f = "NotificationGenerationProcessor.kt", l = {262, 266, 270}, m = "postProcessNotification")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f26861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f26862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f26864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f26865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(a aVar, b<? super c> bVar) {
        super(bVar);
        this.f26865e = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f26864d = obj;
        this.f26866f |= Integer.MIN_VALUE;
        return this.f26865e.c(null, false, false, this);
    }
}
