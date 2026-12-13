package J2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public static final E f3479a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f3480b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f3481c;

    /* renamed from: d, reason: collision with root package name */
    public static final Integer[] f3482d;

    static {
        E e9 = new E();
        f3479a = e9;
        f3480b = e9.a();
        ArrayList arrayList = null;
        if (!O2.a.b(e9)) {
            try {
                ArrayList H8 = y7.h.H(new C(0));
                H8.addAll(e9.a());
                arrayList = H8;
            } catch (Throwable th) {
                O2.a.a(th, e9);
            }
        }
        E e10 = f3479a;
        if (!O2.a.b(e10)) {
            try {
                HashMap hashMap = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new C(3));
                ArrayList arrayList3 = f3480b;
                hashMap.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                hashMap.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                hashMap.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                hashMap.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                O2.a.a(th2, e10);
            }
        }
        f3481c = new AtomicBoolean(false);
        f3482d = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        if ((r3 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0051, code lost:
    
        return java.lang.Math.min(r4, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int b(TreeSet treeSet, int i9, int[] iArr) {
        if (O2.a.b(E.class)) {
            return 0;
        }
        if (treeSet != null) {
            try {
                int length = iArr.length - 1;
                Iterator descendingIterator = treeSet.descendingIterator();
                int i10 = -1;
                while (true) {
                    if (!descendingIterator.hasNext()) {
                        break;
                    }
                    Integer fbAppVersion = (Integer) descendingIterator.next();
                    kotlin.jvm.internal.k.e(fbAppVersion, "fbAppVersion");
                    i10 = Math.max(i10, fbAppVersion.intValue());
                    while (length >= 0 && iArr[length] > fbAppVersion.intValue()) {
                        length--;
                    }
                    if (length < 0) {
                        break;
                    }
                    if (iArr[length] == fbAppVersion.intValue()) {
                        break;
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, E.class);
                return 0;
            }
        }
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[LOOP:0: B:7:0x0015->B:16:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent d(Context context) {
        ResolveInfo resolveService;
        if (!O2.a.b(E.class)) {
            try {
                kotlin.jvm.internal.k.f(context, "context");
                Iterator it = f3480b.iterator();
                while (it.hasNext()) {
                    Intent addCategory = new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(((C) it.next()).b()).addCategory("android.intent.category.DEFAULT");
                    if (!O2.a.b(E.class) && addCategory != null) {
                        try {
                            resolveService = context.getPackageManager().resolveService(addCategory, 0);
                        } catch (Throwable th) {
                            O2.a.a(th, E.class);
                        }
                        if (resolveService != null) {
                            String str = resolveService.serviceInfo.packageName;
                            kotlin.jvm.internal.k.e(str, "resolveInfo.serviceInfo.packageName");
                            if (AbstractC0087n.a(context, str)) {
                                if (addCategory == null) {
                                    return addCategory;
                                }
                            }
                        }
                    }
                    addCategory = null;
                    if (addCategory == null) {
                    }
                }
            } catch (Throwable th2) {
                O2.a.a(th2, E.class);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:6:0x000a, B:11:0x0043, B:13:0x005f, B:16:0x0088, B:23:0x0084, B:24:0x008e, B:26:0x0093, B:44:0x003c, B:18:0x0069, B:20:0x007b, B:30:0x0016, B:32:0x0020, B:34:0x0026, B:37:0x0037, B:41:0x002f), top: B:5:0x000a, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Intent e(Intent intent, Bundle bundle, q2.m mVar) {
        String stringExtra;
        UUID fromString;
        Bundle bundle2;
        if (!O2.a.b(E.class)) {
            try {
                if (!O2.a.b(E.class)) {
                    try {
                        if (j(i(intent))) {
                            Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                            stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
                        } else {
                            stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
                        }
                    } catch (Throwable th) {
                        O2.a.a(th, E.class);
                    }
                    if (stringExtra != null) {
                        try {
                            fromString = UUID.fromString(stringExtra);
                        } catch (IllegalArgumentException unused) {
                        }
                        if (fromString != null) {
                            Intent intent2 = new Intent();
                            intent2.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i(intent));
                            Bundle bundle3 = new Bundle();
                            bundle3.putString("action_id", fromString.toString());
                            if (mVar != null) {
                                if (!O2.a.b(E.class)) {
                                    try {
                                        bundle2 = new Bundle();
                                        bundle2.putString("error_description", mVar.toString());
                                        if (mVar instanceof q2.o) {
                                            bundle2.putString("error_type", "UserCanceled");
                                        }
                                    } catch (Throwable th2) {
                                        O2.a.a(th2, E.class);
                                    }
                                    bundle3.putBundle("error", bundle2);
                                }
                                bundle2 = null;
                                bundle3.putBundle("error", bundle2);
                            }
                            intent2.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle3);
                            if (bundle != null) {
                                intent2.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
                            }
                            return intent2;
                        }
                    }
                }
                fromString = null;
                if (fromString != null) {
                }
            } catch (Throwable th3) {
                O2.a.a(th3, E.class);
                return null;
            }
        }
        return null;
    }

    public static final Bundle h(Intent intent) {
        if (O2.a.b(E.class)) {
            return null;
        }
        try {
            return !j(i(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            O2.a.a(th, E.class);
            return null;
        }
    }

    public static final int i(Intent intent) {
        if (O2.a.b(E.class)) {
            return 0;
        }
        try {
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            O2.a.a(th, E.class);
            return 0;
        }
    }

    public static final boolean j(int i9) {
        if (O2.a.b(E.class)) {
            return false;
        }
        try {
            return y7.f.z(f3482d, Integer.valueOf(i9)) && i9 >= 20140701;
        } catch (Throwable th) {
            O2.a.a(th, E.class);
            return false;
        }
    }

    public static final void k() {
        if (O2.a.b(E.class)) {
            return;
        }
        try {
            if (f3481c.compareAndSet(false, true)) {
                q2.s.c().execute(new B2.c(8));
            }
        } catch (Throwable th) {
            O2.a.a(th, E.class);
        }
    }

    public final ArrayList a() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            return y7.h.H(new C(2), new C(4));
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:6:0x000a, B:7:0x000c, B:12:0x0017, B:14:0x003b, B:19:0x0047, B:20:0x0056, B:22:0x005c, B:23:0x0061, B:24:0x006a, B:26:0x0072, B:28:0x0085, B:29:0x008e, B:31:0x009e, B:32:0x00a3, B:34:0x00af, B:36:0x00ba), top: B:5:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent c(C c3, String str, Collection collection, String str2, boolean z8, int i9, String str3, String str4, boolean z9, String str5, boolean z10, int i10, boolean z11, boolean z12, String str6) {
        boolean z13;
        String str7;
        String str8 = "com.facebook.katana.ProxyAuth";
        if (!O2.a.b(this)) {
            try {
                switch (c3.f3477b) {
                    case 0:
                    case 3:
                        str8 = null;
                        break;
                    case 1:
                        str8 = "com.instagram.platform.AppAuthorizeActivity";
                        break;
                }
                if (str8 != null) {
                    Intent putExtra = new Intent().setClassName(c3.b(), str8).putExtra("client_id", str);
                    kotlin.jvm.internal.k.e(putExtra, "Intent()\n            .se…PP_ID_KEY, applicationId)");
                    q2.s sVar = q2.s.f15565a;
                    putExtra.putExtra("facebook_sdk_version", "18.1.3");
                    if (collection != null && !collection.isEmpty()) {
                        z13 = false;
                        if (!z13) {
                            putExtra.putExtra("scope", TextUtils.join(",", collection));
                        }
                        if (!N.C(str2)) {
                            putExtra.putExtra("e2e", str2);
                        }
                        putExtra.putExtra("state", str3);
                        switch (c3.f3477b) {
                            case 1:
                                str7 = "token,signed_request,graph_domain,granted_scopes";
                                break;
                            default:
                                str7 = "id_token,token,signed_request,graph_domain";
                                break;
                        }
                        putExtra.putExtra("response_type", str7);
                        putExtra.putExtra("nonce", str6);
                        putExtra.putExtra("return_scopes", "true");
                        if (z8) {
                            putExtra.putExtra("default_audience", B2.v.h(i9));
                        }
                        putExtra.putExtra("legacy_override", q2.s.d());
                        putExtra.putExtra("auth_type", str4);
                        if (z9) {
                            putExtra.putExtra("fail_on_logged_out", true);
                        }
                        putExtra.putExtra("messenger_page_id", str5);
                        putExtra.putExtra("reset_messenger_state", z10);
                        if (z11) {
                            putExtra.putExtra("fx_app", B2.v.i(i10));
                        }
                        if (z12) {
                            putExtra.putExtra("skip_dedupe", true);
                        }
                        return putExtra;
                    }
                    z13 = true;
                    if (!z13) {
                    }
                    if (!N.C(str2)) {
                    }
                    putExtra.putExtra("state", str3);
                    switch (c3.f3477b) {
                    }
                    putExtra.putExtra("response_type", str7);
                    putExtra.putExtra("nonce", str6);
                    putExtra.putExtra("return_scopes", "true");
                    if (z8) {
                    }
                    putExtra.putExtra("legacy_override", q2.s.d());
                    putExtra.putExtra("auth_type", str4);
                    if (z9) {
                    }
                    putExtra.putExtra("messenger_page_id", str5);
                    putExtra.putExtra("reset_messenger_state", z10);
                    if (z11) {
                    }
                    if (z12) {
                    }
                    return putExtra;
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(11:47|48|49|9|10|11|12|13|(4:15|16|17|(2:(3:25|22|23)|26))(1:39)|(1:20)|21)|9|10|11|12|13|(0)(0)|(0)|21) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x006c, code lost:
    
        android.util.Log.e("J2.E", "Failed to query content resolver.", r0);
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
    */
    public final TreeSet f(C c3) {
        Uri uri;
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfo;
        Cursor cursor2;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = q2.s.a().getContentResolver();
            String[] strArr = {"version"};
            try {
                if (!O2.a.b(this)) {
                    try {
                        Uri parse = Uri.parse("content://" + c3.b() + ".provider.PlatformProvider/versions");
                        kotlin.jvm.internal.k.e(parse, "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)");
                        uri = parse;
                    } catch (Throwable th2) {
                        O2.a.a(th2, this);
                    }
                    providerInfo = q2.s.a().getPackageManager().resolveContentProvider(c3.b().concat(".provider.PlatformProvider"), 0);
                    if (providerInfo == null) {
                        try {
                            try {
                                try {
                                    cursor2 = contentResolver.query(uri, strArr, null, null, null);
                                } catch (IllegalArgumentException unused) {
                                    Log.e("J2.E", "Failed to query content resolver.");
                                    cursor2 = null;
                                    if (cursor2 != null) {
                                    }
                                    if (cursor2 != null) {
                                    }
                                    return treeSet;
                                }
                            } catch (NullPointerException unused2) {
                                Log.e("J2.E", "Failed to query content resolver.");
                                cursor2 = null;
                                if (cursor2 != null) {
                                }
                                if (cursor2 != null) {
                                }
                                return treeSet;
                            }
                        } catch (SecurityException unused3) {
                            Log.e("J2.E", "Failed to query content resolver.");
                            cursor2 = null;
                            if (cursor2 != null) {
                            }
                            if (cursor2 != null) {
                            }
                            return treeSet;
                        }
                        if (cursor2 != null) {
                            while (cursor2.moveToNext()) {
                                try {
                                    treeSet.add(Integer.valueOf(cursor2.getInt(cursor2.getColumnIndex("version"))));
                                } catch (Throwable th3) {
                                    cursor = cursor2;
                                    th = th3;
                                    if (cursor == null) {
                                        throw th;
                                    }
                                    cursor.close();
                                    throw th;
                                }
                            }
                        }
                    } else {
                        cursor2 = null;
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return treeSet;
                }
                providerInfo = q2.s.a().getPackageManager().resolveContentProvider(c3.b().concat(".provider.PlatformProvider"), 0);
                if (providerInfo == null) {
                }
                if (cursor2 != null) {
                }
                return treeSet;
            } catch (Throwable th4) {
                th = th4;
                cursor = null;
            }
            uri = null;
        } catch (Throwable th5) {
            O2.a.a(th5, this);
            return null;
        }
    }

    public final D g(ArrayList arrayList, int[] iArr) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            k();
            if (arrayList == null) {
                D d4 = new D();
                d4.f3478a = -1;
                return d4;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C c3 = (C) it.next();
                TreeSet treeSet = c3.f3476a;
                int i9 = 0;
                if (treeSet == null || treeSet.isEmpty()) {
                    c3.a(false);
                }
                TreeSet treeSet2 = c3.f3476a;
                if (!O2.a.b(E.class)) {
                    try {
                        i9 = f3482d[0].intValue();
                    } catch (Throwable th) {
                        O2.a.a(th, E.class);
                    }
                }
                int b9 = b(treeSet2, i9, iArr);
                if (b9 != -1) {
                    D d7 = new D();
                    d7.f3478a = b9;
                    return d7;
                }
            }
            D d9 = new D();
            d9.f3478a = -1;
            return d9;
        } catch (Throwable th2) {
            O2.a.a(th2, this);
            return null;
        }
    }
}
