package e7;

import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public String f11703a;

    /* renamed from: b, reason: collision with root package name */
    public Long f11704b;

    /* renamed from: c, reason: collision with root package name */
    public Long f11705c;

    /* renamed from: d, reason: collision with root package name */
    public Long f11706d;

    /* renamed from: e, reason: collision with root package name */
    public String f11707e;

    /* renamed from: f, reason: collision with root package name */
    public Map f11708f;

    /* renamed from: g, reason: collision with root package name */
    public String f11709g;

    public static H a(ArrayList arrayList) {
        Long valueOf;
        Long valueOf2;
        H h9 = new H();
        h9.f11703a = (String) arrayList.get(0);
        Object obj = arrayList.get(1);
        Long l = null;
        if (obj == null) {
            valueOf = null;
        } else {
            valueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
        }
        h9.f11704b = valueOf;
        Object obj2 = arrayList.get(2);
        if (obj2 == null) {
            valueOf2 = null;
        } else {
            valueOf2 = Long.valueOf(obj2 instanceof Integer ? ((Integer) obj2).intValue() : ((Long) obj2).longValue());
        }
        h9.f11705c = valueOf2;
        Object obj3 = arrayList.get(3);
        if (obj3 != null) {
            l = Long.valueOf(obj3 instanceof Integer ? ((Integer) obj3).intValue() : ((Long) obj3).longValue());
        }
        h9.f11706d = l;
        h9.f11707e = (String) arrayList.get(4);
        h9.f11708f = (Map) arrayList.get(5);
        h9.f11709g = (String) arrayList.get(6);
        return h9;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(this.f11703a);
        arrayList.add(this.f11704b);
        arrayList.add(this.f11705c);
        arrayList.add(this.f11706d);
        arrayList.add(this.f11707e);
        arrayList.add(this.f11708f);
        arrayList.add(this.f11709g);
        return arrayList;
    }
}
