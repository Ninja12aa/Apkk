package com.onesignal;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.HandlerThread;
import com.onesignal.w3;
import java.util.HashMap;
import java.util.Set;

/* loaded from: classes3.dex */
abstract class h4 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f25168a = w3.class.getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    static HashMap f25169b;

    /* renamed from: c, reason: collision with root package name */
    public static a f25170c;

    public static class a extends HandlerThread {

        /* renamed from: a, reason: collision with root package name */
        private Handler f25171a;

        /* renamed from: b, reason: collision with root package name */
        private long f25172b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f25173c;

        /* renamed from: com.onesignal.h4$a$a, reason: collision with other inner class name */
        class RunnableC0177a implements Runnable {
            RunnableC0177a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
            }
        }

        a(String str) {
            super(str);
            this.f25172b = 0L;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            for (String str : h4.f25169b.keySet()) {
                SharedPreferences.Editor edit = h4.e(str).edit();
                HashMap hashMap = (HashMap) h4.f25169b.get(str);
                synchronized (hashMap) {
                    try {
                        for (String str2 : hashMap.keySet()) {
                            Object obj = hashMap.get(str2);
                            if (obj instanceof String) {
                                edit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                edit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                edit.putInt(str2, ((Integer) obj).intValue());
                            } else if (obj instanceof Long) {
                                edit.putLong(str2, ((Long) obj).longValue());
                            } else if (obj instanceof Set) {
                                edit.putStringSet(str2, (Set) obj);
                            } else if (obj == null) {
                                edit.remove(str2);
                            }
                        }
                        hashMap.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                edit.apply();
            }
            this.f25172b = w3.z0().getCurrentTimeMillis();
        }

        private synchronized void d() {
            try {
                Handler handler = this.f25171a;
                if (handler == null) {
                    return;
                }
                handler.removeCallbacksAndMessages(null);
                if (this.f25172b == 0) {
                    this.f25172b = w3.z0().getCurrentTimeMillis();
                }
                long currentTimeMillis = (this.f25172b - w3.z0().getCurrentTimeMillis()) + 200;
                this.f25171a.postDelayed(new RunnableC0177a(), currentTimeMillis);
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void e() {
            if (w3.f25638b == null) {
                return;
            }
            f();
            d();
        }

        private void f() {
            if (this.f25173c) {
                return;
            }
            start();
            this.f25173c = true;
        }

        @Override // android.os.HandlerThread
        protected void onLooperPrepared() {
            super.onLooperPrepared();
            this.f25171a = new Handler(getLooper());
            d();
        }
    }

    static {
        h();
    }

    private static Object a(String str, String str2, Class cls, Object obj) {
        HashMap hashMap = (HashMap) f25169b.get(str);
        synchronized (hashMap) {
            try {
                if (cls.equals(Object.class) && hashMap.containsKey(str2)) {
                    return Boolean.TRUE;
                }
                Object obj2 = hashMap.get(str2);
                if (obj2 == null && !hashMap.containsKey(str2)) {
                    SharedPreferences e10 = e(str);
                    if (e10 == null) {
                        return obj;
                    }
                    if (cls.equals(String.class)) {
                        return e10.getString(str2, (String) obj);
                    }
                    if (cls.equals(Boolean.class)) {
                        return Boolean.valueOf(e10.getBoolean(str2, ((Boolean) obj).booleanValue()));
                    }
                    if (cls.equals(Integer.class)) {
                        return Integer.valueOf(e10.getInt(str2, ((Integer) obj).intValue()));
                    }
                    if (cls.equals(Long.class)) {
                        return Long.valueOf(e10.getLong(str2, ((Long) obj).longValue()));
                    }
                    if (cls.equals(Set.class)) {
                        return e10.getStringSet(str2, (Set) obj);
                    }
                    if (cls.equals(Object.class)) {
                        return Boolean.valueOf(e10.contains(str2));
                    }
                    return null;
                }
                return obj2;
            } finally {
            }
        }
    }

    static boolean b(String str, String str2, boolean z10) {
        return ((Boolean) a(str, str2, Boolean.class, Boolean.valueOf(z10))).booleanValue();
    }

    static int c(String str, String str2, int i10) {
        return ((Integer) a(str, str2, Integer.class, Integer.valueOf(i10))).intValue();
    }

    static long d(String str, String str2, long j10) {
        return ((Long) a(str, str2, Long.class, Long.valueOf(j10))).longValue();
    }

    static synchronized SharedPreferences e(String str) {
        synchronized (h4.class) {
            Context context = w3.f25638b;
            if (context != null) {
                return context.getSharedPreferences(str, 0);
            }
            w3.b(w3.w.WARN, "OneSignal.appContext null, could not read " + str + " from getSharedPreferences.", new Throwable());
            return null;
        }
    }

    static String f(String str, String str2, String str3) {
        return (String) a(str, str2, String.class, str3);
    }

    public static Set g(String str, String str2, Set set) {
        return (Set) a(str, str2, Set.class, set);
    }

    public static void h() {
        HashMap hashMap = new HashMap();
        f25169b = hashMap;
        hashMap.put(f25168a, new HashMap());
        f25169b.put("GTPlayerPurchases", new HashMap());
        f25169b.put("OneSignalTriggers", new HashMap());
        f25170c = new a("OSH_WritePrefs");
    }

    private static void i(String str, String str2, Object obj) {
        HashMap hashMap = (HashMap) f25169b.get(str);
        synchronized (hashMap) {
            hashMap.put(str2, obj);
        }
        o();
    }

    public static void j(String str, String str2, boolean z10) {
        i(str, str2, Boolean.valueOf(z10));
    }

    public static void k(String str, String str2, int i10) {
        i(str, str2, Integer.valueOf(i10));
    }

    public static void l(String str, String str2, long j10) {
        i(str, str2, Long.valueOf(j10));
    }

    public static void m(String str, String str2, String str3) {
        i(str, str2, str3);
    }

    public static void n(String str, String str2, Set set) {
        i(str, str2, set);
    }

    public static void o() {
        f25170c.e();
    }
}
