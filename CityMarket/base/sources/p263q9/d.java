package p263q9;

import A9.a;
import A9.b;
import U9.e;
import U9.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.c;
import p174kotlin.Metadata;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagsBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lq9/d;", "LU9/m;", "LA9/b;", "http", "<init>", "(LA9/b;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f35279a;

    public d(@NotNull b http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.f35279a = http;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // U9.m
    @Nullable
    public final Object a(@NotNull String str, @NotNull c cVar) {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f35278c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f35278c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object objE = cVar2.f35276a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f35278c;
        if (i11 == 0) {
            q.b(objE);
            cVar2.f35278c = 1;
            objE = this.f35279a.e(str, null, cVar2);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objE);
        }
        a aVar = (a) objE;
        return new e(aVar.f178a, aVar.f179b);
    }
}
