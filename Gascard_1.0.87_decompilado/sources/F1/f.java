package F1;

import M1.A;
import M1.D;
import O2.I7;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import s5.C1682j;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f958b;

    /* renamed from: d, reason: collision with root package name */
    public static HashSet f960d;

    /* renamed from: a, reason: collision with root package name */
    public static final f f957a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final C1682j f959c = I7.b(e.f956H);

    public static final void b(Bundle bundle) {
        if (!R1.a.b(f.class)) {
            try {
                if (f958b && bundle != null && !bundle.isEmpty() && f960d != null) {
                    ArrayList arrayList = new ArrayList();
                    Set<String> keySet = bundle.keySet();
                    G5.i.e("parameters.keySet()", keySet);
                    for (String str : keySet) {
                        HashSet hashSet = f960d;
                        G5.i.c(hashSet);
                        if (!hashSet.contains(str)) {
                            G5.i.e("param", str);
                            arrayList.add(str);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        bundle.remove((String) it.next());
                    }
                    bundle.putString("pm", "1");
                }
            } catch (Throwable th) {
                R1.a.a(th, f.class);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:4:0x0007, B:9:0x0013, B:14:0x0048, B:22:0x005a, B:23:0x005e, B:38:0x0042, B:28:0x0020, B:31:0x0027, B:33:0x0032, B:18:0x004f), top: B:3:0x0007, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        HashSet hashSet;
        if (!R1.a.b(this)) {
            try {
                A k6 = D.k(s.b(), false);
                if (k6 != null) {
                    JSONArray jSONArray = k6.f1976m;
                    HashSet hashSet2 = null;
                    if (!R1.a.b(this) && jSONArray != null) {
                        try {
                        } catch (Throwable th) {
                            R1.a.a(th, this);
                        }
                        if (jSONArray.length() != 0) {
                            hashSet = new HashSet();
                            int length = jSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                String string = jSONArray.getString(i6);
                                G5.i.e("jsonArray.getString(i)", string);
                                hashSet.add(string);
                            }
                            if (hashSet == null) {
                                if (!R1.a.b(this)) {
                                    try {
                                        hashSet2 = (HashSet) f959c.getValue();
                                    } catch (Throwable th2) {
                                        R1.a.a(th2, this);
                                    }
                                }
                                hashSet = hashSet2;
                            }
                            f960d = hashSet;
                        }
                    }
                    hashSet = null;
                    if (hashSet == null) {
                    }
                    f960d = hashSet;
                }
            } catch (Throwable th3) {
                R1.a.a(th3, this);
            }
        }
    }

    public final boolean c(Bundle bundle) {
        if (R1.a.b(this) || bundle == null) {
            return false;
        }
        try {
            if (bundle.containsKey("pm")) {
                if (G5.i.a(bundle.get("pm"), "1")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return false;
        }
    }
}
