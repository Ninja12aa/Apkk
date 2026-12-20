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
@e(c = "com.onesignal.internal.OneSignalImp", f = "OneSignalImp.kt", l = {659}, m = "awaitInitCompletion")
public final class g extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f35386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f35387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f35388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35389d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f35390e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35391f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, b<? super g> bVar) {
        super(bVar);
        this.f35390e = fVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f35389d = obj;
        this.f35391f |= Integer.MIN_VALUE;
        return this.f35390e.p(null, null, this);
    }
}
