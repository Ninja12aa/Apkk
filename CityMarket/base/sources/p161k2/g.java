package p161k2;

import android.app.Activity;
import java.lang.ref.WeakReference;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: EmarsysSdkInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "activityReference", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "com.emarsys.EmarsysSdkInitializerKt$getCurrentActivity$2", f = "EmarsysSdkInitializer.kt", l = {}, m = "invokeSuspend", v = 1)
public final class g extends i implements Function2<WeakReference<Activity>, b<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31027a;

    public g(b<? super g> bVar) {
        super(2, bVar);
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        g gVar = new g(bVar);
        gVar.f31027a = obj;
        return gVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(WeakReference<Activity> weakReference, b<? super Boolean> bVar) {
        return ((g) create(weakReference, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        WeakReference weakReference = (WeakReference) this.f31027a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        return Boolean.valueOf((weakReference != null ? (Activity) weakReference.get() : null) != null);
    }
}
