package e7;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public String f11742a;

    /* renamed from: b, reason: collision with root package name */
    public String f11743b;

    /* renamed from: c, reason: collision with root package name */
    public Boolean f11744c;

    /* renamed from: d, reason: collision with root package name */
    public Boolean f11745d;

    public static Q a(ArrayList arrayList) {
        Q q4 = new Q();
        q4.f11742a = (String) arrayList.get(0);
        q4.f11743b = (String) arrayList.get(1);
        Boolean bool = (Boolean) arrayList.get(2);
        if (bool == null) {
            throw new IllegalStateException("Nonnull field \"displayNameChanged\" is null.");
        }
        q4.f11744c = bool;
        Boolean bool2 = (Boolean) arrayList.get(3);
        if (bool2 == null) {
            throw new IllegalStateException("Nonnull field \"photoUrlChanged\" is null.");
        }
        q4.f11745d = bool2;
        return q4;
    }
}
