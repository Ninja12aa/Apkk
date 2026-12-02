package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import b4.h;
import j$.time.ZoneOffset;
import j$.time.format.DateTimeFormatter;
import j$.util.DateRetargetClass;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f10906a;

    public b(Context context, String str) {
        this.f10906a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    private synchronized void a() {
        try {
            long j6 = this.f10906a.getLong("fire-count", 0L);
            String str = "";
            String str2 = null;
            for (Map.Entry<String, ?> entry : this.f10906a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str3 : (Set) entry.getValue()) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = entry.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f10906a.getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            this.f10906a.edit().putStringSet(str, hashSet).putLong("fire-count", j6 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized String d(long j6) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j6)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j6));
    }

    private synchronized String e(String str) {
        for (Map.Entry<String, ?> entry : this.f10906a.getAll().entrySet()) {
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

    private synchronized void h(String str) {
        try {
            String e6 = e(str);
            if (e6 == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f10906a.getStringSet(e6, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f10906a.edit().remove(e6).commit();
            } else {
                this.f10906a.edit().putStringSet(e6, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b() {
        try {
            SharedPreferences.Editor edit = this.f10906a.edit();
            for (Map.Entry<String, ?> entry : this.f10906a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    edit.remove(entry.getKey());
                }
            }
            edit.remove("fire-count");
            edit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized List c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f10906a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    arrayList.add(h.a(entry.getKey(), new ArrayList((Set) entry.getValue())));
                }
            }
            l(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    synchronized boolean f(long j6, long j7) {
        return d(j6).equals(d(j7));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void g() {
        String d6 = d(System.currentTimeMillis());
        this.f10906a.edit().putString("last-used-date", d6).commit();
        h(d6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean i(long j6) {
        return j("fire-global", j6);
    }

    synchronized boolean j(String str, long j6) {
        if (this.f10906a.contains(str)) {
            if (!f(this.f10906a.getLong(str, -1L), j6)) {
                this.f10906a.edit().putLong(str, j6).commit();
                return true;
            }
            return false;
        }
        this.f10906a.edit().putLong(str, j6).commit();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void k(long j6, String str) {
        try {
            String d6 = d(j6);
            if (this.f10906a.getString("last-used-date", "").equals(d6)) {
                return;
            }
            long j7 = this.f10906a.getLong("fire-count", 0L);
            if (j7 + 1 == 30) {
                a();
                j7 = this.f10906a.getLong("fire-count", 0L);
            }
            HashSet hashSet = new HashSet(this.f10906a.getStringSet(str, new HashSet()));
            hashSet.add(d6);
            this.f10906a.edit().putStringSet(str, hashSet).putLong("fire-count", j7 + 1).putString("last-used-date", d6).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void l(long j6) {
        this.f10906a.edit().putLong("fire-global", j6).commit();
    }
}
