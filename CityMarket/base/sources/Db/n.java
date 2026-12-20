package Db;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OutcomeEventsController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.session.internal.outcomes.impl.OutcomeEventsController", f = "OutcomeEventsController.kt", l = {66, 68}, m = "sendSavedOutcomes")
public final class n extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f1253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Iterator f1254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f1255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f1256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(i iVar, p045cd.b<? super n> bVar) {
        super(bVar);
        this.f1256d = iVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f1255c = obj;
        this.f1257e |= Integer.MIN_VALUE;
        return i.e(this.f1256d, this);
    }
}
