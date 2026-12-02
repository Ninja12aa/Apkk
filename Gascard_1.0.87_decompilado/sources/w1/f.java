package w1;

import M1.H;
import android.content.SharedPreferences;
import java.util.HashMap;
import o4.C1501b;
import t1.F;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f13924a;

    public static void a(HashMap hashMap) {
        SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
        if (sharedPreferences != null) {
            y yVar = y.DATASETID;
            Object obj = hashMap.get(yVar.a());
            y yVar2 = y.URL;
            Object obj2 = hashMap.get(yVar2.a());
            y yVar3 = y.ACCESSKEY;
            Object obj3 = hashMap.get(yVar3.a());
            if (obj != null && obj2 != null && obj3 != null) {
                SharedPreferences.Editor edit = sharedPreferences.edit();
                edit.putString(yVar.a(), obj.toString());
                edit.putString(yVar2.a(), obj2.toString());
                edit.putString(yVar3.a(), obj3.toString());
                edit.apply();
                C1501b c1501b = H.f1999d;
                C1501b.t(F.APP_EVENTS, "w1.f".toString(), " \n\nSaving Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", obj, obj2, obj3);
            }
        }
    }
}
