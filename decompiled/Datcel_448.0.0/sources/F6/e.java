package F6;

import C4.k;
import V7.v;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.android.gms.common.api.r;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.lang.ref.WeakReference;
import l0.AbstractActivityC0918A;
import o4.C1034d;
import o4.C1037g;
import o4.C1041k;
import p4.p;
import u7.AbstractC1330t;
import x7.C1502k;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2258b;

    public /* synthetic */ e(Object obj, int i9) {
        this.f2257a = i9;
        this.f2258b = obj;
    }

    @Override // I7.a
    public final Object invoke() {
        switch (this.f2257a) {
            case 0:
                C1034d c1034d = ((h) this.f2258b).f2272v;
                if (c1034d != null) {
                    String packageName = c1034d.f14636c.getPackageName();
                    C1041k c1041k = c1034d.f14634a;
                    p pVar = c1041k.f14652a;
                    if (pVar == null) {
                        Object[] objArr = {-9};
                        v vVar = C1041k.f14650e;
                        vVar.getClass();
                        if (Log.isLoggable("PlayCore", 6)) {
                            Log.e("PlayCore", v.e(vVar.f7155b, "onError(%d)", objArr));
                        }
                        Tasks.forException(new r(-9));
                    } else {
                        C1041k.f14650e.d("completeUpdate(%s)", packageName);
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        pVar.a().post(new C1037g(pVar, taskCompletionSource, taskCompletionSource, new C1037g(c1041k, taskCompletionSource, taskCompletionSource, packageName, 1), 2));
                        taskCompletionSource.getTask();
                    }
                }
                return C1502k.f17666a;
            case 1:
                k kVar = (k) this.f2258b;
                Context context = (AbstractActivityC0918A) kVar.f1097b;
                if (context == null) {
                    context = (Context) kVar.f1096a;
                }
                return AbstractC1330t.c(context.getPackageName(), ".flutter.share_provider");
            case 2:
                Activity activity = (Activity) this.f2258b;
                Intent launchIntentForPackage = activity.getPackageManager().getLaunchIntentForPackage(activity.getPackageName());
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setPackage(null);
                }
                if (launchIntentForPackage != null) {
                    launchIntentForPackage.setFlags(67108864);
                }
                activity.startActivity(launchIntentForPackage);
                return C1502k.f17666a;
            default:
                StringBuilder sb = new StringBuilder();
                WeakReference weakReference = ((w8.a) this.f2258b).f17337b;
                if (weakReference == null) {
                    kotlin.jvm.internal.k.k("weakReference");
                    throw null;
                }
                Object obj = weakReference.get();
                kotlin.jvm.internal.k.c(obj);
                sb.append(((Context) obj).getPackageName());
                sb.append(".provider");
                return sb.toString();
        }
    }
}
