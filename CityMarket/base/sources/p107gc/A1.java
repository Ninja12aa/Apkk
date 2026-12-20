package p107gc;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public final class A1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet f27616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f27617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashSet f27618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f27619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet f27620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashSet f27621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashSet f27622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashSet f27623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashSet f27624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final HashSet f27625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashSet f27626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final HashSet f27627l;

    static {
        HashSet hashSet = new HashSet();
        f27616a = hashSet;
        HashSet hashSet2 = new HashSet();
        f27617b = hashSet2;
        HashSet hashSet3 = new HashSet();
        f27618c = hashSet3;
        HashSet hashSet4 = new HashSet();
        f27619d = hashSet4;
        HashSet hashSet5 = new HashSet();
        f27620e = hashSet5;
        HashSet hashSet6 = new HashSet();
        f27621f = hashSet6;
        HashSet hashSet7 = new HashSet();
        f27622g = hashSet7;
        HashSet hashSet8 = new HashSet();
        f27623h = hashSet8;
        HashSet hashSet9 = new HashSet();
        f27624i = hashSet9;
        HashSet hashSet10 = new HashSet();
        f27625j = hashSet10;
        HashSet hashSet11 = new HashSet();
        f27626k = hashSet11;
        HashSet hashSet12 = new HashSet();
        f27627l = hashSet12;
        HashMap map = new HashMap();
        hashSet.add("MD5");
        C4 c10 = f5.f28239b;
        hashSet.add(c10.f27645a);
        hashSet2.add("SHA1");
        hashSet2.add("SHA-1");
        C4 c11 = W2.f28064a;
        hashSet2.add(c11.f27645a);
        hashSet3.add("SHA224");
        hashSet3.add("SHA-224");
        C4 c12 = InterfaceC2834w2.f28465d;
        hashSet3.add(c12.f27645a);
        hashSet4.add("SHA256");
        hashSet4.add("SHA-256");
        C4 c13 = InterfaceC2834w2.f28462a;
        hashSet4.add(c13.f27645a);
        hashSet5.add("SHA384");
        hashSet5.add("SHA-384");
        C4 c14 = InterfaceC2834w2.f28463b;
        hashSet5.add(c14.f27645a);
        hashSet6.add("SHA512");
        hashSet6.add("SHA-512");
        C4 c15 = InterfaceC2834w2.f28464c;
        hashSet6.add(c15.f27645a);
        hashSet7.add("SHA512(224)");
        hashSet7.add("SHA-512(224)");
        C4 c16 = InterfaceC2834w2.f28466e;
        hashSet7.add(c16.f27645a);
        hashSet8.add("SHA512(256)");
        hashSet8.add("SHA-512(256)");
        C4 c17 = InterfaceC2834w2.f28467f;
        hashSet8.add(c17.f27645a);
        hashSet9.add("SHA3-224");
        C4 c18 = InterfaceC2834w2.f28468g;
        hashSet9.add(c18.f27645a);
        hashSet10.add("SHA3-256");
        C4 c19 = InterfaceC2834w2.f28469h;
        hashSet10.add(c19.f27645a);
        hashSet11.add("SHA3-384");
        C4 c20 = InterfaceC2834w2.f28470i;
        hashSet11.add(c20.f27645a);
        hashSet12.add("SHA3-512");
        C4 c21 = InterfaceC2834w2.f28471j;
        hashSet12.add(c21.f27645a);
        map.put("MD5", c10);
        map.put(c10.f27645a, c10);
        map.put("SHA1", c11);
        map.put("SHA-1", c11);
        map.put(c11.f27645a, c11);
        map.put("SHA224", c12);
        map.put("SHA-224", c12);
        map.put(c12.f27645a, c12);
        map.put("SHA256", c13);
        map.put("SHA-256", c13);
        map.put(c13.f27645a, c13);
        map.put("SHA384", c14);
        map.put("SHA-384", c14);
        map.put(c14.f27645a, c14);
        map.put("SHA512", c15);
        map.put("SHA-512", c15);
        map.put(c15.f27645a, c15);
        map.put("SHA512(224)", c16);
        map.put("SHA-512(224)", c16);
        map.put(c16.f27645a, c16);
        map.put("SHA512(256)", c17);
        map.put("SHA-512(256)", c17);
        map.put(c17.f27645a, c17);
        map.put("SHA3-224", c18);
        map.put(c18.f27645a, c18);
        map.put("SHA3-256", c19);
        map.put(c19.f27645a, c19);
        map.put("SHA3-384", c20);
        map.put(c20.f27645a, c20);
        map.put("SHA3-512", c21);
        map.put(c21.f27645a, c21);
    }

    public static E3 a(String str) {
        String strD = L.d(str);
        if (f27617b.contains(strD)) {
            return new P3();
        }
        if (f27616a.contains(strD)) {
            return new C2713c0();
        }
        if (f27618c.contains(strD)) {
            return new W3();
        }
        if (f27619d.contains(strD)) {
            return new C2723d4();
        }
        if (f27620e.contains(strD)) {
            return new C2765k4();
        }
        if (f27621f.contains(strD)) {
            return new A4();
        }
        if (f27622g.contains(strD)) {
            return new I4(224);
        }
        if (f27623h.contains(strD)) {
            return new I4(256);
        }
        if (f27624i.contains(strD)) {
            return new C2812s4(224);
        }
        if (f27625j.contains(strD)) {
            return new C2812s4(256);
        }
        if (f27626k.contains(strD)) {
            return new C2812s4(384);
        }
        if (f27627l.contains(strD)) {
            return new C2812s4(512);
        }
        return null;
    }

    public static boolean b(String str, String str2) {
        HashSet hashSet = f27617b;
        if (!hashSet.contains(str) || !hashSet.contains(str2)) {
            HashSet hashSet2 = f27618c;
            if (!hashSet2.contains(str) || !hashSet2.contains(str2)) {
                HashSet hashSet3 = f27619d;
                if (!hashSet3.contains(str) || !hashSet3.contains(str2)) {
                    HashSet hashSet4 = f27620e;
                    if (!hashSet4.contains(str) || !hashSet4.contains(str2)) {
                        HashSet hashSet5 = f27621f;
                        if (!hashSet5.contains(str) || !hashSet5.contains(str2)) {
                            HashSet hashSet6 = f27622g;
                            if (!hashSet6.contains(str) || !hashSet6.contains(str2)) {
                                HashSet hashSet7 = f27623h;
                                if (!hashSet7.contains(str) || !hashSet7.contains(str2)) {
                                    HashSet hashSet8 = f27624i;
                                    if (!hashSet8.contains(str) || !hashSet8.contains(str2)) {
                                        HashSet hashSet9 = f27625j;
                                        if (!hashSet9.contains(str) || !hashSet9.contains(str2)) {
                                            HashSet hashSet10 = f27626k;
                                            if (!hashSet10.contains(str) || !hashSet10.contains(str2)) {
                                                HashSet hashSet11 = f27627l;
                                                if (!hashSet11.contains(str) || !hashSet11.contains(str2)) {
                                                    HashSet hashSet12 = f27616a;
                                                    if (!hashSet12.contains(str) || !hashSet12.contains(str2)) {
                                                        return false;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
