package Db;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsRepository", f = "OutcomeEventsRepository.kt", l = {104}, m = "getAllEventsToSend")
public final class t extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f1272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f1273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f1274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1275d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(q qVar, p045cd.b<? super t> bVar) {
        super(bVar);
        this.f1274c = qVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1273b = obj;
        this.f1275d |= Integer.MIN_VALUE;
        return this.f1274c.d(this);
    }
}
