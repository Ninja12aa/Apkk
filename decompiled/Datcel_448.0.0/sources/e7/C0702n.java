package e7;

import java.util.ArrayList;

/* renamed from: e7.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0702n {

    /* renamed from: a, reason: collision with root package name */
    public String f11806a;

    /* renamed from: b, reason: collision with root package name */
    public String f11807b;

    /* renamed from: c, reason: collision with root package name */
    public String f11808c;

    public static C0702n a(ArrayList arrayList) {
        C0702n c0702n = new C0702n();
        String str = (String) arrayList.get(0);
        if (str == null) {
            throw new IllegalStateException("Nonnull field \"appName\" is null.");
        }
        c0702n.f11806a = str;
        c0702n.f11807b = (String) arrayList.get(1);
        c0702n.f11808c = (String) arrayList.get(2);
        return c0702n;
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(this.f11806a);
        arrayList.add(this.f11807b);
        arrayList.add(this.f11808c);
        return arrayList;
    }
}
