package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public String f11710a;

    /* renamed from: b, reason: collision with root package name */
    public Double f11711b;

    /* renamed from: c, reason: collision with root package name */
    public String f11712c;

    /* renamed from: d, reason: collision with root package name */
    public String f11713d;

    /* renamed from: e, reason: collision with root package name */
    public String f11714e;

    public static I a(ArrayList arrayList) {
        I i9 = new I();
        i9.f11710a = (String) arrayList.get(0);
        Double d4 = (Double) arrayList.get(1);
        if (d4 == null) {
            throw new IllegalStateException("Nonnull field \"enrollmentTimestamp\" is null.");
        }
        i9.f11711b = d4;
        i9.f11712c = (String) arrayList.get(2);
        String str = (String) arrayList.get(3);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"uid\" is null.");
        }
        i9.f11713d = str;
        i9.f11714e = (String) arrayList.get(4);
        return i9;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(this.f11710a);
        arrayList.add(this.f11711b);
        arrayList.add(this.f11712c);
        arrayList.add(this.f11713d);
        arrayList.add(this.f11714e);
        return arrayList;
    }
}
