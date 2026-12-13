package C5;

import android.net.TrafficStats;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;
import org.apache.tika.pipes.async.AsyncProcessor;

/* loaded from: classes.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1123a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1124b;

    public /* synthetic */ d(Object obj, int i9) {
        this.f1123a = i9;
        this.f1124b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int responseCode;
        Integer lambda$new$0;
        switch (this.f1123a) {
            case 0:
                e eVar = (e) this.f1124b;
                synchronized (eVar) {
                    eVar.f1134j = null;
                }
                D5.b d4 = eVar.d();
                if (d4.f1519b == 4) {
                    Q4.i iVar = eVar.f1125a;
                    iVar.b();
                    String str = iVar.f5450c.f5458a;
                    Q4.i iVar2 = eVar.f1125a;
                    iVar2.b();
                    String str2 = iVar2.f5450c.f5464g;
                    String str3 = d4.f1521d;
                    E5.c cVar = eVar.f1126b;
                    cVar.getClass();
                    URL a2 = E5.c.a("projects/" + str2 + "/installations/" + d4.f1518a);
                    int i9 = 0;
                    while (i9 <= 1) {
                        TrafficStats.setThreadStatsTag(32770);
                        HttpURLConnection c3 = cVar.c(a2, str);
                        try {
                            c3.setRequestMethod("DELETE");
                            c3.addRequestProperty("Authorization", "FIS_v2 " + str3);
                            responseCode = c3.getResponseCode();
                        } catch (IOException unused) {
                        } catch (Throwable th) {
                            c3.disconnect();
                            TrafficStats.clearThreadStatsTag();
                            throw th;
                        }
                        if (responseCode != 200 && responseCode != 401 && responseCode != 404) {
                            E5.c.b(c3, null, str, str2);
                            if (responseCode != 429 && (responseCode < 500 || responseCode >= 600)) {
                                Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                                throw new g("Bad config while trying to delete FID");
                                break;
                            }
                            i9++;
                            c3.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                        c3.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    throw new g("Firebase Installations Service is unavailable. Please try again later.");
                }
                D5.a a4 = d4.a();
                a4.f1512b = 2;
                eVar.f(a4.a());
                return null;
            default:
                lambda$new$0 = ((AsyncProcessor) this.f1124b).lambda$new$0();
                return lambda$new$0;
        }
    }
}
