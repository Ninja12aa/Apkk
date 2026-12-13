package Y4;

import C0.C0010c;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzaem;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.internal.GenericIdpActivity;
import com.google.firebase.auth.internal.RecaptchaActivity;
import java.util.List;

/* renamed from: Y4.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0343v implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8016a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f8017b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8018c;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        switch (this.f8016a) {
            case 0:
                I i9 = GenericIdpActivity.f10947M;
                Intent intent = new Intent("android.intent.action.VIEW");
                GenericIdpActivity genericIdpActivity = (GenericIdpActivity) this.f8018c;
                ResolveInfo resolveActivity = genericIdpActivity.getPackageManager().resolveActivity(intent, 0);
                String str = (String) this.f8017b;
                if (resolveActivity == null) {
                    Log.e("GenericIdpActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    zzaem.zzb(genericIdpActivity, str);
                    return;
                }
                List<ResolveInfo> queryIntentServices = genericIdpActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                    Intent intent2 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent2.putExtra("com.android.browser.application_id", str);
                    Log.i("GenericIdpActivity", "Opening IDP Sign In link in a browser window.");
                    intent2.addFlags(1073741824);
                    intent2.addFlags(268435456);
                    genericIdpActivity.startActivity(intent2);
                    return;
                }
                l5.g b9 = new C0010c().b();
                Log.i("GenericIdpActivity", "Opening IDP Sign In link in a custom chrome tab.");
                Uri uri = (Uri) task.getResult();
                Intent intent3 = (Intent) b9.f14178b;
                intent3.setData(uri);
                genericIdpActivity.startActivity(intent3, (Bundle) b9.f14179c);
                return;
            case 1:
                I i10 = RecaptchaActivity.f10950M;
                Intent intent4 = new Intent("android.intent.action.VIEW");
                RecaptchaActivity recaptchaActivity = (RecaptchaActivity) this.f8018c;
                ResolveInfo resolveActivity2 = recaptchaActivity.getPackageManager().resolveActivity(intent4, 0);
                String str2 = (String) this.f8017b;
                if (resolveActivity2 == null) {
                    Log.e("RecaptchaActivity", "Device cannot resolve intent for: android.intent.action.VIEW");
                    zzaem.zzb(recaptchaActivity, str2);
                    return;
                }
                List<ResolveInfo> queryIntentServices2 = recaptchaActivity.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                if (queryIntentServices2 == null || queryIntentServices2.isEmpty()) {
                    Intent intent5 = new Intent("android.intent.action.VIEW", (Uri) task.getResult());
                    intent5.putExtra("com.android.browser.application_id", str2);
                    intent5.addFlags(1073741824);
                    intent5.addFlags(268435456);
                    recaptchaActivity.startActivity(intent5);
                    return;
                }
                l5.g b10 = new C0010c().b();
                Intent intent6 = (Intent) b10.f14178b;
                intent6.addFlags(1073741824);
                intent6.addFlags(268435456);
                intent6.setData((Uri) task.getResult());
                recaptchaActivity.startActivity(intent6, (Bundle) b10.f14179c);
                return;
            case 2:
                p4.p pVar = (p4.p) this.f8018c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f8017b;
                synchronized (pVar.f14939f) {
                    pVar.f14938e.remove(taskCompletionSource);
                }
                return;
            case 3:
                t4.h hVar = (t4.h) this.f8018c;
                TaskCompletionSource taskCompletionSource2 = (TaskCompletionSource) this.f8017b;
                synchronized (hVar.f16317f) {
                    hVar.f16316e.remove(taskCompletionSource2);
                }
                return;
            default:
                v4.d dVar = (v4.d) this.f8018c;
                TaskCompletionSource taskCompletionSource3 = (TaskCompletionSource) this.f8017b;
                synchronized (dVar.f17120f) {
                    dVar.f17119e.remove(taskCompletionSource3);
                }
                return;
        }
    }

    public /* synthetic */ C0343v(Object obj, TaskCompletionSource taskCompletionSource, int i9) {
        this.f8016a = i9;
        this.f8018c = obj;
        this.f8017b = taskCompletionSource;
    }
}
