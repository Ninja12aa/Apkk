package d0;

import B.E;
import D.C0079f;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f8443a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f8444b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f8445c;

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f8446d;

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f8447e;

    static {
        HashMap hashMap = new HashMap();
        f8443a = hashMap;
        HashMap hashMap2 = new HashMap();
        f8444b = hashMap2;
        HashMap hashMap3 = new HashMap();
        f8445c = hashMap3;
        HashMap hashMap4 = new HashMap();
        f8446d = hashMap4;
        HashMap hashMap5 = new HashMap();
        f8447e = hashMap5;
        hashMap.put(8, new HashSet(Collections.singletonList(8)));
        hashMap.put(10, new HashSet(Collections.singletonList(10)));
        hashMap.put(0, new HashSet(Arrays.asList(8, 10)));
        hashMap2.put(0, new HashSet(Arrays.asList(0, 1, 2, 3, 4)));
        hashMap2.put(1, new HashSet(Collections.singletonList(0)));
        hashMap2.put(2, new HashSet(Arrays.asList(1, 2, 3, 4)));
        hashMap2.put(3, new HashSet(Collections.singletonList(1)));
        hashMap2.put(4, new HashSet(Collections.singletonList(2)));
        hashMap2.put(5, new HashSet(Collections.singletonList(3)));
        hashMap2.put(6, new HashSet(Collections.singletonList(4)));
        hashMap3.put(8, 8);
        hashMap3.put(10, 10);
        hashMap4.put(0, 1);
        hashMap4.put(1, 3);
        hashMap4.put(2, 4);
        hashMap4.put(3, 5);
        hashMap4.put(4, 6);
        HashMap hashMap6 = new HashMap();
        E e6 = E.f71d;
        hashMap6.put(e6, 1);
        E e7 = E.f72e;
        hashMap6.put(e7, 2);
        E e8 = E.f73f;
        hashMap6.put(e8, 4096);
        E e9 = E.f74g;
        Integer valueOf = Integer.valueOf(UserMetadata.MAX_INTERNAL_KEY_SIZE);
        hashMap6.put(e9, valueOf);
        HashMap hashMap7 = new HashMap();
        hashMap7.put(e6, 1);
        hashMap7.put(e7, 2);
        hashMap7.put(e8, 4096);
        hashMap7.put(e9, valueOf);
        HashMap hashMap8 = new HashMap();
        hashMap8.put(e6, 1);
        hashMap8.put(e7, 4);
        hashMap8.put(e8, 4096);
        hashMap8.put(e9, 16384);
        HashMap hashMap9 = new HashMap();
        hashMap9.put(E.f75h, 256);
        hashMap9.put(E.f76i, 512);
        hashMap5.put("video/hevc", hashMap6);
        hashMap5.put("video/av01", hashMap7);
        hashMap5.put("video/x-vnd.on2.vp9", hashMap8);
        hashMap5.put("video/dolby-vision", hashMap9);
    }

    public static boolean a(C0079f c0079f, E e6) {
        Set set;
        int i5 = c0079f.f1097h;
        Set set2 = (Set) f8443a.get(Integer.valueOf(e6.f78b));
        return set2 != null && set2.contains(Integer.valueOf(i5)) && (set = (Set) f8444b.get(Integer.valueOf(e6.f77a))) != null && set.contains(Integer.valueOf(c0079f.j));
    }
}
