package C4;

import B2.v;
import N1.C0140a;
import N4.Z;
import N4.f0;
import N4.r0;
import a3.InterfaceC0361b;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.crypto.tink.internal.r;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import d3.C0652a;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import l0.AbstractActivityC0918A;
import org.apache.tika.mime.MimeTypes;
import org.apache.tika.utils.StringUtils;
import u7.C1317g;
import x0.C1434a;
import x0.C1435b;
import x7.C1499h;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class k implements x1.d, Z4.c, Continuation, InterfaceC0361b {

    /* renamed from: a, reason: collision with root package name */
    public Object f1096a;

    /* renamed from: b, reason: collision with root package name */
    public Object f1097b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1098c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1099d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1100e;

    public /* synthetic */ k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1096a = obj;
        this.f1097b = obj2;
        this.f1098c = obj3;
        this.f1099d = obj4;
        this.f1100e = obj5;
    }

    public static k j(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        k kVar = new k();
        kVar.f1099d = new ArrayDeque();
        kVar.f1096a = sharedPreferences;
        kVar.f1097b = "topic_operation_queue";
        kVar.f1098c = ",";
        kVar.f1100e = scheduledThreadPoolExecutor;
        synchronized (((ArrayDeque) kVar.f1099d)) {
            try {
                ((ArrayDeque) kVar.f1099d).clear();
                String string = ((SharedPreferences) kVar.f1096a).getString((String) kVar.f1097b, StringUtils.EMPTY);
                if (!TextUtils.isEmpty(string) && string.contains((String) kVar.f1098c)) {
                    String[] split = string.split((String) kVar.f1098c, -1);
                    if (split.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : split) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) kVar.f1099d).add(str);
                        }
                    }
                    return kVar;
                }
                return kVar;
            } finally {
            }
        }
    }

    public static String o(String str) {
        if (str == null || !P7.h.E(str, "/")) {
            return "*";
        }
        String substring = str.substring(0, P7.h.I(str, "/", 0, 6));
        kotlin.jvm.internal.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public static void r(Throwable th) {
        Log.e("WebChromeClientImpl", th.getClass().getSimpleName() + ", Message: " + th.getMessage() + ", Stacktrace: " + Log.getStackTraceString(th));
    }

    @Override // x1.d
    public int a(long j9) {
        long[] jArr = (long[]) this.f1097b;
        int a2 = AbstractC1527v.a(jArr, j9, false);
        if (a2 < jArr.length) {
            return a2;
        }
        return -1;
    }

    @Override // x1.d
    public long b(int i9) {
        return ((long[]) this.f1097b)[i9];
    }

    @Override // x1.d
    public List c(long j9) {
        D1.c cVar = (D1.c) this.f1096a;
        ArrayList arrayList = new ArrayList();
        cVar.g(j9, cVar.f1333h, arrayList);
        TreeMap treeMap = new TreeMap();
        cVar.i(j9, false, cVar.f1333h, treeMap);
        HashMap hashMap = (HashMap) this.f1099d;
        cVar.h(j9, (Map) this.f1098c, hashMap, cVar.f1333h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            String str = (String) ((HashMap) this.f1100e).get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                D1.f fVar = (D1.f) hashMap.get(pair.first);
                fVar.getClass();
                arrayList2.add(new C1435b(null, null, null, decodeByteArray, fVar.f1351c, 0, fVar.f1353e, fVar.f1350b, 0, Integer.MIN_VALUE, -3.4028235E38f, fVar.f1354f, fVar.f1355g, false, -16777216, fVar.f1358j, 0.0f, 0));
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            D1.f fVar2 = (D1.f) hashMap.get(entry.getKey());
            fVar2.getClass();
            C1434a c1434a = (C1434a) entry.getValue();
            CharSequence charSequence = c1434a.f17368a;
            charSequence.getClass();
            SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) charSequence;
            for (D1.a aVar : (D1.a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), D1.a.class)) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), (CharSequence) StringUtils.EMPTY);
            }
            for (int i9 = 0; i9 < spannableStringBuilder.length(); i9++) {
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    int i10 = i9 + 1;
                    int i11 = i10;
                    while (i11 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i11) == ' ') {
                        i11++;
                    }
                    int i12 = i11 - i10;
                    if (i12 > 0) {
                        spannableStringBuilder.delete(i9, i12 + i9);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
                spannableStringBuilder.delete(0, 1);
            }
            for (int i13 = 0; i13 < spannableStringBuilder.length() - 1; i13++) {
                if (spannableStringBuilder.charAt(i13) == '\n') {
                    int i14 = i13 + 1;
                    if (spannableStringBuilder.charAt(i14) == ' ') {
                        spannableStringBuilder.delete(i14, i13 + 2);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            for (int i15 = 0; i15 < spannableStringBuilder.length() - 1; i15++) {
                if (spannableStringBuilder.charAt(i15) == ' ') {
                    int i16 = i15 + 1;
                    if (spannableStringBuilder.charAt(i16) == '\n') {
                        spannableStringBuilder.delete(i15, i16);
                    }
                }
            }
            if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == '\n') {
                spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
            }
            c1434a.f17372e = fVar2.f1351c;
            c1434a.f17373f = fVar2.f1352d;
            c1434a.f17374g = fVar2.f1353e;
            c1434a.f17375h = fVar2.f1350b;
            c1434a.l = fVar2.f1354f;
            c1434a.f17378k = fVar2.f1357i;
            c1434a.f17377j = fVar2.f1356h;
            c1434a.f17381p = fVar2.f1358j;
            arrayList2.add(c1434a.a());
        }
        return arrayList2;
    }

    @Override // x1.d
    public int d() {
        return ((long[]) this.f1097b).length;
    }

    public void e(Object obj, Object obj2, f0 f0Var, boolean z8) {
        byte[] array;
        if (((ConcurrentHashMap) this.f1097b) == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (f0Var.D() != Z.ENABLED) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        Integer valueOf = Integer.valueOf(f0Var.B());
        if (f0Var.C() == r0.RAW) {
            valueOf = null;
        }
        b a2 = com.google.crypto.tink.internal.l.f10766b.a(r.e(f0Var.A().B(), f0Var.A().C(), f0Var.A().A(), f0Var.C(), valueOf));
        int ordinal = f0Var.C().ordinal();
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal == 3) {
                    array = b.f1084a;
                } else if (ordinal != 4) {
                    throw new GeneralSecurityException("unknown output prefix type");
                }
            }
            array = ByteBuffer.allocate(5).put((byte) 0).putInt(f0Var.B()).array();
        } else {
            array = ByteBuffer.allocate(5).put((byte) 1).putInt(f0Var.B()).array();
        }
        l lVar = new l(obj, obj2, array, f0Var.D(), f0Var.C(), f0Var.B(), f0Var.A().B(), a2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f1097b;
        ArrayList arrayList = (ArrayList) this.f1098c;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(lVar);
        byte[] bArr = lVar.f1103c;
        m mVar = new m(bArr != null ? Arrays.copyOf(bArr, bArr.length) : null);
        List list = (List) concurrentHashMap.put(mVar, Collections.unmodifiableList(arrayList2));
        if (list != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(list);
            arrayList3.add(lVar);
            concurrentHashMap.put(mVar, Collections.unmodifiableList(arrayList3));
        }
        arrayList.add(lVar);
        if (z8) {
            if (((l) this.f1099d) != null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.f1099d = lVar;
        }
    }

    public D4.k f() {
        if (((Integer) this.f1096a) == null) {
            throw new GeneralSecurityException("AES key size is not set");
        }
        if (((Integer) this.f1097b) == null) {
            throw new GeneralSecurityException("HMAC key size is not set");
        }
        Integer num = (Integer) this.f1098c;
        if (num == null) {
            throw new GeneralSecurityException("tag size is not set");
        }
        if (((D4.j) this.f1099d) == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        if (((D4.j) this.f1100e) == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        int intValue = num.intValue();
        D4.j jVar = (D4.j) this.f1099d;
        if (jVar == D4.j.f1450c) {
            if (intValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (jVar == D4.j.f1451d) {
            if (intValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (jVar == D4.j.f1452e) {
            if (intValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (jVar == D4.j.f1453f) {
            if (intValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (jVar != D4.j.f1454g) {
                throw new GeneralSecurityException("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
            }
            if (intValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new D4.k(((Integer) this.f1096a).intValue(), ((Integer) this.f1097b).intValue(), ((Integer) this.f1098c).intValue(), (D4.j) this.f1100e, (D4.j) this.f1099d);
    }

    public boolean g(int i9) {
        ArrayList arrayList = (ArrayList) this.f1097b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            C0140a c0140a = (C0140a) arrayList.get(i10);
            int i11 = c0140a.f4512a;
            if (i11 != 8) {
                if (i11 == 1) {
                    int i12 = c0140a.f4513b;
                    int i13 = c0140a.f4514c + i12;
                    while (i12 < i13) {
                        if (m(i12, i10 + 1) == i9) {
                            return true;
                        }
                        i12++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m(c0140a.f4514c, i10 + 1) == i9) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // w7.a
    public Object get() {
        return new C0652a((Executor) ((w7.a) this.f1096a).get(), (Z2.f) ((w7.a) this.f1097b).get(), (e3.c) ((p2.b) this.f1098c).get(), (f3.d) ((w7.a) this.f1099d).get(), (g3.c) ((w7.a) this.f1100e).get());
    }

    public void h() {
        ArrayList arrayList = (ArrayList) this.f1097b;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((L5.c) this.f1099d).G((C0140a) arrayList.get(i9));
        }
        u(arrayList);
        ArrayList arrayList2 = (ArrayList) this.f1098c;
        int size2 = arrayList2.size();
        for (int i10 = 0; i10 < size2; i10++) {
            C0140a c0140a = (C0140a) arrayList2.get(i10);
            int i11 = c0140a.f4512a;
            L5.c cVar = (L5.c) this.f1099d;
            if (i11 == 1) {
                cVar.G(c0140a);
                cVar.P(c0140a.f4513b, c0140a.f4514c);
            } else if (i11 == 2) {
                cVar.G(c0140a);
                int i12 = c0140a.f4513b;
                int i13 = c0140a.f4514c;
                RecyclerView recyclerView = (RecyclerView) cVar.f4340a;
                recyclerView.O(i12, i13, true);
                recyclerView.f9253s0 = true;
                recyclerView.f9250p0.f4474c += i13;
            } else if (i11 == 4) {
                cVar.G(c0140a);
                cVar.N(c0140a.f4513b, c0140a.f4514c);
            } else if (i11 == 8) {
                cVar.G(c0140a);
                cVar.Q(c0140a.f4513b, c0140a.f4514c);
            }
        }
        u(arrayList2);
    }

    @Override // Z4.c
    public Object i(Z4.r rVar) {
        return FirebaseAuthRegistrar.lambda$getComponents$0((Z4.p) this.f1096a, (Z4.p) this.f1097b, (Z4.p) this.f1098c, (Z4.p) this.f1099d, (Z4.p) this.f1100e, rVar);
    }

    public void k(C0140a c0140a) {
        int i9;
        B.f fVar;
        int i10 = c0140a.f4512a;
        if (i10 == 1 || i10 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int z8 = z(c0140a.f4513b, i10);
        int i11 = c0140a.f4513b;
        int i12 = c0140a.f4512a;
        if (i12 == 2) {
            i9 = 0;
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + c0140a);
            }
            i9 = 1;
        }
        int i13 = 1;
        int i14 = 1;
        while (true) {
            int i15 = c0140a.f4514c;
            fVar = (B.f) this.f1096a;
            if (i13 >= i15) {
                break;
            }
            int z9 = z((i9 * i13) + c0140a.f4513b, c0140a.f4512a);
            int i16 = c0140a.f4512a;
            if (i16 == 2 ? z9 != z8 : !(i16 == 4 && z9 == z8 + 1)) {
                C0140a s5 = s(i16, z8, i14);
                l(s5, i11);
                fVar.c(s5);
                if (c0140a.f4512a == 4) {
                    i11 += i14;
                }
                i14 = 1;
                z8 = z9;
            } else {
                i14++;
            }
            i13++;
        }
        fVar.c(c0140a);
        if (i14 > 0) {
            C0140a s9 = s(c0140a.f4512a, z8, i14);
            l(s9, i11);
            fVar.c(s9);
        }
    }

    public void l(C0140a c0140a, int i9) {
        L5.c cVar = (L5.c) this.f1099d;
        cVar.G(c0140a);
        int i10 = c0140a.f4512a;
        if (i10 != 2) {
            if (i10 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            cVar.N(i9, c0140a.f4514c);
        } else {
            int i11 = c0140a.f4514c;
            RecyclerView recyclerView = (RecyclerView) cVar.f4340a;
            recyclerView.O(i9, i11, true);
            recyclerView.f9253s0 = true;
            recyclerView.f9250p0.f4474c += i11;
        }
    }

    public int m(int i9, int i10) {
        ArrayList arrayList = (ArrayList) this.f1097b;
        int size = arrayList.size();
        while (i10 < size) {
            C0140a c0140a = (C0140a) arrayList.get(i10);
            int i11 = c0140a.f4512a;
            if (i11 == 8) {
                int i12 = c0140a.f4513b;
                if (i12 == i9) {
                    i9 = c0140a.f4514c;
                } else {
                    if (i12 < i9) {
                        i9--;
                    }
                    if (c0140a.f4514c <= i9) {
                        i9++;
                    }
                }
            } else {
                int i13 = c0140a.f4513b;
                if (i13 > i9) {
                    continue;
                } else if (i11 == 2) {
                    int i14 = c0140a.f4514c;
                    if (i9 < i13 + i14) {
                        return -1;
                    }
                    i9 -= i14;
                } else if (i11 == 1) {
                    i9 += c0140a.f4514c;
                }
            }
            i10++;
        }
        return i9;
    }

    public Z6.n n() {
        if (((C1317g) this.f1098c) == null) {
            this.f1098c = new C1317g(this);
        }
        C1317g c1317g = (C1317g) this.f1098c;
        kotlin.jvm.internal.k.c(c1317g);
        return c1317g;
    }

    public File p() {
        Context context = (AbstractActivityC0918A) this.f1097b;
        if (context == null) {
            context = (Context) this.f1096a;
        }
        return new File(context.getCacheDir(), "share_plus");
    }

    public boolean q() {
        return ((ArrayList) this.f1098c).size() > 0;
    }

    public C0140a s(int i9, int i10, int i11) {
        C0140a c0140a = (C0140a) ((B.f) this.f1096a).a();
        if (c0140a != null) {
            c0140a.f4512a = i9;
            c0140a.f4513b = i10;
            c0140a.f4514c = i11;
            return c0140a;
        }
        C0140a c0140a2 = new C0140a();
        c0140a2.f4512a = i9;
        c0140a2.f4513b = i10;
        c0140a2.f4514c = i11;
        return c0140a2;
    }

    public void t(C0140a c0140a) {
        ((ArrayList) this.f1097b).add(c0140a);
        int i9 = c0140a.f4512a;
        L5.c cVar = (L5.c) this.f1099d;
        if (i9 == 1) {
            cVar.P(c0140a.f4513b, c0140a.f4514c);
            return;
        }
        if (i9 == 2) {
            int i10 = c0140a.f4513b;
            int i11 = c0140a.f4514c;
            RecyclerView recyclerView = (RecyclerView) cVar.f4340a;
            recyclerView.O(i10, i11, false);
            recyclerView.f9253s0 = true;
            return;
        }
        if (i9 == 4) {
            cVar.N(c0140a.f4513b, c0140a.f4514c);
        } else if (i9 == 8) {
            cVar.Q(c0140a.f4513b, c0140a.f4514c);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + c0140a);
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        boolean isSuccessful = task.isSuccessful();
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.f1099d;
        if (isSuccessful) {
            com.google.firebase.storage.h hVar = (com.google.firebase.storage.h) task.getResult();
            ArrayList arrayList = hVar.f11021a;
            ArrayList arrayList2 = (ArrayList) this.f1098c;
            arrayList2.addAll(arrayList);
            ArrayList arrayList3 = hVar.f11022b;
            ArrayList arrayList4 = (ArrayList) this.f1096a;
            arrayList4.addAll(arrayList3);
            String str = hVar.f11023c;
            if (str != null) {
                ((com.google.firebase.storage.n) this.f1100e).c(null, str).continueWithTask((a5.j) this.f1097b, this);
            } else {
                taskCompletionSource.setResult(new com.google.firebase.storage.h(arrayList2, arrayList4, null));
            }
        } else {
            taskCompletionSource.setException(task.getException());
        }
        return Tasks.forResult(null);
    }

    public void u(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            C0140a c0140a = (C0140a) arrayList.get(i9);
            c0140a.getClass();
            ((B.f) this.f1096a).c(c0140a);
        }
        arrayList.clear();
    }

    public void v(Runnable runnable) {
        Context context = (Context) this.f1099d;
        if (context instanceof Activity) {
            ((Activity) context).runOnUiThread(runnable);
        } else {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    public void w(String text, String str) {
        kotlin.jvm.internal.k.f(text, "text");
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.setType(MimeTypes.PLAIN_TEXT);
        intent.putExtra("android.intent.extra.TEXT", text);
        if (str != null) {
            intent.putExtra("android.intent.extra.SUBJECT", str);
        }
        Context context = (Context) this.f1096a;
        Intent createChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((C1499h) this.f1100e).getValue()).intValue() | 134217728).getIntentSender());
        kotlin.jvm.internal.k.c(createChooser);
        y(createChooser);
    }

    public void x(List list, List list2, String str, String str2) {
        String str3;
        boolean z8;
        File p9 = p();
        File[] listFiles = p9.listFiles();
        if (p9.exists() && listFiles != null && listFiles.length != 0) {
            for (File file : listFiles) {
                file.delete();
            }
            p9.delete();
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(list.size());
        Iterator it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Context context = (Context) this.f1096a;
            if (!hasNext) {
                Intent intent = new Intent();
                if (arrayList.isEmpty()) {
                    if (!(str == null || P7.h.J(str))) {
                        w(str, str2);
                        return;
                    }
                }
                str3 = "*/*";
                if (arrayList.size() == 1) {
                    str3 = list2 == null || list2.isEmpty() ? "*/*" : (String) y7.g.P(list2);
                    intent.setAction("android.intent.action.SEND");
                    intent.setType(str3);
                    intent.putExtra("android.intent.extra.STREAM", (Parcelable) y7.g.P(arrayList));
                } else {
                    intent.setAction("android.intent.action.SEND_MULTIPLE");
                    if (list2 != null && !list2.isEmpty()) {
                        if (list2.size() == 1) {
                            str3 = (String) y7.g.P(list2);
                        } else {
                            String str4 = (String) y7.g.P(list2);
                            int J8 = y7.h.J(list2);
                            if (1 <= J8) {
                                int i9 = 1;
                                while (true) {
                                    if (!kotlin.jvm.internal.k.a(str4, list2.get(i9))) {
                                        if (!o(str4).equals(o((String) list2.get(i9)))) {
                                            break;
                                        } else {
                                            str4 = o((String) list2.get(i9)).concat("/*");
                                        }
                                    }
                                    if (i9 == J8) {
                                        break;
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                            str3 = str4;
                        }
                    }
                    intent.setType(str3);
                    intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
                }
                if (str != null) {
                    intent.putExtra("android.intent.extra.TEXT", str);
                }
                if (str2 != null) {
                    intent.putExtra("android.intent.extra.SUBJECT", str2);
                }
                intent.addFlags(1);
                Intent createChooser = Intent.createChooser(intent, null, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SharePlusPendingIntent.class), ((Number) ((C1499h) this.f1100e).getValue()).intValue() | 134217728).getIntentSender());
                Context context2 = (AbstractActivityC0918A) this.f1097b;
                if (context2 == null) {
                    context2 = context;
                }
                List<ResolveInfo> queryIntentActivities = context2.getPackageManager().queryIntentActivities(createChooser, 65536);
                kotlin.jvm.internal.k.e(queryIntentActivities, "queryIntentActivities(...)");
                Iterator<T> it2 = queryIntentActivities.iterator();
                while (it2.hasNext()) {
                    String str5 = ((ResolveInfo) it2.next()).activityInfo.packageName;
                    Iterator<? extends Parcelable> it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        Uri uri = (Uri) it3.next();
                        Context context3 = (AbstractActivityC0918A) this.f1097b;
                        if (context3 == null) {
                            context3 = context;
                        }
                        context3.grantUriPermission(str5, uri, 3);
                    }
                }
                kotlin.jvm.internal.k.c(createChooser);
                y(createChooser);
                return;
            }
            File file2 = new File((String) it.next());
            try {
                String canonicalPath = file2.getCanonicalPath();
                kotlin.jvm.internal.k.c(canonicalPath);
                String canonicalPath2 = p().getCanonicalPath();
                kotlin.jvm.internal.k.e(canonicalPath2, "getCanonicalPath(...)");
                z8 = P7.p.D(canonicalPath, canonicalPath2);
            } catch (IOException unused) {
                z8 = false;
            }
            if (z8) {
                throw new IOException(v.k("Shared file can not be located in '", p().getCanonicalPath(), "'"));
            }
            File p10 = p();
            if (!p10.exists()) {
                p10.mkdirs();
            }
            File file3 = new File(p10, file2.getName());
            G7.c.x(file2, file3);
            AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f1097b;
            if (abstractActivityC0918A != null) {
                context = abstractActivityC0918A;
            }
            arrayList.add(FileProvider.d(context, (String) ((C1499h) this.f1099d).getValue(), file3));
        }
    }

    public void y(Intent intent) {
        Y6.i iVar;
        AbstractActivityC0918A abstractActivityC0918A = (AbstractActivityC0918A) this.f1097b;
        if (abstractActivityC0918A != null) {
            abstractActivityC0918A.startActivityForResult(intent, 22643);
            return;
        }
        intent.addFlags(268435456);
        L6.c cVar = (L6.c) this.f1098c;
        if (((AtomicBoolean) cVar.f4347c).compareAndSet(false, true) && (iVar = cVar.f4346b) != null) {
            iVar.c("dev.fluttercommunity.plus/share/unavailable");
            cVar.f4346b = null;
        }
        ((Context) this.f1096a).startActivity(intent);
    }

    public int z(int i9, int i10) {
        int i11;
        int i12;
        ArrayList arrayList = (ArrayList) this.f1097b;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0140a c0140a = (C0140a) arrayList.get(size);
            int i13 = c0140a.f4512a;
            if (i13 == 8) {
                int i14 = c0140a.f4513b;
                int i15 = c0140a.f4514c;
                if (i14 < i15) {
                    i12 = i14;
                    i11 = i15;
                } else {
                    i11 = i14;
                    i12 = i15;
                }
                if (i9 < i12 || i9 > i11) {
                    if (i9 < i14) {
                        if (i10 == 1) {
                            c0140a.f4513b = i14 + 1;
                            c0140a.f4514c = i15 + 1;
                        } else if (i10 == 2) {
                            c0140a.f4513b = i14 - 1;
                            c0140a.f4514c = i15 - 1;
                        }
                    }
                } else if (i12 == i14) {
                    if (i10 == 1) {
                        c0140a.f4514c = i15 + 1;
                    } else if (i10 == 2) {
                        c0140a.f4514c = i15 - 1;
                    }
                    i9++;
                } else {
                    if (i10 == 1) {
                        c0140a.f4513b = i14 + 1;
                    } else if (i10 == 2) {
                        c0140a.f4513b = i14 - 1;
                    }
                    i9--;
                }
            } else {
                int i16 = c0140a.f4513b;
                if (i16 <= i9) {
                    if (i13 == 1) {
                        i9 -= c0140a.f4514c;
                    } else if (i13 == 2) {
                        i9 += c0140a.f4514c;
                    }
                } else if (i10 == 1) {
                    c0140a.f4513b = i16 + 1;
                } else if (i10 == 2) {
                    c0140a.f4513b = i16 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            C0140a c0140a2 = (C0140a) arrayList.get(size2);
            int i17 = c0140a2.f4512a;
            B.f fVar = (B.f) this.f1096a;
            if (i17 == 8) {
                int i18 = c0140a2.f4514c;
                if (i18 == c0140a2.f4513b || i18 < 0) {
                    arrayList.remove(size2);
                    fVar.c(c0140a2);
                }
            } else if (c0140a2.f4514c <= 0) {
                arrayList.remove(size2);
                fVar.c(c0140a2);
            }
        }
        return i9;
    }

    public k(D1.c cVar, HashMap hashMap, HashMap hashMap2, HashMap hashMap3) {
        this.f1096a = cVar;
        this.f1099d = hashMap2;
        this.f1100e = hashMap3;
        this.f1098c = Collections.unmodifiableMap(hashMap);
        TreeSet treeSet = new TreeSet();
        int i9 = 0;
        cVar.d(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i9] = ((Long) it.next()).longValue();
            i9++;
        }
        this.f1097b = jArr;
    }
}
