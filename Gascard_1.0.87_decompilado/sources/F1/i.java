package F1;

import M1.T;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f969b;

    /* renamed from: a, reason: collision with root package name */
    public static final i f968a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f970c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f971d = new HashMap();

    public static final void b(Bundle bundle) {
        boolean z3;
        boolean z4;
        boolean z6;
        if (!R1.a.b(i.class)) {
            try {
                if (f969b && bundle != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str : bundle.keySet()) {
                        String valueOf = String.valueOf(bundle.get(str));
                        HashMap hashMap = f970c;
                        boolean z7 = false;
                        if (hashMap.get(str) != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        HashMap hashMap2 = f971d;
                        if (hashMap2.get(str) != null) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z3 || z4) {
                            i iVar = f968a;
                            Set<String> set = (Set) hashMap.get(str);
                            if (!R1.a.b(iVar) && set != null) {
                                try {
                                    if (!set.isEmpty()) {
                                        for (String str2 : set) {
                                            G5.i.f("pattern", str2);
                                            Pattern compile = Pattern.compile(str2);
                                            G5.i.e("compile(...)", compile);
                                            if (compile.matcher(valueOf).matches()) {
                                                z6 = true;
                                                break;
                                            }
                                        }
                                    }
                                } catch (Throwable th) {
                                    R1.a.a(th, iVar);
                                }
                            }
                            z6 = false;
                            Set set2 = (Set) hashMap2.get(str);
                            if (!R1.a.b(iVar) && set2 != null) {
                                try {
                                    if (!set2.isEmpty()) {
                                        Iterator it = set2.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                break;
                                            }
                                            String str3 = (String) it.next();
                                            Locale locale = Locale.ROOT;
                                            String lowerCase = str3.toLowerCase(locale);
                                            G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase);
                                            String lowerCase2 = valueOf.toLowerCase(locale);
                                            G5.i.e("this as java.lang.String).toLowerCase(Locale.ROOT)", lowerCase2);
                                            if (lowerCase.equals(lowerCase2)) {
                                                z7 = true;
                                                break;
                                            }
                                        }
                                    }
                                } catch (Throwable th2) {
                                    R1.a.a(th2, iVar);
                                }
                            }
                            if (!z6 && !z7) {
                                G5.i.e("key", str);
                                arrayList.add(str);
                            }
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        bundle.remove((String) it2.next());
                    }
                }
            } catch (Throwable th3) {
                R1.a.a(th3, i.class);
            }
        }
    }

    public final void a(JSONArray jSONArray) {
        HashSet hashSet;
        HashMap hashMap = f970c;
        HashMap hashMap2 = f971d;
        if (!R1.a.b(this) && jSONArray != null) {
            try {
                if (!f969b) {
                    int length = jSONArray.length();
                    for (int i6 = 0; i6 < length; i6++) {
                        JSONObject jSONObject = jSONArray.getJSONObject(i6);
                        String string = jSONObject.getString("key");
                        if (string != null && string.length() != 0) {
                            try {
                                JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                                int length2 = jSONArray2.length();
                                for (int i7 = 0; i7 < length2; i7++) {
                                    boolean z3 = jSONArray2.getJSONObject(i7).getBoolean("require_exact_match");
                                    JSONArray jSONArray3 = jSONArray2.getJSONObject(i7).getJSONArray("potential_matches");
                                    HashSet hashSet2 = null;
                                    if (!R1.a.b(this)) {
                                        try {
                                            try {
                                                hashSet = T.f(jSONArray3);
                                                if (hashSet == null) {
                                                    hashSet = new HashSet();
                                                }
                                            } catch (Exception unused) {
                                                hashSet = new HashSet();
                                            }
                                            hashSet2 = hashSet;
                                        } catch (Throwable th) {
                                            R1.a.a(th, this);
                                        }
                                    }
                                    if (z3) {
                                        HashSet hashSet3 = (HashSet) hashMap2.get(string);
                                        if (hashSet3 != null) {
                                            hashSet3.addAll(hashSet2);
                                            hashSet2 = hashSet3;
                                        }
                                        hashMap2.put(string, hashSet2);
                                    } else {
                                        HashSet hashSet4 = (HashSet) hashMap.get(string);
                                        if (hashSet4 != null) {
                                            hashSet4.addAll(hashSet2);
                                            hashSet2 = hashSet4;
                                        }
                                        hashMap.put(string, hashSet2);
                                    }
                                }
                            } catch (Exception unused2) {
                                hashMap2.remove(string);
                                hashMap.remove(string);
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }
}
