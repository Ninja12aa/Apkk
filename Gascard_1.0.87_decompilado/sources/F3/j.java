package F3;

import B.C0006d;
import O3.y;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import f5.C0973N;
import f5.C0976Q;
import io.flutter.plugin.editing.k;
import io.flutter.plugin.editing.l;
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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Object f994a;

    public j(Context context, String str) {
        this.f994a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public synchronized void a() {
        try {
            long j = ((SharedPreferences) this.f994a).getLong("fire-count", 0L);
            String str = "";
            String str2 = null;
            for (Map.Entry<String, ?> entry : ((SharedPreferences) this.f994a).getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str3 : (Set) entry.getValue()) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = entry.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(((SharedPreferences) this.f994a).getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            ((SharedPreferences) this.f994a).edit().putStringSet(str, hashSet).putLong("fire-count", j - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            SharedPreferences.Editor edit = ((SharedPreferences) this.f994a).edit();
            int i6 = 0;
            for (Map.Entry<String, ?> entry : ((SharedPreferences) this.f994a).getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String e5 = e(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(e5)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(e5);
                        i6++;
                        edit.putStringSet(key, hashSet);
                    } else {
                        edit.remove(key);
                    }
                }
            }
            if (i6 == 0) {
                edit.remove("fire-count");
            } else {
                edit.putLong("fire-count", i6);
            }
            edit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public void c(boolean z3) {
        AutofillManager autofillManager;
        if (Build.VERSION.SDK_INT >= 26 && (autofillManager = ((l) this.f994a).f7867c) != null) {
            if (z3) {
                autofillManager.commit();
            } else {
                autofillManager.cancel();
            }
        }
    }

    public synchronized ArrayList d() {
        try {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : ((SharedPreferences) this.f994a).getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(e(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                ((SharedPreferences) this.f994a).edit().putLong("fire-global", currentTimeMillis).commit();
            }
            return arrayList;
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized String e(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return DateRetargetClass.toInstant(new Date(j)).atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
    }

    public synchronized String f(String str) {
        for (Map.Entry<String, ?> entry : ((SharedPreferences) this.f994a).getAll().entrySet()) {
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

    public synchronized void g(String str) {
        try {
            String f2 = f(str);
            if (f2 == null) {
                return;
            }
            HashSet hashSet = new HashSet(((SharedPreferences) this.f994a).getStringSet(f2, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                ((SharedPreferences) this.f994a).edit().remove(f2).commit();
            } else {
                ((SharedPreferences) this.f994a).edit().putStringSet(f2, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void h(int i6, C0973N c0973n) {
        C0976Q c0976q;
        l lVar = (l) this.f994a;
        lVar.f();
        lVar.f7870f = c0973n;
        lVar.f7869e = new D3.b(i6, k.FRAMEWORK_CLIENT);
        lVar.f7872h.e(lVar);
        y yVar = c0973n.j;
        if (yVar != null) {
            c0976q = (C0976Q) yVar.f3286M;
        } else {
            c0976q = null;
        }
        lVar.f7872h = new io.flutter.plugin.editing.g(c0976q, lVar.f7865a);
        lVar.g(c0973n);
        lVar.f7873i = true;
        if (((k) lVar.f7869e.f748b) == k.VIRTUAL_DISPLAY_PLATFORM_VIEW) {
            lVar.f7879p = false;
        }
        lVar.f7876m = null;
        lVar.f7872h.a(lVar);
    }

    public void i(double d6, double d7, double[] dArr) {
        boolean z3;
        l lVar = (l) this.f994a;
        double[] dArr2 = new double[4];
        if (dArr[3] == 0.0d && dArr[7] == 0.0d && dArr[15] == 1.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        double d8 = dArr[12];
        double d9 = dArr[15];
        double d10 = d8 / d9;
        dArr2[1] = d10;
        dArr2[0] = d10;
        double d11 = dArr[13] / d9;
        dArr2[3] = d11;
        dArr2[2] = d11;
        C0006d c0006d = new C0006d(z3, dArr, dArr2);
        c0006d.e(d6, 0.0d);
        c0006d.e(d6, d7);
        c0006d.e(0.0d, d7);
        double d12 = lVar.f7865a.getContext().getResources().getDisplayMetrics().density;
        lVar.f7876m = new Rect((int) (dArr2[0] * d12), (int) (dArr2[2] * d12), (int) Math.ceil(dArr2[1] * d12), (int) Math.ceil(dArr2[3] * d12));
    }

    public void j(C0976Q c0976q) {
        C0976Q c0976q2;
        int i6;
        int i7;
        l lVar = (l) this.f994a;
        View view = lVar.f7865a;
        if (!lVar.f7873i && (c0976q2 = lVar.f7878o) != null && (i6 = c0976q2.f7535d) >= 0 && (i7 = c0976q2.f7536e) > i6) {
            int i8 = i7 - i6;
            int i9 = c0976q.f7536e;
            int i10 = c0976q.f7535d;
            boolean z3 = true;
            if (i8 == i9 - i10) {
                int i11 = 0;
                while (true) {
                    if (i11 < i8) {
                        if (c0976q2.f7532a.charAt(i11 + i6) != c0976q.f7532a.charAt(i11 + i10)) {
                            break;
                        } else {
                            i11++;
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                }
            }
            lVar.f7873i = z3;
        }
        lVar.f7878o = c0976q;
        lVar.f7872h.f(c0976q);
        if (lVar.f7873i) {
            lVar.f7866b.restartInput(view);
            lVar.f7873i = false;
        }
    }

    public void k(int i6, boolean z3) {
        l lVar = (l) this.f994a;
        View view = lVar.f7865a;
        if (z3) {
            view.requestFocus();
            lVar.f7869e = new D3.b(i6, k.VIRTUAL_DISPLAY_PLATFORM_VIEW);
            lVar.f7866b.restartInput(view);
            lVar.f7873i = false;
            return;
        }
        lVar.f7869e = new D3.b(i6, k.PHYSICAL_DISPLAY_PLATFORM_VIEW);
        lVar.j = null;
    }

    public synchronized boolean l(long j) {
        if (((SharedPreferences) this.f994a).contains("fire-global")) {
            long j6 = ((SharedPreferences) this.f994a).getLong("fire-global", -1L);
            synchronized (this) {
                if (!e(j6).equals(e(j))) {
                    ((SharedPreferences) this.f994a).edit().putLong("fire-global", j).commit();
                    return true;
                }
                return false;
            }
        }
        ((SharedPreferences) this.f994a).edit().putLong("fire-global", j).commit();
        return true;
    }

    public synchronized void m(String str, long j) {
        String e5 = e(j);
        if (((SharedPreferences) this.f994a).getString("last-used-date", "").equals(e5)) {
            String f2 = f(e5);
            if (f2 == null) {
                return;
            }
            if (f2.equals(str)) {
                return;
            }
            n(str, e5);
            return;
        }
        long j6 = ((SharedPreferences) this.f994a).getLong("fire-count", 0L);
        if (j6 + 1 == 30) {
            a();
            j6 = ((SharedPreferences) this.f994a).getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(((SharedPreferences) this.f994a).getStringSet(str, new HashSet()));
        hashSet.add(e5);
        ((SharedPreferences) this.f994a).edit().putStringSet(str, hashSet).putLong("fire-count", j6 + 1).putString("last-used-date", e5).commit();
    }

    public synchronized void n(String str, String str2) {
        g(str2);
        HashSet hashSet = new HashSet(((SharedPreferences) this.f994a).getStringSet(str, new HashSet()));
        hashSet.add(str2);
        ((SharedPreferences) this.f994a).edit().putStringSet(str, hashSet).commit();
    }

    public j(l lVar) {
        this.f994a = lVar;
    }
}
