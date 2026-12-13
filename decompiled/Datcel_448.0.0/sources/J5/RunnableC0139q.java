package J5;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;

/* renamed from: J5.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0139q implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3940a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FirebaseMessaging f3941b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f3942c;

    public /* synthetic */ RunnableC0139q(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource, int i9) {
        this.f3940a = i9;
        this.f3941b = firebaseMessaging;
        this.f3942c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3940a) {
            case 0:
                TaskCompletionSource taskCompletionSource = this.f3942c;
                D d4 = FirebaseMessaging.l;
                FirebaseMessaging firebaseMessaging = this.f3941b;
                firebaseMessaging.getClass();
                try {
                    taskCompletionSource.setResult(firebaseMessaging.a());
                    return;
                } catch (Exception e9) {
                    taskCompletionSource.setException(e9);
                    return;
                }
            default:
                FirebaseMessaging firebaseMessaging2 = this.f3941b;
                TaskCompletionSource taskCompletionSource2 = this.f3942c;
                D d7 = FirebaseMessaging.l;
                try {
                    com.google.crypto.tink.internal.r rVar = firebaseMessaging2.f10962c;
                    rVar.getClass();
                    Bundle bundle = new Bundle();
                    bundle.putString("delete", "1");
                    Tasks.await(rVar.g(rVar.n(v.b((Q4.i) rVar.f10776a), "*", bundle)));
                    D d9 = FirebaseMessaging.d(firebaseMessaging2.f10961b);
                    String e10 = firebaseMessaging2.e();
                    String b9 = v.b(firebaseMessaging2.f10960a);
                    synchronized (d9) {
                        String a2 = D.a(e10, b9);
                        SharedPreferences.Editor edit = d9.f3838a.edit();
                        edit.remove(a2);
                        edit.commit();
                    }
                    taskCompletionSource2.setResult(null);
                    return;
                } catch (Exception e11) {
                    taskCompletionSource2.setException(e11);
                    return;
                }
        }
    }
}
