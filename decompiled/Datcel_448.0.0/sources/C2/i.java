package C2;

import J2.N;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.k;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1077b;

    /* renamed from: a, reason: collision with root package name */
    public static final i f1076a = new i();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f1078c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f1079d = new HashMap();

    public static final void b(Bundle bundle) {
        boolean z8;
        if (O2.a.b(i.class)) {
            return;
        }
        try {
            if (f1077b && bundle != null) {
                ArrayList arrayList = new ArrayList();
                for (String key : bundle.keySet()) {
                    String valueOf = String.valueOf(bundle.get(key));
                    HashMap hashMap = f1078c;
                    boolean z9 = true;
                    boolean z10 = hashMap.get(key) != null;
                    HashMap hashMap2 = f1079d;
                    boolean z11 = hashMap2.get(key) != null;
                    if (z10 || z11) {
                        i iVar = f1076a;
                        Set<String> set = (Set) hashMap.get(key);
                        if (!O2.a.b(iVar) && set != null) {
                            try {
                                if (!set.isEmpty()) {
                                    for (String pattern : set) {
                                        k.f(pattern, "pattern");
                                        Pattern compile = Pattern.compile(pattern);
                                        k.e(compile, "compile(...)");
                                        if (compile.matcher(valueOf).matches()) {
                                            z8 = true;
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                O2.a.a(th, iVar);
                            }
                        }
                        z8 = false;
                        Set<String> set2 = (Set) hashMap2.get(key);
                        if (!O2.a.b(iVar) && set2 != null) {
                            try {
                                if (!set2.isEmpty()) {
                                    for (String str : set2) {
                                        Locale locale = Locale.ROOT;
                                        String lowerCase = str.toLowerCase(locale);
                                        k.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        String lowerCase2 = valueOf.toLowerCase(locale);
                                        k.e(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                                        if (lowerCase.equals(lowerCase2)) {
                                            break;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                O2.a.a(th2, iVar);
                            }
                        }
                        z9 = false;
                        if (!z8 && !z9) {
                            k.e(key, "key");
                            arrayList.add(key);
                        }
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bundle.remove((String) it.next());
                }
            }
        } catch (Throwable th3) {
            O2.a.a(th3, i.class);
        }
    }

    public final void a(JSONArray jSONArray) {
        HashSet hashSet;
        HashMap hashMap = f1078c;
        HashMap hashMap2 = f1079d;
        if (O2.a.b(this) || jSONArray == null) {
            return;
        }
        try {
            if (f1077b) {
                return;
            }
            int length = jSONArray.length();
            for (int i9 = 0; i9 < length; i9++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i9);
                String string = jSONObject.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR);
                if (string != null && string.length() != 0) {
                    try {
                        JSONArray jSONArray2 = jSONObject.getJSONArray(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR);
                        int length2 = jSONArray2.length();
                        for (int i10 = 0; i10 < length2; i10++) {
                            boolean z8 = jSONArray2.getJSONObject(i10).getBoolean("require_exact_match");
                            JSONArray jSONArray3 = jSONArray2.getJSONObject(i10).getJSONArray("potential_matches");
                            HashSet hashSet2 = null;
                            if (!O2.a.b(this)) {
                                try {
                                    try {
                                        hashSet = N.f(jSONArray3);
                                        if (hashSet == null) {
                                            hashSet = new HashSet();
                                        }
                                    } catch (Exception unused) {
                                        hashSet = new HashSet();
                                    }
                                    hashSet2 = hashSet;
                                } catch (Throwable th) {
                                    O2.a.a(th, this);
                                }
                            }
                            if (z8) {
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
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }
}
