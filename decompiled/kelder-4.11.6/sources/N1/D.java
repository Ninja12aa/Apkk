package N1;

import H1.RunnableC0146c;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f2577a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f2578b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f2579c;

    /* renamed from: d, reason: collision with root package name */
    public static final Integer[] f2580d;

    static {
        D d4 = new D();
        f2577a = d4;
        f2578b = d4.a();
        ArrayList arrayList = null;
        if (!S1.a.b(d4)) {
            try {
                ArrayList a3 = G4.l.a(new B(0));
                a3.addAll(d4.a());
                arrayList = a3;
            } catch (Throwable th) {
                S1.a.a(d4, th);
            }
        }
        D d6 = f2577a;
        if (!S1.a.b(d6)) {
            try {
                HashMap hashMap = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new B(3));
                ArrayList arrayList3 = f2578b;
                hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                hashMap.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                S1.a.a(d6, th2);
            }
        }
        f2579c = new AtomicBoolean(false);
        f2580d = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if ((r3 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        return java.lang.Math.min(r4, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int b(java.util.TreeSet r8, int r9, int[] r10) {
        /*
            java.lang.Class<N1.D> r0 = N1.D.class
            boolean r1 = S1.a.b(r0)
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            r1 = -1
            if (r8 != 0) goto Le
            goto L52
        Le:
            int r3 = r10.length     // Catch: java.lang.Throwable -> L3c
            int r3 = r3 + (-1)
            java.util.Iterator r8 = r8.descendingIterator()     // Catch: java.lang.Throwable -> L3c
            r4 = r1
        L16:
            boolean r5 = r8.hasNext()     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L52
            java.lang.Object r5 = r8.next()     // Catch: java.lang.Throwable -> L3c
            java.lang.Integer r5 = (java.lang.Integer) r5     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = "fbAppVersion"
            kotlin.jvm.internal.l.e(r5, r6)     // Catch: java.lang.Throwable -> L3c
            int r6 = r5.intValue()     // Catch: java.lang.Throwable -> L3c
            int r4 = java.lang.Math.max(r4, r6)     // Catch: java.lang.Throwable -> L3c
        L2f:
            if (r3 < 0) goto L3e
            r6 = r10[r3]     // Catch: java.lang.Throwable -> L3c
            int r7 = r5.intValue()     // Catch: java.lang.Throwable -> L3c
            if (r6 <= r7) goto L3e
            int r3 = r3 + (-1)
            goto L2f
        L3c:
            r8 = move-exception
            goto L53
        L3e:
            if (r3 >= 0) goto L41
            goto L52
        L41:
            r6 = r10[r3]     // Catch: java.lang.Throwable -> L3c
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r5) goto L16
            int r3 = r3 % 2
            if (r3 != 0) goto L52
            int r8 = java.lang.Math.min(r4, r9)     // Catch: java.lang.Throwable -> L3c
            return r8
        L52:
            return r1
        L53:
            S1.a.a(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.D.b(java.util.TreeSet, int, int[]):int");
    }

    public static /* synthetic */ Intent d(B b2, String str, HashSet hashSet, String str2, boolean z2, int i5, String str3, String str4, boolean z6, String str5, boolean z7, int i6, boolean z8, boolean z9, String str6, String str7, String str8, boolean z10, String str9, int i7) {
        D d4 = f2577a;
        if (S1.a.b(D.class)) {
            return null;
        }
        try {
            return d4.c(b2, str, hashSet, str2, z2, i5, str3, str4, z6, str5, z7, i6, z8, z9, str6, str7, str8, (i7 & 524288) != 0 ? false : z10, (i7 & 2097152) != 0 ? null : str9);
        } catch (Throwable th) {
            S1.a.a(D.class, th);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[LOOP:0: B:7:0x0015->B:16:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.content.Intent e(android.content.Context r6) {
        /*
            java.lang.Class<N1.D> r0 = N1.D.class
            boolean r1 = S1.a.b(r0)
            r2 = 0
            if (r1 == 0) goto La
            goto L67
        La:
            java.lang.String r1 = "context"
            kotlin.jvm.internal.l.f(r6, r1)     // Catch: java.lang.Throwable -> L65
            java.util.ArrayList r1 = N1.D.f2578b     // Catch: java.lang.Throwable -> L65
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L65
        L15:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L65
            if (r3 == 0) goto L67
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L65
            N1.B r3 = (N1.B) r3     // Catch: java.lang.Throwable -> L65
            android.content.Intent r4 = new android.content.Intent     // Catch: java.lang.Throwable -> L65
            java.lang.String r5 = "com.facebook.platform.PLATFORM_SERVICE"
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L65
            java.lang.String r3 = r3.b()     // Catch: java.lang.Throwable -> L65
            android.content.Intent r3 = r4.setPackage(r3)     // Catch: java.lang.Throwable -> L65
            java.lang.String r4 = "android.intent.category.DEFAULT"
            android.content.Intent r3 = r3.addCategory(r4)     // Catch: java.lang.Throwable -> L65
            boolean r4 = S1.a.b(r0)     // Catch: java.lang.Throwable -> L65
            if (r4 == 0) goto L3e
        L3c:
            r3 = r2
            goto L62
        L3e:
            if (r3 != 0) goto L41
            goto L3c
        L41:
            android.content.pm.PackageManager r4 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L5d
            r5 = 0
            android.content.pm.ResolveInfo r4 = r4.resolveService(r3, r5)     // Catch: java.lang.Throwable -> L5d
            if (r4 != 0) goto L4d
            goto L3c
        L4d:
            android.content.pm.ServiceInfo r4 = r4.serviceInfo     // Catch: java.lang.Throwable -> L5d
            java.lang.String r4 = r4.packageName     // Catch: java.lang.Throwable -> L5d
            java.lang.String r5 = "resolveInfo.serviceInfo.packageName"
            kotlin.jvm.internal.l.e(r4, r5)     // Catch: java.lang.Throwable -> L5d
            boolean r4 = N1.AbstractC0171l.a(r6, r4)     // Catch: java.lang.Throwable -> L5d
            if (r4 != 0) goto L62
            goto L3c
        L5d:
            r3 = move-exception
            S1.a.a(r0, r3)     // Catch: java.lang.Throwable -> L65
            goto L3c
        L62:
            if (r3 == 0) goto L15
            return r3
        L65:
            r6 = move-exception
            goto L68
        L67:
            return r2
        L68:
            S1.a.a(r0, r6)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.D.e(android.content.Context):android.content.Intent");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046 A[Catch: all -> 0x008f, TryCatch #3 {all -> 0x008f, blocks: (B:6:0x000a, B:11:0x0046, B:13:0x0062, B:16:0x008b, B:23:0x0087, B:24:0x0091, B:26:0x0096, B:45:0x003f, B:18:0x006c, B:20:0x007e, B:30:0x0016, B:32:0x0020, B:34:0x0026, B:37:0x0037, B:39:0x003c, B:42:0x002f), top: B:5:0x000a, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.content.Intent f(android.content.Intent r8, android.os.Bundle r9, H1.q r10) {
        /*
            java.lang.Class<N1.D> r0 = N1.D.class
            boolean r1 = S1.a.b(r0)
            r2 = 0
            if (r1 == 0) goto La
            goto L45
        La:
            boolean r1 = S1.a.b(r0)     // Catch: java.lang.Throwable -> L8f
            java.lang.String r3 = "action_id"
            java.lang.String r4 = "com.facebook.platform.protocol.BRIDGE_ARGS"
            if (r1 == 0) goto L16
        L14:
            r1 = r2
            goto L43
        L16:
            int r1 = j(r8)     // Catch: java.lang.Throwable -> L2b
            boolean r1 = k(r1)     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L2f
            android.os.Bundle r1 = r8.getBundleExtra(r4)     // Catch: java.lang.Throwable -> L2b
            if (r1 == 0) goto L2d
            java.lang.String r1 = r1.getString(r3)     // Catch: java.lang.Throwable -> L2b
            goto L35
        L2b:
            r1 = move-exception
            goto L3f
        L2d:
            r1 = r2
            goto L35
        L2f:
            java.lang.String r1 = "com.facebook.platform.protocol.CALL_ID"
            java.lang.String r1 = r8.getStringExtra(r1)     // Catch: java.lang.Throwable -> L2b
        L35:
            if (r1 == 0) goto L14
            java.util.UUID r1 = java.util.UUID.fromString(r1)     // Catch: java.lang.Throwable -> L2b java.lang.IllegalArgumentException -> L3c
            goto L43
        L3c:
            H1.w r1 = H1.w.f1987a     // Catch: java.lang.Throwable -> L2b
            goto L14
        L3f:
            S1.a.a(r0, r1)     // Catch: java.lang.Throwable -> L8f
            goto L14
        L43:
            if (r1 != 0) goto L46
        L45:
            return r2
        L46:
            android.content.Intent r5 = new android.content.Intent     // Catch: java.lang.Throwable -> L8f
            r5.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r6 = "com.facebook.platform.protocol.PROTOCOL_VERSION"
            int r8 = j(r8)     // Catch: java.lang.Throwable -> L8f
            r5.putExtra(r6, r8)     // Catch: java.lang.Throwable -> L8f
            android.os.Bundle r8 = new android.os.Bundle     // Catch: java.lang.Throwable -> L8f
            r8.<init>()     // Catch: java.lang.Throwable -> L8f
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L8f
            r8.putString(r3, r1)     // Catch: java.lang.Throwable -> L8f
            if (r10 == 0) goto L91
            java.lang.String r1 = "error"
            boolean r3 = S1.a.b(r0)     // Catch: java.lang.Throwable -> L8f
            if (r3 == 0) goto L6c
        L6a:
            r3 = r2
            goto L8b
        L6c:
            android.os.Bundle r3 = new android.os.Bundle     // Catch: java.lang.Throwable -> L86
            r3.<init>()     // Catch: java.lang.Throwable -> L86
            java.lang.String r6 = "error_description"
            java.lang.String r7 = r10.toString()     // Catch: java.lang.Throwable -> L86
            r3.putString(r6, r7)     // Catch: java.lang.Throwable -> L86
            boolean r10 = r10 instanceof H1.s     // Catch: java.lang.Throwable -> L86
            if (r10 == 0) goto L8b
            java.lang.String r10 = "error_type"
            java.lang.String r6 = "UserCanceled"
            r3.putString(r10, r6)     // Catch: java.lang.Throwable -> L86
            goto L8b
        L86:
            r10 = move-exception
            S1.a.a(r0, r10)     // Catch: java.lang.Throwable -> L8f
            goto L6a
        L8b:
            r8.putBundle(r1, r3)     // Catch: java.lang.Throwable -> L8f
            goto L91
        L8f:
            r8 = move-exception
            goto L9c
        L91:
            r5.putExtra(r4, r8)     // Catch: java.lang.Throwable -> L8f
            if (r9 == 0) goto L9b
            java.lang.String r8 = "com.facebook.platform.protocol.RESULT_ARGS"
            r5.putExtra(r8, r9)     // Catch: java.lang.Throwable -> L8f
        L9b:
            return r5
        L9c:
            S1.a.a(r0, r8)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.D.f(android.content.Intent, android.os.Bundle, H1.q):android.content.Intent");
    }

    public static final Bundle i(Intent intent) {
        if (S1.a.b(D.class)) {
            return null;
        }
        try {
            return !k(j(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            S1.a.a(D.class, th);
            return null;
        }
    }

    public static final int j(Intent intent) {
        if (S1.a.b(D.class)) {
            return 0;
        }
        try {
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            S1.a.a(D.class, th);
            return 0;
        }
    }

    public static final boolean k(int i5) {
        if (S1.a.b(D.class)) {
            return false;
        }
        try {
            return G4.j.c(f2580d, Integer.valueOf(i5)) && i5 >= 20140701;
        } catch (Throwable th) {
            S1.a.a(D.class, th);
            return false;
        }
    }

    public static final void l() {
        if (S1.a.b(D.class)) {
            return;
        }
        try {
            if (f2579c.compareAndSet(false, true)) {
                H1.w.c().execute(new RunnableC0146c(6));
            }
        } catch (Throwable th) {
            S1.a.a(D.class, th);
        }
    }

    public final ArrayList a() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            return G4.l.a(new B(2), new B(4));
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ea, code lost:
    
        if (r25.length() != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00f1, code lost:
    
        if (S1.a.b(r8) == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f3, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0100, code lost:
    
        r10.putExtra("intent_uri_package_target", r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f5, code lost:
    
        r9 = "intent://".concat(r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fa, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fc, code lost:
    
        S1.a.a(r8, r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0065 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00be A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d0 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0107 A[Catch: all -> 0x005b, TryCatch #1 {all -> 0x005b, blocks: (B:6:0x0012, B:7:0x0014, B:12:0x001f, B:14:0x0043, B:19:0x004f, B:20:0x005f, B:22:0x0065, B:23:0x006a, B:24:0x0073, B:26:0x007b, B:28:0x008e, B:29:0x0097, B:31:0x00a9, B:32:0x00ae, B:34:0x00be, B:36:0x00c9, B:38:0x00d0, B:40:0x00d7, B:43:0x00de, B:45:0x0107, B:48:0x010e, B:52:0x00e6, B:55:0x00ed, B:58:0x0100, B:64:0x00fc, B:60:0x00f5), top: B:5:0x0012, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent c(N1.B r9, java.lang.String r10, java.util.HashSet r11, java.lang.String r12, boolean r13, int r14, java.lang.String r15, java.lang.String r16, boolean r17, java.lang.String r18, boolean r19, int r20, boolean r21, boolean r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, boolean r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.D.c(N1.B, java.lang.String, java.util.HashSet, java.lang.String, boolean, int, java.lang.String, java.lang.String, boolean, java.lang.String, boolean, int, boolean, boolean, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String):android.content.Intent");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(11:47|48|49|9|10|11|12|13|(4:15|16|17|(2:(3:25|22|23)|26))(1:39)|(1:20)|21)|9|10|11|12|13|(0)(0)|(0)|21) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        android.util.Log.e("N1.D", "Failed to query content resolver.", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x006f, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7 A[Catch: all -> 0x00ab, TRY_ENTER, TryCatch #4 {all -> 0x00ab, blocks: (B:6:0x0010, B:31:0x00b1, B:32:0x00b4, B:20:0x00a7, B:52:0x004c, B:48:0x002b), top: B:5:0x0010, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0089 A[EXC_TOP_SPLITTER, LOOP:0: B:22:0x0089->B:25:0x008f, LOOP_START, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.TreeSet g(N1.B r15) {
        /*
            r14 = this;
            java.lang.String r1 = ".provider.PlatformProvider"
            java.lang.String r2 = "version"
            java.lang.String r3 = "Failed to query content resolver."
            java.lang.String r4 = "N1.D"
            boolean r0 = S1.a.b(r14)
            r5 = 0
            if (r0 == 0) goto L10
            return r5
        L10:
            java.util.TreeSet r6 = new java.util.TreeSet     // Catch: java.lang.Throwable -> Lab
            r6.<init>()     // Catch: java.lang.Throwable -> Lab
            android.content.Context r0 = H1.w.a()     // Catch: java.lang.Throwable -> Lab
            android.content.ContentResolver r7 = r0.getContentResolver()     // Catch: java.lang.Throwable -> Lab
            java.lang.String[] r9 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = "content://"
            boolean r8 = S1.a.b(r14)     // Catch: java.lang.Throwable -> Lab
            if (r8 == 0) goto L2b
        L29:
            r8 = r5
            goto L50
        L2b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4b
            r8.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r15.b()     // Catch: java.lang.Throwable -> L4b
            r8.append(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = ".provider.PlatformProvider/versions"
            r8.append(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Throwable -> L4b
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L4b
            java.lang.String r8 = "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)"
            kotlin.jvm.internal.l.e(r0, r8)     // Catch: java.lang.Throwable -> L4b
            r8 = r0
            goto L50
        L4b:
            r0 = move-exception
            S1.a.a(r14, r0)     // Catch: java.lang.Throwable -> Lab
            goto L29
        L50:
            android.content.Context r0 = H1.w.a()     // Catch: java.lang.Throwable -> L66
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L66
            java.lang.String r15 = r15.b()     // Catch: java.lang.Throwable -> L66
            java.lang.String r15 = r15.concat(r1)     // Catch: java.lang.Throwable -> L66
            r1 = 0
            android.content.pm.ProviderInfo r15 = r0.resolveContentProvider(r15, r1)     // Catch: java.lang.Throwable -> L66 java.lang.RuntimeException -> L6a
            goto L70
        L66:
            r0 = move-exception
            r15 = r0
            r0 = r5
            goto Laf
        L6a:
            r0 = move-exception
            r15 = r0
            android.util.Log.e(r4, r3, r15)     // Catch: java.lang.Throwable -> L66
            r15 = r5
        L70:
            if (r15 == 0) goto La4
            r12 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r15 = r7.query(r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> L66 java.lang.IllegalArgumentException -> L7a java.lang.SecurityException -> L7f java.lang.NullPointerException -> L83
            goto L87
        L7a:
            android.util.Log.e(r4, r3)     // Catch: java.lang.Throwable -> L66
        L7d:
            r15 = r5
            goto L87
        L7f:
            android.util.Log.e(r4, r3)     // Catch: java.lang.Throwable -> L66
            goto L7d
        L83:
            android.util.Log.e(r4, r3)     // Catch: java.lang.Throwable -> L66
            goto L7d
        L87:
            if (r15 == 0) goto La5
        L89:
            boolean r0 = r15.moveToNext()     // Catch: java.lang.Throwable -> L9f
            if (r0 == 0) goto La5
            int r0 = r15.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L9f
            int r0 = r15.getInt(r0)     // Catch: java.lang.Throwable -> L9f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9f
            r6.add(r0)     // Catch: java.lang.Throwable -> L9f
            goto L89
        L9f:
            r0 = move-exception
            r13 = r0
            r0 = r15
            r15 = r13
            goto Laf
        La4:
            r15 = r5
        La5:
            if (r15 == 0) goto Lae
            r15.close()     // Catch: java.lang.Throwable -> Lab
            goto Lae
        Lab:
            r0 = move-exception
            r15 = r0
            goto Lb5
        Lae:
            return r6
        Laf:
            if (r0 == 0) goto Lb4
            r0.close()     // Catch: java.lang.Throwable -> Lab
        Lb4:
            throw r15     // Catch: java.lang.Throwable -> Lab
        Lb5:
            S1.a.a(r14, r15)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.D.g(N1.B):java.util.TreeSet");
    }

    public final C h(ArrayList arrayList, int[] iArr) {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            l();
            if (arrayList == null) {
                C c6 = new C();
                c6.f2576S = -1;
                return c6;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                B b2 = (B) it.next();
                TreeSet treeSet = b2.f2574a;
                int i5 = 0;
                if (treeSet == null || treeSet.isEmpty()) {
                    b2.a(false);
                }
                TreeSet treeSet2 = b2.f2574a;
                if (!S1.a.b(D.class)) {
                    try {
                        i5 = f2580d[0].intValue();
                    } catch (Throwable th) {
                        S1.a.a(D.class, th);
                    }
                }
                int b4 = b(treeSet2, i5, iArr);
                if (b4 != -1) {
                    C c7 = new C();
                    c7.f2576S = b4;
                    return c7;
                }
            }
            C c8 = new C();
            c8.f2576S = -1;
            return c8;
        } catch (Throwable th2) {
            S1.a.a(this, th2);
            return null;
        }
    }
}
