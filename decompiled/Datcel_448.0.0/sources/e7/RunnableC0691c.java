package e7;

import X4.AbstractC0315o;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.messaging.FirebaseMessaging;
import io.flutter.plugins.firebase.core.FlutterFirebasePluginRegistry;
import java.util.HashMap;

/* renamed from: e7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0691c implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11772a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q4.i f11773b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f11774c;

    public /* synthetic */ RunnableC0691c(Q4.i iVar, TaskCompletionSource taskCompletionSource, int i9) {
        this.f11772a = i9;
        this.f11773b = iVar;
        this.f11774c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TaskCompletionSource taskCompletionSource = this.f11774c;
        Q4.i iVar = this.f11773b;
        switch (this.f11772a) {
            case 0:
                HashMap hashMap = C0692d.f11775v;
                try {
                    HashMap hashMap2 = new HashMap();
                    FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(iVar);
                    AbstractC0315o abstractC0315o = firebaseAuth.f10927f;
                    String a2 = firebaseAuth.a();
                    O w9 = abstractC0315o == null ? null : t2.c.w(abstractC0315o);
                    if (a2 != null) {
                        hashMap2.put("APP_LANGUAGE_CODE", a2);
                    }
                    if (w9 != null) {
                        hashMap2.put("APP_CURRENT_USER", t2.c.s(w9));
                    }
                    taskCompletionSource.setResult(hashMap2);
                    break;
                } catch (Exception e9) {
                    taskCompletionSource.setException(e9);
                    return;
                }
            case 1:
                FlutterFirebasePluginRegistry.lambda$getPluginConstantsForFirebaseApp$0(iVar, taskCompletionSource);
                break;
            default:
                try {
                    HashMap hashMap3 = new HashMap();
                    iVar.b();
                    if (iVar.f5449b.equals("[DEFAULT]")) {
                        hashMap3.put("AUTO_INIT_ENABLED", Boolean.valueOf(FirebaseMessaging.c().f10964e.b()));
                    }
                    taskCompletionSource.setResult(hashMap3);
                    break;
                } catch (Exception e10) {
                    taskCompletionSource.setException(e10);
                    return;
                }
        }
    }
}
