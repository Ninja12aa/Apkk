package L7;

import Je.z;
import android.util.Base64OutputStream;
import androidx.work.impl.WorkDatabase;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.C;
import com.google.firebase.crashlytics.internal.common.C2449q;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4558b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f4557a = i10;
        this.f4558b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        String string;
        switch (this.f4557a) {
            case 0:
                com.google.firebase.heartbeatinfo.a aVar = (com.google.firebase.heartbeatinfo.a) this.f4558b;
                synchronized (aVar) {
                    try {
                        k kVar = aVar.f22147a.get();
                        ArrayList arrayListA = kVar.a();
                        synchronized (kVar) {
                            kVar.f4569a.a(new z(kVar));
                        }
                        JSONArray jSONArray = new JSONArray();
                        for (int i10 = 0; i10 < arrayListA.size(); i10++) {
                            l lVar = (l) arrayListA.get(i10);
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("agent", lVar.b());
                            jSONObject.put("dates", new JSONArray((Collection) lVar.a()));
                            jSONArray.put(jSONObject);
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("heartbeats", jSONArray);
                        jSONObject2.put("version", "2");
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                            try {
                                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                                gZIPOutputStream.close();
                                base64OutputStream.close();
                                string = byteArrayOutputStream.toString("UTF-8");
                            } catch (Throwable th) {
                                try {
                                    gZIPOutputStream.close();
                                    break;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                base64OutputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
                return string;
            case 1:
                W1.h this$0 = (W1.h) this.f4558b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                WorkDatabase workDatabase = this$0.f8759a;
                Long lA = workDatabase.r().a("next_alarm_manager_id");
                int iLongValue = lA != null ? (int) lA.longValue() : 0;
                workDatabase.r().b(new V1.d("next_alarm_manager_id", Long.valueOf(iLongValue != Integer.MAX_VALUE ? iLongValue + 1 : 0)));
                return Integer.valueOf(iLongValue);
            case 2:
                C2449q c2449q = ((B) this.f4558b).f21483h;
                c2449q.getClass();
                p341v7.f.a();
                C c10 = c2449q.f21600c;
                A7.i iVar = c10.f21493b;
                iVar.getClass();
                File file = iVar.f164c;
                String str = c10.f21492a;
                boolean z10 = true;
                if (new File(file, str).exists()) {
                    p293s7.f.f35828b.f("Found previous crash marker.");
                    A7.i iVar2 = c10.f21493b;
                    iVar2.getClass();
                    new File(iVar2.f164c, str).delete();
                } else {
                    String strI = c2449q.i();
                    if (strI == null || !c2449q.f21607j.hasCrashDataForSession(strI)) {
                        z10 = false;
                    }
                }
                return Boolean.valueOf(z10);
            default:
                com.google.firebase.crashlytics.internal.settings.f fVar = ((com.google.firebase.crashlytics.internal.settings.e) this.f4558b).f22080b;
                com.google.firebase.crashlytics.internal.settings.k kVar2 = fVar.f22086f;
                com.google.firebase.crashlytics.internal.settings.j jVar = fVar.f22082b;
                com.google.firebase.crashlytics.internal.settings.c cVar = (com.google.firebase.crashlytics.internal.settings.c) kVar2;
                String str2 = cVar.f22063a;
                p293s7.f fVar2 = cVar.f22065c;
                p341v7.f.b();
                try {
                    HashMap mapC = com.google.firebase.crashlytics.internal.settings.c.c(jVar);
                    cVar.f22064b.getClass();
                    p404z7.a aVar2 = new p404z7.a(str2, mapC);
                    HashMap map = aVar2.f38275c;
                    map.put("User-Agent", "Crashlytics Android SDK/21.0.1");
                    map.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    com.google.firebase.crashlytics.internal.settings.c.a(aVar2, jVar);
                    fVar2.b("Requesting settings from " + str2, null);
                    fVar2.f("Settings query params were: " + mapC);
                    return cVar.d(aVar2.b());
                } catch (IOException e10) {
                    fVar2.c("Settings request failed.", e10);
                    return null;
                }
        }
    }
}
