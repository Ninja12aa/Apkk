package Fa;

import com.onesignal.logger.internal.ExportAttempt;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: LogTelemetryRemoteImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", "Lcom/onesignal/logger/internal/ExportAttempt;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.logger.internal.LogTelemetryRemoteImpl$exportBatch$2", f = "LogTelemetryRemoteImpl.kt", l = {105}, m = "invokeSuspend")
public final class m extends p077ed.i implements Function1<p045cd.b<? super ExportAttempt>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f2270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ byte[] f2271c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(j jVar, byte[] bArr, p045cd.b<? super m> bVar) {
        super(1, bVar);
        this.f2270b = jVar;
        this.f2271c = bArr;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new m(this.f2270b, this.f2271c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super ExportAttempt> bVar) {
        return ((m) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2269a;
        if (i10 == 0) {
            q.b(obj);
            this.f2269a = 1;
            obj = j.d(this.f2270b, this.f2271c, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return obj;
    }
}
