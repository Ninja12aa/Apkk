package p264qa;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OneSignalImp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.internal.OneSignalImp", f = "OneSignalImp.kt", l = {823, 832}, m = "initWithContextSuspend")
public final class i extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f35395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f35396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f35397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f35398d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(f fVar, b<? super i> bVar) {
        super(bVar);
        this.f35397c = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35396b = obj;
        this.f35398d |= Integer.MIN_VALUE;
        return this.f35397c.u(null, this);
    }
}
