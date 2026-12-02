package u1;

import M1.T;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import v1.C1830c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1790y {

    /* renamed from: b, reason: collision with root package name */
    public static SharedPreferences f13476b;

    /* renamed from: a, reason: collision with root package name */
    public static final C1790y f13475a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f13477c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f13478d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f13479e = new ConcurrentHashMap();

    public final HashMap a() {
        ConcurrentHashMap concurrentHashMap = f13479e;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            CopyOnWriteArraySet copyOnWriteArraySet = C1830c.f13695d;
            HashSet hashSet = new HashSet();
            Iterator it = C1830c.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((C1830c) it.next()).b());
            }
            for (String str : concurrentHashMap.keySet()) {
                if (hashSet.contains(str)) {
                    hashMap.put(str, concurrentHashMap.get(str));
                }
            }
            return hashMap;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final synchronized void b() {
        if (R1.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f13477c;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(t1.s.a());
            G5.i.e("getDefaultSharedPreferen….getApplicationContext())", defaultSharedPreferences);
            f13476b = defaultSharedPreferences;
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences = f13476b;
            if (sharedPreferences != null) {
                String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
                if (string2 == null) {
                    string2 = "";
                }
                f13478d.putAll(T.B(string));
                f13479e.putAll(T.B(string2));
                atomicBoolean.set(true);
                return;
            }
            G5.i.i("sharedPreferences");
            throw null;
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }

    public final String c(String str, String str2) {
        String str3;
        int i6;
        boolean z3;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i7 = 0;
            boolean z4 = false;
            while (i7 <= length) {
                if (!z4) {
                    i6 = i7;
                } else {
                    i6 = length;
                }
                if (G5.i.g(str2.charAt(i6), 32) <= 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z4) {
                    if (!z3) {
                        z4 = true;
                    } else {
                        i7++;
                    }
                } else {
                    if (!z3) {
                        break;
                    }
                    length--;
                }
            }
            String lowerCase = str2.subSequence(i7, length + 1).toString().toLowerCase();
            G5.i.e("this as java.lang.String).toLowerCase()", lowerCase);
            if ("em".equals(str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e("y", "Setting email failure: this is not a valid email address");
                    return "";
                }
            } else {
                if ("ph".equals(str)) {
                    Pattern compile = Pattern.compile("[^0-9]");
                    G5.i.e("compile(...)", compile);
                    String replaceAll = compile.matcher(lowerCase).replaceAll("");
                    G5.i.e("replaceAll(...)", replaceAll);
                    return replaceAll;
                }
                if ("ge".equals(str)) {
                    if (lowerCase.length() <= 0) {
                        str3 = "";
                    } else {
                        str3 = lowerCase.substring(0, 1);
                        G5.i.e("this as java.lang.String…ing(startIndex, endIndex)", str3);
                    }
                    if (!"f".equals(str3) && !"m".equals(str3)) {
                        Log.e("y", "Setting gender failure: the supported value for gender is f or m");
                        return "";
                    }
                    return str3;
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
