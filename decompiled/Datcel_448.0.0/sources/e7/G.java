package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public Boolean f11698a;

    /* renamed from: b, reason: collision with root package name */
    public String f11699b;

    /* renamed from: c, reason: collision with root package name */
    public String f11700c;

    /* renamed from: d, reason: collision with root package name */
    public String f11701d;

    /* renamed from: e, reason: collision with root package name */
    public Boolean f11702e;

    public static G a(ArrayList arrayList) {
        G g2 = new G();
        Boolean bool = (Boolean) arrayList.get(0);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"appVerificationDisabledForTesting\" is null.");
        }
        g2.f11698a = bool;
        g2.f11699b = (String) arrayList.get(1);
        g2.f11700c = (String) arrayList.get(2);
        g2.f11701d = (String) arrayList.get(3);
        g2.f11702e = (Boolean) arrayList.get(4);
        return g2;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f11698a);
        arrayList.add(this.f11699b);
        arrayList.add(this.f11700c);
        arrayList.add(this.f11701d);
        arrayList.add(this.f11702e);
        return arrayList;
    }
}
