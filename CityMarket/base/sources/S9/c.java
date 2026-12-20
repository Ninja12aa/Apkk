package S9;

import android.app.Activity;
import android.app.AlertDialog;
import com.onesignal.debug.LogLevel;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Logging.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.debug.internal.logging.Logging$showVisualLogging$1", f = "Logging.kt", l = {}, m = "invokeSuspend")
public final class c extends i implements Function1<p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LogLevel f7881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7882b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(LogLevel logLevel, String str, p045cd.b<? super c> bVar) {
        super(1, bVar);
        this.f7881a = logLevel;
        this.f7882b = str;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new c(this.f7881a, this.f7882b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Unit> bVar) {
        return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        a.f7866a.getClass();
        p215n9.e eVar = a.f7867b;
        Activity activityI = eVar != null ? eVar.getF25776f() : null;
        if (activityI != null) {
            new AlertDialog.Builder(activityI).setTitle(this.f7881a.toString()).setMessage(this.f7882b).show();
        }
        return Unit.f31176a;
    }
}
