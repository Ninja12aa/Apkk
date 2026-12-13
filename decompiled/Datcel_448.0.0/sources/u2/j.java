package u2;

import android.app.Activity;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.google.firebase.storage.v;
import java.lang.ref.WeakReference;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import q2.s;
import v2.C1389e;

/* loaded from: classes.dex */
public final class j extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f16521a;

    public j(k kVar) {
        this.f16521a = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #3 {Exception -> 0x009c, blocks: (B:3:0x0002, B:7:0x0015, B:13:0x0025, B:19:0x0048, B:21:0x0060, B:25:0x007b, B:27:0x0080, B:28:0x00a7, B:42:0x00d5, B:47:0x009e, B:50:0x0072, B:55:0x005d, B:60:0x0041, B:66:0x0011, B:63:0x000d, B:57:0x0039, B:31:0x00b7, B:40:0x00d0, B:37:0x00c1, B:52:0x0059, B:23:0x0065), top: B:2:0x0002, inners: #0, #1, #2, #4, #5, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.TimerTask, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        WeakReference weakReference;
        Activity activity;
        boolean z8;
        try {
            boolean b9 = O2.a.b(k.class);
            Handler handler = null;
            k kVar = this.f16521a;
            if (!b9) {
                try {
                    weakReference = kVar.f16524b;
                } catch (Throwable th) {
                    O2.a.a(th, k.class);
                }
                activity = (Activity) weakReference.get();
                View n2 = D2.e.n(activity);
                if (activity == null && n2 != null) {
                    String simpleName = activity.getClass().getSimpleName();
                    d dVar = d.f16494a;
                    z8 = false;
                    if (!O2.a.b(d.class)) {
                        try {
                            z8 = d.f16500g.get();
                        } catch (Throwable th2) {
                            O2.a.a(th2, d.class);
                        }
                    }
                    if (z8) {
                        return;
                    }
                    FutureTask futureTask = new FutureTask(new v(n2));
                    if (!O2.a.b(k.class)) {
                        try {
                            handler = kVar.f16523a;
                        } catch (Throwable th3) {
                            O2.a.a(th3, k.class);
                        }
                    }
                    handler.post(futureTask);
                    String str = StringUtils.EMPTY;
                    try {
                        str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                    } catch (Exception e9) {
                        Log.e(k.a(), "Failed to take screenshot.", e9);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("screenname", simpleName);
                        jSONObject.put("screenshot", str);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(C1389e.c(n2));
                        jSONObject.put("view", jSONArray);
                    } catch (JSONException unused) {
                        Log.e(k.a(), "Failed to create JSONObject");
                    }
                    String jSONObject2 = jSONObject.toString();
                    kotlin.jvm.internal.k.e(jSONObject2, "viewTree.toString()");
                    if (O2.a.b(k.class)) {
                        return;
                    }
                    try {
                        kVar.getClass();
                        if (!O2.a.b(kVar)) {
                            try {
                                s.c().execute(new s2.d(4, jSONObject2, kVar));
                            } catch (Throwable th4) {
                                O2.a.a(th4, kVar);
                            }
                        }
                        return;
                    } catch (Throwable th5) {
                        O2.a.a(th5, k.class);
                        return;
                    }
                }
                return;
            }
            weakReference = null;
            activity = (Activity) weakReference.get();
            View n22 = D2.e.n(activity);
            if (activity == null) {
                return;
            }
            String simpleName2 = activity.getClass().getSimpleName();
            d dVar2 = d.f16494a;
            z8 = false;
            if (!O2.a.b(d.class)) {
            }
            if (z8) {
            }
        } catch (Exception e10) {
            Log.e(k.a(), "UI Component tree indexing failure!", e10);
        }
    }
}
