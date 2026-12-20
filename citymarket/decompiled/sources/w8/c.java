package w8;

import aa.k;
import com.google.maps.android.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import o9.p;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    private static final String f35457a = System.getProperty("line.separator");

    public static final String a() {
        return f35457a;
    }

    public static final String b(Object obj) {
        if (obj == null) {
            obj = BuildConfig.TRAVIS;
        }
        return "\t\t" + obj + f35457a;
    }

    public static final String c(Set set) {
        k.g(set, "receiver$0");
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(p.p(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(f35457a + "\t\t" + it.next());
        }
        sb2.append(arrayList);
        sb2.append(f35457a);
        return sb2.toString();
    }
}
