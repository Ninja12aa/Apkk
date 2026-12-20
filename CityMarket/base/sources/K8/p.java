package K8;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: SelfShowType.java */
/* JADX INFO: loaded from: classes3.dex */
public class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f4285c = {"url", "app", "cosa", "rp"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f4287b;

    public p(Context context, k kVar) {
        this.f4286a = context;
        this.f4287b = kVar;
    }

    public final void a() {
        Context context = this.f4286a;
        k kVar = this.f4287b;
        HMSLog.i("PushSelfShowLog", "run into launchCosaApp");
        try {
            HMSLog.i("PushSelfShowLog", "enter launchExistApp cosa, appPackageName =" + kVar.f4261l + ",and msg.intentUri is " + kVar.f4252c);
            Intent intentB = f.b(context, kVar.f4261l);
            String str = kVar.f4252c;
            boolean zBooleanValue = false;
            if (str != null) {
                try {
                    Intent uri = Intent.parseUri(str, 0);
                    uri.setSelector(null);
                    if (uri.getClipData() == null) {
                        uri.setClipData(ClipData.newPlainText("avoid intent add read permission flags", "avoid"));
                    }
                    HMSLog.i("PushSelfShowLog", "Intent.parseUri(msg.intentUri, 0), action:" + uri.getAction());
                    zBooleanValue = f.a(context, kVar.f4261l, uri).booleanValue();
                    if (zBooleanValue) {
                        intentB = uri;
                    }
                } catch (Exception e10) {
                    HMSLog.w("PushSelfShowLog", "intentUri error." + e10.toString());
                }
            } else if (kVar.f4262m != null) {
                Intent intent = new Intent(kVar.f4262m);
                if (f.a(context, kVar.f4261l, intent).booleanValue()) {
                    intentB = intent;
                }
            }
            if (intentB == null) {
                HMSLog.i("PushSelfShowLog", "launchCosaApp,intent == null");
                return;
            }
            intentB.setPackage(kVar.f4261l);
            if (zBooleanValue) {
                intentB.addFlags(268435456);
            } else {
                intentB.setFlags(805437440);
            }
            context.startActivity(intentB);
        } catch (Exception e11) {
            HMSLog.e("PushSelfShowLog", "launch Cosa App exception." + e11.toString());
        }
    }
}
