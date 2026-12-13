package z5;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final SharedPreferences f18061a;

    public g(Context context, String str) {
        this.f18061a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public final synchronized void a() {
        try {
            long j9 = this.f18061a.getLong("fire-count", 0L);
            String str = StringUtils.EMPTY;
            String str2 = null;
            for (Map.Entry<String, ?> entry : this.f18061a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str3 : (Set) entry.getValue()) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = entry.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f18061a.getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            this.f18061a.edit().putStringSet(str, hashSet).putLong("fire-count", j9 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            SharedPreferences.Editor edit = this.f18061a.edit();
            int i9 = 0;
            for (Map.Entry<String, ?> entry : this.f18061a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String d4 = d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(d4)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(d4);
                        i9++;
                        edit.putStringSet(key, hashSet);
                    } else {
                        edit.remove(key);
                    }
                }
            }
            if (i9 == 0) {
                edit.remove("fire-count");
            } else {
                edit.putLong("fire-count", i9);
            }
            edit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList c() {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f18061a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C1560a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                this.f18061a.edit().putLong("fire-global", currentTimeMillis).commit();
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized String d(long j9) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j9)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j9));
    }

    public final synchronized String e(String str) {
        for (Map.Entry<String, ?> entry : this.f18061a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    public final synchronized void f(String str) {
        try {
            String e9 = e(str);
            if (e9 == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f18061a.getStringSet(e9, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f18061a.edit().remove(e9).commit();
            } else {
                this.f18061a.edit().putStringSet(e9, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean g(long j9) {
        if (!this.f18061a.contains("fire-global")) {
            this.f18061a.edit().putLong("fire-global", j9).commit();
            return true;
        }
        long j10 = this.f18061a.getLong("fire-global", -1L);
        synchronized (this) {
            if (d(j10).equals(d(j9))) {
                return false;
            }
            this.f18061a.edit().putLong("fire-global", j9).commit();
            return true;
        }
    }

    public final synchronized void h(String str, long j9) {
        String d4 = d(j9);
        if (this.f18061a.getString("last-used-date", StringUtils.EMPTY).equals(d4)) {
            String e9 = e(d4);
            if (e9 == null) {
                return;
            }
            if (e9.equals(str)) {
                return;
            }
            i(str, d4);
            return;
        }
        long j10 = this.f18061a.getLong("fire-count", 0L);
        if (j10 + 1 == 30) {
            a();
            j10 = this.f18061a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f18061a.getStringSet(str, new HashSet()));
        hashSet.add(d4);
        this.f18061a.edit().putStringSet(str, hashSet).putLong("fire-count", j10 + 1).putString("last-used-date", d4).commit();
    }

    public final synchronized void i(String str, String str2) {
        f(str2);
        HashSet hashSet = new HashSet(this.f18061a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f18061a.edit().putStringSet(str, hashSet).commit();
    }
}
