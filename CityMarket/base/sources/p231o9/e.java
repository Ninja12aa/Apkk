package p231o9;

import com.onesignal.core.internal.application.impl.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ApplicationService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.application.impl.ApplicationService", f = "ApplicationService.kt", l = {400, 431, 458}, m = "waitUntilSystemConditionsAvailable")
public final class e extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f33976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f33977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f33979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f33980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33981f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(a aVar, b<? super e> bVar) {
        super(bVar);
        this.f33980e = aVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f33979d = obj;
        this.f33981f |= Integer.MIN_VALUE;
        return this.f33980e.k(this);
    }
}
