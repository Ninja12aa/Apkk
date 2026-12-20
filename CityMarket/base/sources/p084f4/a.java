package p084f4;

import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p051d3.m;

/* JADX INFO: compiled from: IamConversionUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            p099g4.a aVar = (p099g4.a) it.next();
            HashMap map = new HashMap();
            map.put("campaignId", aVar.f27504a);
            map.put("buttonId", aVar.f27505b);
            map.put(Constants.TIMESTAMP, m.a(aVar.f27506c));
            arrayList.add(map);
        }
        return arrayList;
    }
}
