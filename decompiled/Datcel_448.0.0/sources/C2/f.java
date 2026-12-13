package C2;

import J2.C0094v;
import J2.C0097y;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.k;
import o4.AbstractC1032b;
import org.json.JSONArray;
import q2.s;
import x7.C1499h;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1066b;

    /* renamed from: d, reason: collision with root package name */
    public static HashSet f1068d;

    /* renamed from: a, reason: collision with root package name */
    public static final f f1065a = new f();

    /* renamed from: c, reason: collision with root package name */
    public static final C1499h f1067c = AbstractC1032b.D(e.f1064a);

    public static final void b(Bundle bundle) {
        if (O2.a.b(f.class)) {
            return;
        }
        try {
            if (f1066b && bundle != null && !bundle.isEmpty() && f1068d != null) {
                ArrayList arrayList = new ArrayList();
                Set<String> keySet = bundle.keySet();
                k.e(keySet, "parameters.keySet()");
                for (String param : keySet) {
                    HashSet hashSet = f1068d;
                    k.c(hashSet);
                    if (!hashSet.contains(param)) {
                        k.e(param, "param");
                        arrayList.add(param);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
                bundle.putString("pm", "1");
            }
        } catch (Throwable th) {
            O2.a.a(th, f.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0048 A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:4:0x0007, B:9:0x0013, B:14:0x0048, B:22:0x005a, B:23:0x005e, B:38:0x0042, B:28:0x0020, B:31:0x0027, B:33:0x0032, B:18:0x004f), top: B:3:0x0007, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        HashSet hashSet;
        if (O2.a.b(this)) {
            return;
        }
        try {
            C0094v k2 = C0097y.k(s.b(), false);
            if (k2 == null) {
                return;
            }
            JSONArray jSONArray = k2.m;
            HashSet hashSet2 = null;
            if (!O2.a.b(this) && jSONArray != null) {
                try {
                } catch (Throwable th) {
                    O2.a.a(th, this);
                }
                if (jSONArray.length() != 0) {
                    hashSet = new HashSet();
                    int length = jSONArray.length();
                    for (int i9 = 0; i9 < length; i9++) {
                        String string = jSONArray.getString(i9);
                        k.e(string, "jsonArray.getString(i)");
                        hashSet.add(string);
                    }
                    if (hashSet == null) {
                        if (!O2.a.b(this)) {
                            try {
                                hashSet2 = (HashSet) f1067c.getValue();
                            } catch (Throwable th2) {
                                O2.a.a(th2, this);
                            }
                        }
                        hashSet = hashSet2;
                    }
                    f1068d = hashSet;
                }
            }
            hashSet = null;
            if (hashSet == null) {
            }
            f1068d = hashSet;
        } catch (Throwable th3) {
            O2.a.a(th3, this);
        }
    }

    public final boolean c(Bundle bundle) {
        if (O2.a.b(this) || bundle == null) {
            return false;
        }
        try {
            if (bundle.containsKey("pm")) {
                if (k.a(bundle.get("pm"), "1")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return false;
        }
    }
}
