package S9;

import android.util.Log;
import com.onesignal.debug.LogLevel;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@e(c = "com.onesignal.debug.internal.logging.Logging$logToLogger$1", f = "Logging.kt", l = {219}, m = "invokeSuspend")
public final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ca.i f7877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LogLevel f7878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f7879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f7880e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Ca.i iVar, LogLevel logLevel, String str, Throwable th, p045cd.b<? super b> bVar) {
        super(2, bVar);
        this.f7877b = iVar;
        this.f7878c = logLevel;
        this.f7879d = str;
        this.f7880e = th;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new b(this.f7877b, this.f7878c, this.f7879d, this.f7880e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f7876a;
        try {
            if (i10 == 0) {
                q.b(obj);
                com.onesignal.logger.a aVar = com.onesignal.logger.a.f25908a;
                Ca.i iVar = this.f7877b;
                String strName = this.f7878c.name();
                String str = this.f7879d;
                Throwable th = this.f7880e;
                String name = th != null ? th.getClass().getName() : null;
                String message = th != null ? th.getMessage() : null;
                String strB = th != null ? kotlin.e.b(th) : null;
                this.f7876a = 1;
                aVar.getClass();
                if (com.onesignal.logger.a.a(iVar, strName, str, name, message, strB, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
        } catch (Throwable th2) {
            Log.e("OneSignal", "Failed to log to logger module: " + th2.getMessage(), th2);
        }
        return Unit.f31176a;
    }
}
