package Db;

import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsController", f = "OutcomeEventsController.kt", l = {138, 151, 167}, m = "sendUniqueOutcomeEvent")
public final class o extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f1259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f1260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f1261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f1262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1263f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(i iVar, p045cd.b<? super o> bVar) {
        super(bVar);
        this.f1262e = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1261d = obj;
        this.f1263f |= Integer.MIN_VALUE;
        return this.f1262e.j(null, null, this);
    }
}
