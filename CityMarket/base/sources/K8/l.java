package K8;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: PushSelfShowThread.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f4277b;

    public l(Context context, k kVar) {
        this.f4276a = context;
        this.f4277b = kVar;
    }

    public static boolean a(Context context, k kVar) {
        if (!"cosa".equals(kVar.f4256g)) {
            return false;
        }
        Intent intentB = f.b(context, kVar.f4261l);
        String str = kVar.f4252c;
        if (str != null) {
            try {
                Intent uri = Intent.parseUri(str, 0);
                uri.setSelector(null);
                if (uri.getClipData() == null) {
                    uri.setClipData(ClipData.newPlainText("avoid intent add read permission flags", "avoid"));
                }
                HMSLog.d("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + uri.getAction());
                if (f.a(context, kVar.f4261l, uri).booleanValue()) {
                    intentB = uri;
                }
            } catch (Exception e10) {
                HMSLog.w("PushSelfShowLog", "intentUri error," + e10.toString());
            }
        } else {
            if (kVar.f4262m != null) {
                Intent intent = new Intent(kVar.f4262m);
                if (f.a(context, kVar.f4261l, intent).booleanValue()) {
                    intentB = intent;
                }
            }
            intentB.setPackage(kVar.f4261l);
        }
        if (intentB != null) {
            return false;
        }
        HMSLog.d("PushSelfShowLog", "launchCosaApp,intent == null");
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        k kVar = this.f4277b;
        HMSLog.i("PushSelfShowLog", "enter run()");
        try {
            boolean zEquals = "cosa".equals(kVar.f4256g);
            Context context = this.f4276a;
            if (!(zEquals ? f.c(context, kVar.f4261l) : true) || a(context, kVar)) {
                return;
            }
            j.c(context, kVar);
        } catch (Exception e10) {
            HMSLog.e("PushSelfShowLog", e10.toString());
        }
    }
}
