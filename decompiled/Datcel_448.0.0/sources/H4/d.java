package H4;

import D4.B;
import N4.r0;
import com.google.crypto.tink.internal.m;
import com.google.crypto.tink.internal.n;
import com.google.crypto.tink.internal.w;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final n f2848a;

    /* renamed from: b, reason: collision with root package name */
    public static final m f2849b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.e f2850c;

    /* renamed from: d, reason: collision with root package name */
    public static final com.google.crypto.tink.internal.c f2851d;

    /* renamed from: e, reason: collision with root package name */
    public static final Map f2852e;

    static {
        P4.a b9 = w.b("type.googleapis.com/google.crypto.tink.AesSivKey");
        f2848a = new n(c.class);
        f2849b = new m(b9);
        f2850c = new com.google.crypto.tink.internal.e(a.class);
        f2851d = new com.google.crypto.tink.internal.c(b9, new B(7));
        HashMap hashMap = new HashMap();
        b bVar = b.f2844d;
        r0 r0Var = r0.RAW;
        hashMap.put(bVar, r0Var);
        b bVar2 = b.f2842b;
        r0 r0Var2 = r0.TINK;
        hashMap.put(bVar2, r0Var2);
        b bVar3 = b.f2843c;
        r0 r0Var3 = r0.CRUNCHY;
        hashMap.put(bVar3, r0Var3);
        Collections.unmodifiableMap(hashMap);
        EnumMap enumMap = new EnumMap(r0.class);
        enumMap.put((EnumMap) r0Var, (r0) bVar);
        enumMap.put((EnumMap) r0Var2, (r0) bVar2);
        enumMap.put((EnumMap) r0Var3, (r0) bVar3);
        enumMap.put((EnumMap) r0.LEGACY, (r0) bVar3);
        f2852e = Collections.unmodifiableMap(enumMap);
    }
}
