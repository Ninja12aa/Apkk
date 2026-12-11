package io.flutter.plugins.sharedpreferences;

import C0.InterfaceC0053j;
import X2.AbstractC0300p;
import Y4.j;
import a5.o;
import android.content.Context;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.v;

/* loaded from: classes.dex */
public final class SharedPreferencesPluginKt {
    static final /* synthetic */ j[] $$delegatedProperties;
    public static final String DOUBLE_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu";
    public static final String JSON_LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!";
    public static final String LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu";
    public static final String SHARED_PREFERENCES_NAME = "FlutterSharedPreferences";
    public static final String TAG = "SharedPreferencesPlugin";
    private static final U4.a sharedPreferencesDataStore$delegate;

    static {
        p pVar = new p(SharedPreferencesPluginKt.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1);
        v.f10559a.getClass();
        $$delegatedProperties = new j[]{pVar};
        sharedPreferencesDataStore$delegate = AbstractC0300p.a(SHARED_PREFERENCES_NAME, null, null, 14);
    }

    public static final InterfaceC0053j getSharedPreferencesDataStore(Context context) {
        l.f(context, "<this>");
        return ((F0.b) sharedPreferencesDataStore$delegate).a(context, $$delegatedProperties[0]);
    }

    public static final boolean preferencesFilter(String key, Object obj, Set<String> set) {
        l.f(key, "key");
        return set == null ? (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double) : set.contains(key);
    }

    public static final Object transformPref(Object obj, SharedPreferencesListEncoder listEncoder) {
        l.f(listEncoder, "listEncoder");
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (!o.o(str, LIST_PREFIX)) {
            if (!o.o(str, DOUBLE_PREFIX)) {
                return obj;
            }
            String substring = str.substring(40);
            l.e(substring, "substring(...)");
            return Double.valueOf(Double.parseDouble(substring));
        }
        if (o.o(str, JSON_LIST_PREFIX)) {
            return obj;
        }
        String substring2 = str.substring(40);
        l.e(substring2, "substring(...)");
        List<String> decode = listEncoder.decode(substring2);
        l.c(decode);
        return decode;
    }
}
