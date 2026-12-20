package p210n4;

import W3.b;
import android.app.Activity;
import com.emarsys.core.activity.ActivityLifecycleActionRegistry;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p020b4.j;
import p051d3.e;
import p156jd.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PreloadedInappHandlerCommand.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J,\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/mobileengage/notification/command/PreloadedInappHandlerCommand;", "Ljava/lang/Runnable;", "notificationData", "Lcom/emarsys/mobileengage/service/NotificationData;", "<init>", "(Lcom/emarsys/mobileengage/service/NotificationData;)V", "run", "", "scheduleInAppDisplay", "campaignId", "", "html", "sid", "url", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p290s4.h f33586a;

    public h(@NotNull p290s4.h notificationData) {
        Intrinsics.checkNotNullParameter(notificationData, "notificationData");
        this.f33586a = notificationData;
    }

    public static void a(String str, String str2, String str3, String str4) throws InterruptedException {
        j activityLifecycleAction = new j(((p193m3.j) b.a()).B(), str, str2, str3, str4, ((p193m3.j) b.a()).M(), 0, false, null, 448, null);
        Activity activityA = ((p193m3.j) b.a()).h().a();
        if (activityA != null) {
            activityLifecycleAction.b(activityA);
            return;
        }
        ActivityLifecycleActionRegistry activityLifecycleActionRegistryA = ((p193m3.j) b.a()).a();
        activityLifecycleActionRegistryA.getClass();
        Intrinsics.checkNotNullParameter(activityLifecycleAction, "activityLifecycleAction");
        activityLifecycleActionRegistryA.f16961a.a(new RunnableC2457z(11, activityLifecycleActionRegistryA, activityLifecycleAction));
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        p290s4.h hVar = this.f33586a;
        try {
            if (hVar.f35781o != null) {
                JSONObject jSONObject = new JSONObject(hVar.f35781o);
                String strA = p051d3.h.a("campaignId", jSONObject);
                String strA2 = p051d3.h.a("url", jSONObject);
                String fileUrl = p051d3.h.a("fileUrl", jSONObject);
                String strD = null;
                if (fileUrl != null) {
                    ((p193m3.j) b.a()).l().getClass();
                    Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(fileUrl));
                    try {
                        String strC = e.c(bufferedReader);
                        c.a(bufferedReader, null);
                        new File(fileUrl).delete();
                        strD = strC;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            c.a(bufferedReader, th);
                            throw th2;
                        }
                    }
                }
                if (strD == null && strA2 != null) {
                    ((p193m3.j) b.a()).l().getClass();
                    strD = e.d(strA2);
                }
                if (strA == null || strD == null) {
                    return;
                }
                a(strA, strD, hVar.f35774h, strA2);
            }
        } catch (JSONException unused) {
        }
    }
}
