package Db;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsBackendService", f = "OutcomeEventsBackendService.kt", l = {49}, m = "sendOutcomeEvent")
public final class g extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f1216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f1217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1218c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, p045cd.b<? super g> bVar) {
        super(bVar);
        this.f1217b = hVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1216a = obj;
        this.f1218c |= Integer.MIN_VALUE;
        return this.f1217b.a(null, null, null, null, null, null, this);
    }
}
