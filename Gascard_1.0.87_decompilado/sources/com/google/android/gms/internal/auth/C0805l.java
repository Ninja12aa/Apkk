package com.google.android.gms.internal.auth;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.UserManager;
import android.util.Log;
import java.util.HashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0805l {

    /* renamed from: c, reason: collision with root package name */
    public static C0805l f6639c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f6640a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6641b;

    public C0805l() {
        this.f6640a = null;
        this.f6641b = null;
    }

    public Object a() {
        C0805l c0805l = (C0805l) this.f6640a;
        String str = (String) this.f6641b;
        ContentResolver contentResolver = ((Context) c0805l.f6640a).getContentResolver();
        Uri uri = AbstractC0796g.f6606a;
        synchronized (AbstractC0796g.class) {
            try {
                String str2 = null;
                if (AbstractC0796g.f6610e == null) {
                    AbstractC0796g.f6609d.set(false);
                    AbstractC0796g.f6610e = new HashMap(16, 1.0f);
                    AbstractC0796g.j = new Object();
                    contentResolver.registerContentObserver(AbstractC0796g.f6606a, true, new C0794f(null, 0));
                } else if (AbstractC0796g.f6609d.getAndSet(false)) {
                    AbstractC0796g.f6610e.clear();
                    AbstractC0796g.f6611f.clear();
                    AbstractC0796g.f6612g.clear();
                    AbstractC0796g.f6613h.clear();
                    AbstractC0796g.f6614i.clear();
                    AbstractC0796g.j = new Object();
                }
                Object obj = AbstractC0796g.j;
                if (AbstractC0796g.f6610e.containsKey(str)) {
                    String str3 = (String) AbstractC0796g.f6610e.get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                    return str2;
                }
                int length = AbstractC0796g.f6615k.length;
                Cursor query = contentResolver.query(AbstractC0796g.f6606a, null, null, new String[]{str}, null);
                if (query != null) {
                    try {
                        if (!query.moveToFirst()) {
                            synchronized (AbstractC0796g.class) {
                                try {
                                    if (obj == AbstractC0796g.j) {
                                        AbstractC0796g.f6610e.put(str, null);
                                    }
                                } finally {
                                }
                            }
                            return null;
                        }
                        String string = query.getString(1);
                        if (string != null && string.equals(null)) {
                            string = null;
                        }
                        synchronized (AbstractC0796g.class) {
                            try {
                                if (obj == AbstractC0796g.j) {
                                    AbstractC0796g.f6610e.put(str, string);
                                }
                            } finally {
                            }
                        }
                        if (string != null) {
                            return string;
                        }
                    } finally {
                        query.close();
                    }
                }
                return null;
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0040, code lost:
    
        if (r5.isUserRunning(android.os.Process.myUserHandle()) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0042, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005a, code lost:
    
        if (r6 == false) goto L59;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String b(String str) {
        Object a6;
        int i6;
        boolean z3;
        Context context = (Context) this.f6640a;
        if (context != null) {
            if (!AbstractC0798h.f6618b) {
                synchronized (AbstractC0798h.class) {
                    try {
                        if (!AbstractC0798h.f6618b) {
                            i6 = 1;
                            while (true) {
                                z3 = false;
                                if (i6 <= 2) {
                                    if (AbstractC0798h.f6617a == null) {
                                        AbstractC0798h.f6617a = (UserManager) context.getSystemService(UserManager.class);
                                    }
                                    UserManager userManager = AbstractC0798h.f6617a;
                                    if (userManager == null) {
                                        z3 = true;
                                        break;
                                    }
                                    if (userManager.isUserUnlocked()) {
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            if (z3) {
                                AbstractC0798h.f6617a = null;
                            }
                            if (z3) {
                                AbstractC0798h.f6618b = true;
                            }
                        }
                    } catch (NullPointerException e5) {
                        Log.w("DirectBootUtils", "Failed to check if user is unlocked.", e5);
                        AbstractC0798h.f6617a = null;
                        i6++;
                    } finally {
                    }
                }
            }
            try {
                try {
                    C0805l c0805l = new C0805l(this, str);
                    try {
                        a6 = c0805l.a();
                    } catch (SecurityException unused) {
                        long clearCallingIdentity = Binder.clearCallingIdentity();
                        try {
                            a6 = c0805l.a();
                        } finally {
                            Binder.restoreCallingIdentity(clearCallingIdentity);
                        }
                    }
                    return (String) a6;
                } catch (SecurityException e6) {
                    e = e6;
                    Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
                    return null;
                }
            } catch (IllegalStateException e7) {
                e = e7;
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
                return null;
            } catch (NullPointerException e8) {
                e = e8;
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e);
                return null;
            }
        }
        return null;
    }

    public /* synthetic */ C0805l(C0805l c0805l, String str) {
        this.f6640a = c0805l;
        this.f6641b = str;
    }

    public C0805l(Context context) {
        this.f6640a = context;
        C0794f c0794f = new C0794f(null, 1);
        this.f6641b = c0794f;
        context.getContentResolver().registerContentObserver(AbstractC0796g.f6606a, true, c0794f);
    }
}
