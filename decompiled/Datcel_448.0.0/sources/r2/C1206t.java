package r2;

import J2.N;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;
import s2.C1235c;

/* renamed from: r2.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1206t {

    /* renamed from: b, reason: collision with root package name */
    public static SharedPreferences f15716b;

    /* renamed from: a, reason: collision with root package name */
    public static final C1206t f15715a = new C1206t();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f15717c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f15718d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f15719e = new ConcurrentHashMap();

    public final HashMap a() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            CopyOnWriteArraySet copyOnWriteArraySet = C1235c.f15979d;
            HashSet hashSet = new HashSet();
            Iterator it = C1235c.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((C1235c) it.next()).b());
            }
            ConcurrentHashMap concurrentHashMap = f15719e;
            for (String str : concurrentHashMap.keySet()) {
                if (hashSet.contains(str)) {
                    hashMap.put(str, concurrentHashMap.get(str));
                }
            }
            return hashMap;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final synchronized void b() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f15717c;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(q2.s.a());
            kotlin.jvm.internal.k.e(defaultSharedPreferences, "getDefaultSharedPreferen….getApplicationContext())");
            f15716b = defaultSharedPreferences;
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", StringUtils.EMPTY);
            if (string == null) {
                string = StringUtils.EMPTY;
            }
            SharedPreferences sharedPreferences = f15716b;
            if (sharedPreferences == null) {
                kotlin.jvm.internal.k.k("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", StringUtils.EMPTY);
            if (string2 == null) {
                string2 = StringUtils.EMPTY;
            }
            f15718d.putAll(N.F(string));
            f15719e.putAll(N.F(string2));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final String c(String str, String str2) {
        String str3;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i9 = 0;
            boolean z8 = false;
            while (i9 <= length) {
                boolean z9 = kotlin.jvm.internal.k.h(str2.charAt(!z8 ? i9 : length), 32) <= 0;
                if (z8) {
                    if (!z9) {
                        break;
                    }
                    length--;
                } else if (z9) {
                    i9++;
                } else {
                    z8 = true;
                }
            }
            String lowerCase = str2.subSequence(i9, length + 1).toString().toLowerCase();
            kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase()");
            if ("em".equals(str)) {
                if (!Patterns.EMAIL_ADDRESS.matcher(lowerCase).matches()) {
                    Log.e("t", "Setting email failure: this is not a valid email address");
                    return StringUtils.EMPTY;
                }
            } else {
                if ("ph".equals(str)) {
                    Pattern compile = Pattern.compile("[^0-9]");
                    kotlin.jvm.internal.k.e(compile, "compile(...)");
                    String replaceAll = compile.matcher(lowerCase).replaceAll(StringUtils.EMPTY);
                    kotlin.jvm.internal.k.e(replaceAll, "replaceAll(...)");
                    return replaceAll;
                }
                if ("ge".equals(str)) {
                    if (lowerCase.length() > 0) {
                        str3 = lowerCase.substring(0, 1);
                        kotlin.jvm.internal.k.e(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                    } else {
                        str3 = StringUtils.EMPTY;
                    }
                    if (!"f".equals(str3) && !"m".equals(str3)) {
                        Log.e("t", "Setting gender failure: the supported value for gender is f or m");
                        return StringUtils.EMPTY;
                    }
                    return str3;
                }
            }
            return lowerCase;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
