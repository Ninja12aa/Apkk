package I8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: renamed from: I8.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0641i implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List<C0637e> f3053d;

    public C0641i(List<C0637e> list, String str, String str2, String str3) {
        this.f3050a = str;
        this.f3051b = str2;
        this.f3052c = str3;
        this.f3053d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<C0637e> list = this.f3053d;
        if (list == null || list.size() == 0) {
            W.d("failed events is empty");
            return;
        }
        Q.a().f3002a.getClass();
        boolean zA = C0639g.a(AbstractC0635c.s(), 10485760, "cached_v2_1");
        String str = this.f3051b;
        if (zA) {
            W.e("hmsSdk", "The cacheFile is full,Can not writing data, delete it! reqID:" + str);
            C0642j.c(AbstractC0635c.s(), "cached_v2_1", new String[0]);
            return;
        }
        String str2 = this.f3050a;
        String str3 = this.f3052c;
        String strE = AbstractC0635c.e(str2, str3);
        String strB = C0642j.b(AbstractC0635c.s(), "cached_v2_1", strE);
        HashMap map = new HashMap();
        C0640h.c(strE, map, strB);
        List list2 = (List) map.get(strE);
        if (list2 != null && list2.size() != 0) {
            this.f3053d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<C0637e> it = this.f3053d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().c());
            } catch (JSONException unused) {
                W.e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        Q.a().f3002a.getClass();
        if (string.length() > 5242880) {
            W.e("hmsSdk", "this failed data is too long,can not writing it");
            this.f3053d = null;
            return;
        }
        W.d("data send failed, write to cache file...reqID:" + str);
        C0642j.e(AbstractC0635c.s(), "cached_v2_1", strE, string);
        C0642j.c(AbstractC0635c.s(), "backup_event", AbstractC0635c.f(str2, str3, str));
    }
}
