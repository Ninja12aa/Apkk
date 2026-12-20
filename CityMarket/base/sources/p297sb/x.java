package p297sb;

import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.onesignal.notifications.internal.registration.impl.FCMInstallationIdFailureReason;
import java.lang.reflect.InvocationTargetException;
import p174kotlin.Metadata;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p183l7.f;

/* JADX INFO: compiled from: PushRegistratorFCM.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0006\u0012\u0002\b\u00030\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/google/android/gms/tasks/Task;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
public final class x extends Lambda implements Function0<Task<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f35952a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f fVar) {
        super(0);
        this.f35952a = fVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Task<?> invoke() throws Throwable {
        f fVar = f.f35890a;
        Object target = this.f35952a.c(FirebaseMessaging.class);
        Intrinsics.checkNotNullExpressionValue(target, "get(...)");
        fVar.getClass();
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            try {
                Object objInvoke = target.getClass().getMethod("register", null).invoke(target, null);
                Intrinsics.d(objInvoke, "null cannot be cast to non-null type com.google.android.gms.tasks.Task<*>");
                return (Task) objInvoke;
            } catch (InvocationTargetException e10) {
                Throwable targetException = e10.getTargetException();
                if (targetException == null) {
                    throw e10;
                }
                throw targetException;
            }
        } catch (NoSuchMethodException e11) {
            throw new C3258b(FCMInstallationIdFailureReason.REGISTER_API_UNAVAILABLE, "Firebase Installation ID registration is enabled but FirebaseMessaging.register() was not found. It requires firebase-messaging 25.1.2 or newer, and has to survive minification, so check that OneSignal's consumer ProGuard rules are applied.", e11);
        }
    }
}
