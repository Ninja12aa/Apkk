package I9;

import android.app.Activity;
import kotlin.Result;
import kotlin.q;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: RequestPermissionService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class h extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.a f3137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f3138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f3139c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(g.a aVar, b bVar, Activity activity) {
        super(0);
        this.f3137a = aVar;
        this.f3138b = bVar;
        this.f3139c = activity;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Unit invoke() {
        Object objA;
        b bVar = this.f3138b;
        Activity activity = this.f3139c;
        try {
            Result.a aVar = Result.f10350b;
            objA = Boolean.valueOf(bVar.c(activity));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f10350b;
            objA = q.a(th);
        }
        boolean z10 = objA instanceof Result.b;
        g.a aVar3 = this.f3137a;
        if (z10) {
            S9.a.c(p183l7.h.h(new StringBuilder("Host permission prompt failed for "), aVar3.f3128b, '.'), Result.b(objA));
        }
        Boolean bool = Boolean.FALSE;
        if (z10) {
            objA = bool;
        }
        if (!((Boolean) objA).booleanValue()) {
            aVar3.c();
        }
        return Unit.f31176a;
    }
}
