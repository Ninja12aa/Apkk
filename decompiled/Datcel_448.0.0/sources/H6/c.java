package H6;

import Y6.i;
import Z6.o;
import Z6.p;
import Z6.q;
import Z6.r;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import kotlin.jvm.internal.k;
import l0.AbstractActivityC0918A;
import l5.g;
import q.f1;
import s4.f;

/* loaded from: classes.dex */
public final class c implements V6.b, p, W6.a {

    /* renamed from: a, reason: collision with root package name */
    public r f2864a;

    /* renamed from: b, reason: collision with root package name */
    public Context f2865b;

    /* renamed from: c, reason: collision with root package name */
    public AbstractActivityC0918A f2866c;

    public final boolean a(i iVar) {
        Log.i("InAppReviewPlugin", "noContextOrActivity: called");
        if (this.f2865b == null) {
            Log.e("InAppReviewPlugin", "noContextOrActivity: Android context not available");
            if (iVar != null) {
                iVar.a(null, "error", "Android context not available");
                return true;
            }
        } else {
            if (this.f2866c != null) {
                return false;
            }
            Log.e("InAppReviewPlugin", "noContextOrActivity: Android activity not available");
            if (iVar != null) {
                iVar.a(null, "error", "Android activity not available");
            }
        }
        return true;
    }

    @Override // W6.a
    public final void onAttachedToActivity(W6.b binding) {
        k.f(binding, "binding");
        this.f2866c = (AbstractActivityC0918A) ((f1) binding).f15288a;
    }

    @Override // V6.b
    public final void onAttachedToEngine(V6.a flutterPluginBinding) {
        k.f(flutterPluginBinding, "flutterPluginBinding");
        r rVar = new r(flutterPluginBinding.f7108c, "dev.britannio.in_app_review");
        this.f2864a = rVar;
        rVar.b(this);
        this.f2865b = flutterPluginBinding.f7106a;
    }

    @Override // W6.a
    public final void onDetachedFromActivity() {
        this.f2866c = null;
    }

    @Override // W6.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f2866c = null;
    }

    @Override // V6.b
    public final void onDetachedFromEngine(V6.a binding) {
        k.f(binding, "binding");
        r rVar = this.f2864a;
        if (rVar == null) {
            k.k("channel");
            throw null;
        }
        rVar.b(null);
        this.f2865b = null;
    }

    @Override // Z6.p
    public final void onMethodCall(o call, q qVar) {
        k.f(call, "call");
        StringBuilder sb = new StringBuilder("onMethodCall: ");
        String str = call.f8214a;
        sb.append(str);
        Log.i("InAppReviewPlugin", sb.toString());
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 159262157) {
                if (hashCode != 444517567) {
                    if (hashCode == 1361080007 && str.equals("requestReview")) {
                        Log.i("InAppReviewPlugin", "requestReview: called");
                        i iVar = (i) qVar;
                        if (a(iVar)) {
                            return;
                        }
                        try {
                            Context context = this.f2865b;
                            k.c(context);
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                context = applicationContext;
                            }
                            g gVar = new g(new f(context));
                            Task u6 = gVar.u();
                            k.e(u6, "requestReviewFlow(...)");
                            k.c(u6.addOnCompleteListener(new a(this, (i) qVar, gVar, 0)));
                            return;
                        } catch (Exception e9) {
                            Log.e("InAppReviewPlugin", "requestReview: error", e9);
                            iVar.a(null, "error", "An error occurred during the request review flow");
                            return;
                        }
                    }
                } else if (str.equals("isAvailable")) {
                    Log.i("InAppReviewPlugin", "isAvailable: called");
                    if (a(null)) {
                        ((i) qVar).c(Boolean.FALSE);
                        return;
                    }
                    try {
                        Context context2 = this.f2865b;
                        k.c(context2);
                        Context applicationContext2 = context2.getApplicationContext();
                        if (applicationContext2 != null) {
                            context2 = applicationContext2;
                        }
                        Task u9 = new g(new f(context2)).u();
                        k.e(u9, "requestReviewFlow(...)");
                        k.c(u9.addOnCompleteListener(new b((i) qVar, 0)));
                        return;
                    } catch (Exception e10) {
                        Log.e("InAppReviewPlugin", "isAvailable: error", e10);
                        ((i) qVar).c(Boolean.FALSE);
                        return;
                    }
                }
            } else if (str.equals("openStoreListing")) {
                Log.i("InAppReviewPlugin", "openStoreListing: called");
                i iVar2 = (i) qVar;
                if (a(iVar2)) {
                    return;
                }
                try {
                    Context context3 = this.f2865b;
                    k.c(context3);
                    String packageName = context3.getPackageName();
                    Intent data = new Intent("android.intent.action.VIEW").setData(Uri.parse("https://play.google.com/store/apps/details?id=" + packageName));
                    k.e(data, "setData(...)");
                    AbstractActivityC0918A abstractActivityC0918A = this.f2866c;
                    k.c(abstractActivityC0918A);
                    abstractActivityC0918A.startActivity(data);
                    ((i) qVar).c(null);
                    return;
                } catch (Exception e11) {
                    Log.e("InAppReviewPlugin", "openStoreListing: error", e11);
                    iVar2.a(null, "error", "An error occurred while opening the play store");
                    return;
                }
            }
        }
        ((i) qVar).b();
    }

    @Override // W6.a
    public final void onReattachedToActivityForConfigChanges(W6.b binding) {
        k.f(binding, "binding");
        this.f2866c = (AbstractActivityC0918A) ((f1) binding).f15288a;
    }
}
