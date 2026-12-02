package G1;

import O2.I7;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import org.json.JSONObject;
import s5.C1682j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static final o f1068b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static volatile i f1069c;

    /* renamed from: a, reason: collision with root package name */
    public final C1682j f1070a = I7.b(h.f1067H);

    public final SharedPreferences a() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            Object value = this.f1070a.getValue();
            G5.i.e("<get-preferences>(...)", value);
            return (SharedPreferences) value;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final void b(Activity activity) {
        if (!R1.a.b(this)) {
            try {
                Uri data = activity.getIntent().getData();
                if (data == null) {
                    return;
                }
                Intent intent = activity.getIntent();
                G5.i.e("activity.intent", intent);
                c(data, intent);
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:4:0x0007, B:9:0x0035, B:19:0x0049, B:21:0x004f, B:34:0x002f, B:27:0x0014, B:30:0x001b, B:32:0x0027, B:13:0x003c, B:16:0x0043), top: B:3:0x0007, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #3 {all -> 0x005f, blocks: (B:4:0x0007, B:9:0x0035, B:19:0x0049, B:21:0x004f, B:34:0x002f, B:27:0x0014, B:30:0x001b, B:32:0x0027, B:13:0x003c, B:16:0x0043), top: B:3:0x0007, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Uri uri, Intent intent) {
        String queryParameter;
        String string;
        if (!R1.a.b(this)) {
            try {
                String str = null;
                if (!R1.a.b(this)) {
                    try {
                        queryParameter = uri.getQueryParameter("al_applink_data");
                    } catch (Throwable th) {
                        R1.a.a(th, this);
                    }
                    if (queryParameter != null) {
                        try {
                            string = new JSONObject(queryParameter).getString("campaign_ids");
                        } catch (Exception unused) {
                            Log.d("AppLinkManager", "Fail to parse Applink data from Uri");
                        }
                        if (string == null) {
                            if (!R1.a.b(this)) {
                                try {
                                    Bundle bundleExtra = intent.getBundleExtra("al_applink_data");
                                    if (bundleExtra != null) {
                                        str = bundleExtra.getString("campaign_ids");
                                    }
                                } catch (Throwable th2) {
                                    R1.a.a(th2, this);
                                }
                            }
                            string = str;
                        }
                        if (string == null) {
                            a().edit().putString("campaign_ids", string).apply();
                            return;
                        }
                        return;
                    }
                }
                string = null;
                if (string == null) {
                }
                if (string == null) {
                }
            } catch (Throwable th3) {
                R1.a.a(th3, this);
            }
        }
    }
}
