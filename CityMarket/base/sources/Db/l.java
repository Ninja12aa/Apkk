package Db;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsController", f = "OutcomeEventsController.kt", l = {214, 229, 232}, m = "sendAndCreateOutcomeEvent")
public final class l extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f1243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1244d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f1246f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1247g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(i iVar, p045cd.b<? super l> bVar) {
        super(bVar);
        this.f1246f = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1245e = obj;
        this.f1247g |= Integer.MIN_VALUE;
        return this.f1246f.h(null, 0.0f, 0L, null, this);
    }
}
