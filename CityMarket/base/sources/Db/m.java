package Db;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsController", f = "OutcomeEventsController.kt", l = {74, 76, 85}, m = "sendSavedOutcomeEvent")
public final class m extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f1249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f1251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1252e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(i iVar, p045cd.b<? super m> bVar) {
        super(bVar);
        this.f1251d = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1250c = obj;
        this.f1252e |= Integer.MIN_VALUE;
        return this.f1251d.i(null, this);
    }
}
