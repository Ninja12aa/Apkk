package p217nb;

import android.app.Activity;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
@e(c = "com.onesignal.notifications.internal.permissions.impl.NotificationPermissionController$prompt$2", f = "NotificationPermissionController.kt", l = {210}, m = "invokeSuspend")
public final class g extends i implements Function1<b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f33717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f33718c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, boolean z10, b<? super g> bVar2) {
        super(1, bVar2);
        this.f33717b = bVar;
        this.f33718c = z10;
    }

    @Override // p077ed.a
    @NotNull
    public final b<Unit> create(@NotNull b<?> bVar) {
        return new g(this.f33717b, this.f33718c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(b<? super Boolean> bVar) {
        return ((g) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f33716a;
        if (i10 == 0) {
            q.b(obj);
            b bVar = this.f33717b;
            if (bVar.f33696n) {
                bVar.f33684b.b(this.f33718c, "NOTIFICATION", "android.permission.POST_NOTIFICATIONS", b.class);
            } else {
                p215n9.e eVar = bVar.f33683a;
                Activity f25776f = eVar.getF25776f();
                if (f25776f == null || (f25776f instanceof PermissionsActivity)) {
                    eVar.j(new i(bVar));
                } else {
                    b.u(bVar, f25776f);
                }
            }
            this.f33716a = 1;
            obj = bVar.f33688f.f25665a.B(this);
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
