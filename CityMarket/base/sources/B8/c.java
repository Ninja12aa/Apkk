package B8;

import B.l;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GrsBaseInfo f518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p405z8.a f520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ConcurrentHashMap f522e = new ConcurrentHashMap(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f523f = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final JSONArray f524g = new JSONArray();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D8.c f526i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f527j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f528k;

    public c(D8.c cVar, p405z8.a aVar) {
        String str;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.f525h = copyOnWriteArrayList;
        this.f527j = "";
        this.f528k = 1L;
        this.f526i = cVar;
        this.f518a = cVar.f1179a;
        Context context = cVar.f1180b;
        this.f519b = context;
        this.f520c = aVar;
        D8.d dVarA = C8.a.a(context);
        if (dVarA == null) {
            Logger.w("c", "g*s***_se****er_conf*** maybe has a big error");
        } else {
            ArrayList<String> arrayList = dVarA.f1182a;
            if (arrayList == null || arrayList.size() <= 0) {
                Logger.v("c", "maybe grs_base_url config with [],please check.");
            } else {
                if (arrayList.size() > 10) {
                    throw new IllegalArgumentException("grs_base_url's count is larger than MAX value 10");
                }
                String str2 = dVarA.f1183b;
                if (arrayList.size() > 0) {
                    for (String str3 : arrayList) {
                        if (str3.startsWith("https://")) {
                            StringBuilder sbL = l.l(str3, str2);
                            A8.b bVarA = A8.b.a(context.getPackageName());
                            H8.a aVar2 = bVarA != null ? bVarA.f176a.f169a : null;
                            if (aVar2 != null) {
                                str = aVar2.f2827a;
                                Logger.v("c", "get appName from local assets is{%s}", str);
                            } else {
                                str = "";
                            }
                            String grsReqParamJoint = this.f518a.getGrsReqParamJoint(false, false, str, context);
                            if (!TextUtils.isEmpty(grsReqParamJoint)) {
                                sbL.append("?");
                                sbL.append(grsReqParamJoint);
                            }
                            copyOnWriteArrayList.add(sbL.toString());
                        } else {
                            Logger.w("c", "grs server just support https scheme url,please check.");
                        }
                    }
                }
                Logger.v("c", "request to GRS server url is {%s}", copyOnWriteArrayList);
            }
        }
        String grsParasKey = this.f518a.getGrsParasKey(true, true, this.f519b);
        this.f527j = this.f520c.f38280b.a(grsParasKey + "ETag", "");
    }
}
