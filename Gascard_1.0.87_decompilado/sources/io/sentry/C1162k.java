package io.sentry;

import android.app.Activity;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u.RunnableC1758s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1162k extends TimerTask {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f9959H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Object f9960L;

    public /* synthetic */ C1162k(int i6, Object obj) {
        this.f9959H = i6;
        this.f9960L = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f A[Catch: Exception -> 0x00a3, TRY_LEAVE, TryCatch #7 {Exception -> 0x00a3, blocks: (B:5:0x000b, B:9:0x001c, B:15:0x002c, B:63:0x0048, B:21:0x004f, B:58:0x0064, B:23:0x0067, B:27:0x0082, B:29:0x0087, B:30:0x00ae, B:45:0x00da, B:50:0x00a5, B:53:0x0079, B:69:0x0018, B:55:0x0060, B:66:0x0014, B:60:0x0040, B:25:0x006c, B:33:0x00be, B:40:0x00d5, B:36:0x00c5), top: B:4:0x000b, inners: #0, #2, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.TimerTask, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        WeakReference weakReference;
        Activity activity;
        boolean z3;
        int i6 = this.f9959H;
        Object obj = this.f9960L;
        switch (i6) {
            case 0:
                Iterator it = ((C1168n) obj).f9978d.iterator();
                while (it.hasNext()) {
                    ((G) it.next()).b();
                }
                return;
            default:
                x1.j jVar = (x1.j) obj;
                try {
                    Handler handler = null;
                    if (!R1.a.b(x1.j.class)) {
                        try {
                            weakReference = jVar.f14038b;
                        } catch (Throwable th) {
                            R1.a.a(th, x1.j.class);
                        }
                        activity = (Activity) weakReference.get();
                        View a6 = G1.e.a(activity);
                        if (activity != null && a6 != null) {
                            String simpleName = activity.getClass().getSimpleName();
                            x1.d dVar = x1.d.f14010a;
                            z3 = false;
                            if (!R1.a.b(x1.d.class)) {
                                try {
                                    z3 = x1.d.f14016g.get();
                                } catch (Throwable th2) {
                                    R1.a.a(th2, x1.d.class);
                                }
                            }
                            if (!z3) {
                                FutureTask futureTask = new FutureTask(new F0.b(a6));
                                if (!R1.a.b(x1.j.class)) {
                                    try {
                                        handler = jVar.f14037a;
                                    } catch (Throwable th3) {
                                        R1.a.a(th3, x1.j.class);
                                    }
                                }
                                handler.post(futureTask);
                                String str = "";
                                try {
                                    str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                                } catch (Exception e5) {
                                    Log.e(x1.j.a(), "Failed to take screenshot.", e5);
                                }
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("screenname", simpleName);
                                    jSONObject.put("screenshot", str);
                                    JSONArray jSONArray = new JSONArray();
                                    jSONArray.put(y1.h.c(a6));
                                    jSONObject.put("view", jSONArray);
                                } catch (JSONException unused) {
                                    Log.e(x1.j.a(), "Failed to create JSONObject");
                                }
                                String jSONObject2 = jSONObject.toString();
                                G5.i.e("viewTree.toString()", jSONObject2);
                                if (!R1.a.b(x1.j.class)) {
                                    try {
                                        if (!R1.a.b(jVar)) {
                                            try {
                                                t1.s.c().execute(new RunnableC1758s(jSONObject2, 12, jVar));
                                                return;
                                            } catch (Throwable th4) {
                                                R1.a.a(th4, jVar);
                                                return;
                                            }
                                        }
                                        return;
                                    } catch (Throwable th5) {
                                        R1.a.a(th5, x1.j.class);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    weakReference = null;
                    activity = (Activity) weakReference.get();
                    View a62 = G1.e.a(activity);
                    if (activity != null) {
                        String simpleName2 = activity.getClass().getSimpleName();
                        x1.d dVar2 = x1.d.f14010a;
                        z3 = false;
                        if (!R1.a.b(x1.d.class)) {
                        }
                        if (!z3) {
                        }
                    } else {
                        return;
                    }
                } catch (Exception e6) {
                    Log.e(x1.j.a(), "UI Component tree indexing failure!", e6);
                    return;
                }
        }
    }
}
