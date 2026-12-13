package e7;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public String f11718a;

    /* renamed from: b, reason: collision with root package name */
    public List f11719b;

    /* renamed from: c, reason: collision with root package name */
    public Map f11720c;

    public static L a(ArrayList arrayList) {
        L l = new L();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"providerId\" is null.");
        }
        l.f11718a = str;
        l.f11719b = (List) arrayList.get(1);
        l.f11720c = (Map) arrayList.get(2);
        return l;
    }
}
