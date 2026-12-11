package D;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f989a = Collections.unmodifiableSet(EnumSet.of(EnumC0106t.f1171V, EnumC0106t.f1172W, EnumC0106t.f1173X, EnumC0106t.f1174Y));

    /* renamed from: b, reason: collision with root package name */
    public static final Set f990b = Collections.unmodifiableSet(EnumSet.of(EnumC0108u.f1179V, EnumC0108u.f1176S));

    /* renamed from: c, reason: collision with root package name */
    public static final Set f991c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f992d;

    static {
        EnumC0104s enumC0104s = EnumC0104s.f1165W;
        EnumC0104s enumC0104s2 = EnumC0104s.f1164V;
        EnumC0104s enumC0104s3 = EnumC0104s.f1161S;
        Set unmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC0104s, enumC0104s2, enumC0104s3));
        f991c = unmodifiableSet;
        EnumSet copyOf = EnumSet.copyOf((Collection) unmodifiableSet);
        copyOf.remove(enumC0104s2);
        copyOf.remove(enumC0104s3);
        f992d = Collections.unmodifiableSet(copyOf);
    }
}
