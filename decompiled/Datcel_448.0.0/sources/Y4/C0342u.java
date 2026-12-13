package Y4;

import android.net.Uri;
import android.util.Log;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;

/* renamed from: Y4.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0342u implements Continuation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8014a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Uri f8015b;

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        switch (this.f8014a) {
            case 0:
                I i9 = GenericIdpActivity.f10947M;
                Uri.Builder buildUpon = this.f8015b.buildUpon();
                if (task.isSuccessful()) {
                    U4.a aVar = (U4.a) task.getResult();
                    Q4.j jVar = aVar.f6788b;
                    if (jVar != null) {
                        Log.w("GenericIdpActivity", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(jVar)));
                    }
                    buildUpon.fragment("fac=" + aVar.f6787a);
                } else {
                    U4.e.o("Unexpected error getting App Check token: ", task.getException().getMessage(), "GenericIdpActivity");
                }
                return buildUpon.build();
            default:
                I i10 = RecaptchaActivity.f10950M;
                Uri.Builder buildUpon2 = this.f8015b.buildUpon();
                if (task.isSuccessful()) {
                    U4.a aVar2 = (U4.a) task.getResult();
                    Q4.j jVar2 = aVar2.f6788b;
                    if (jVar2 != null) {
                        Log.w("RecaptchaActivity", "Error getting App Check token; using placeholder token instead. Error: ".concat(String.valueOf(jVar2)));
                    }
                    buildUpon2.fragment("fac=" + aVar2.f6787a);
                } else {
                    U4.e.o("Unexpected error getting App Check token: ", task.getException().getMessage(), "RecaptchaActivity");
                }
                return buildUpon2.build();
        }
    }
}
