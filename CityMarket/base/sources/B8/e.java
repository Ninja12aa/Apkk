package B8;

import com.google.android.gms.internal.mlkit_common.z8;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONArray f545c;

    public e(long j10, ArrayList arrayList, JSONArray jSONArray) {
        this.f543a = j10;
        this.f544b = arrayList;
        this.f545c = jSONArray;
    }

    @Override // java.lang.Runnable
    public final void run() {
        D8.a aVar = new D8.a();
        aVar.put("total_time", this.f543a);
        ArrayList arrayList = this.f544b;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (arrayList.size() <= 0) {
                    break;
                }
                d dVar = (d) arrayList.get(arrayList.size() - 1);
                aVar.put(z8.b(dVar));
                arrayList.remove(dVar);
                break;
            }
            d dVar2 = (d) it.next();
            if (dVar2.c() || dVar2.b()) {
                aVar.put(z8.b(dVar2));
                it.remove();
                break;
            }
        }
        int size = arrayList.size();
        JSONArray jSONArray = this.f545c;
        if (size > 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                jSONArray.put(new JSONObject(z8.b((d) it2.next())));
            }
        }
        if (jSONArray.length() > 0) {
            aVar.put("failed_info", jSONArray.toString());
        }
        Logger.d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject(aVar.get()));
        HianalyticsHelper.getInstance().onEvent(aVar.get(), "grs_request");
    }
}
