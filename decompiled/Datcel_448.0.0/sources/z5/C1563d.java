package z5;

import A0.i;
import A0.t;
import J0.l;
import J0.r;
import J0.s;
import J2.C0086m;
import J2.L;
import J2.N;
import J5.B;
import L0.w;
import O4.j;
import R2.C;
import W0.h;
import W0.k;
import W0.m;
import W0.p;
import X4.C0310j;
import Z6.o;
import Z6.q;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Path;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import com.google.android.gms.internal.p002firebaseauthapi.zzae;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.components.ComponentRegistrar;
import com.google.protobuf.A;
import com.linn.datcel.R;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.Signature;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import r2.AbstractC1192f;
import v0.C1342E;
import x7.C1496e;
import y0.AbstractC1527v;

/* renamed from: z5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1563d implements p, A, s, K1.a, L1.c, j, k, Continuation, Z6.p {

    /* renamed from: b, reason: collision with root package name */
    public static C1563d f18059b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18060a;

    public /* synthetic */ C1563d(int i9) {
        this.f18060a = i9;
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static C f(Context context, String[] strArr, String str, B b9) {
        String[] t5 = t(context);
        int length = t5.length;
        int i9 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i9 >= length) {
                return null;
            }
            String str2 = t5[i9];
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                if (i10 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i10 = i11;
                }
            }
            if (zipFile != null) {
                int i12 = 0;
                while (true) {
                    int i13 = i12 + 1;
                    if (i12 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c3 = File.separatorChar;
                            sb.append(c3);
                            sb.append(str3);
                            sb.append(c3);
                            sb.append(str);
                            String sb2 = sb.toString();
                            b9.u("Looking for %s in APK %s...", sb2, str2);
                            ZipEntry entry = zipFile.getEntry(sb2);
                            if (entry != null) {
                                C c9 = new C(6);
                                c9.f5717b = zipFile;
                                c9.f5718c = entry;
                                return c9;
                            }
                        }
                        i12 = i13;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i9++;
        }
    }

    public static C0086m h() {
        return new C0086m(null, y7.s.C(new C1496e(2, null), new C1496e(4, null), new C1496e(9, null), new C1496e(17, null), new C1496e(341, null)), y7.s.C(new C1496e(102, null), new C1496e(190, null), new C1496e(412, null)), null, null, null);
    }

    public static I1.f j(h hVar, w wVar) {
        IOException iOException = (IOException) wVar.f4274b;
        if (!(iOException instanceof A0.w)) {
            return null;
        }
        int i9 = ((A0.w) iOException).f88d;
        if (i9 != 403 && i9 != 404 && i9 != 410 && i9 != 416 && i9 != 500 && i9 != 503) {
            return null;
        }
        if (hVar.a(1)) {
            return new I1.f(1, 300000L);
        }
        if (hVar.a(2)) {
            return new I1.f(2, 60000L);
        }
        return null;
    }

    public static Path l(float f9, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f9, f10);
        path.lineTo(f11, f12);
        return path;
    }

    public static long m(w wVar) {
        Throwable th = (IOException) wVar.f4274b;
        if ((th instanceof C1342E) || (th instanceof FileNotFoundException) || (th instanceof t) || (th instanceof m)) {
            return -9223372036854775807L;
        }
        int i9 = i.f32b;
        while (th != null) {
            if ((th instanceof i) && ((i) th).f33a == 2008) {
                return -9223372036854775807L;
            }
            th = th.getCause();
        }
        return Math.min((wVar.f4273a - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
    }

    public static String[] n(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c3 = File.separatorChar;
        sb.append(c3);
        sb.append("([^\\");
        sb.append(c3);
        sb.append("]*)");
        sb.append(c3);
        sb.append(str);
        Pattern compile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : t(context)) {
            try {
                Enumeration<? extends ZipEntry> entries = new ZipFile(new File(str2), 1).entries();
                while (entries.hasMoreElements()) {
                    Matcher matcher = compile.matcher(entries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static HashMap o(JSONObject jSONObject) {
        int optInt;
        HashSet hashSet;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int length = optJSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject optJSONObject = optJSONArray.optJSONObject(i9);
            if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet();
                    int length2 = optJSONArray2.length();
                    for (int i10 = 0; i10 < length2; i10++) {
                        int optInt2 = optJSONArray2.optInt(i10);
                        if (optInt2 != 0) {
                            hashSet.add(Integer.valueOf(optInt2));
                        }
                    }
                }
                hashMap.put(Integer.valueOf(optInt), hashSet);
            }
        }
        return hashMap;
    }

    public static void s() {
        File[] listFiles;
        if (N.A()) {
            return;
        }
        File p9 = E2.e.p();
        if (p9 == null) {
            listFiles = new File[0];
        } else {
            listFiles = p9.listFiles(new L(1));
            if (listFiles == null) {
                listFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            arrayList.add(D3.c.P(file));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((L2.d) next).a()) {
                arrayList2.add(next);
            }
        }
        List X6 = y7.g.X(arrayList2, new F0.a(5));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = AbstractC1192f.u(0, Math.min(X6.size(), 5)).iterator();
        while (((M7.e) it2).f4416c) {
            jSONArray.put(X6.get(((M7.e) it2).a()));
        }
        E2.e.I("crash_reports", jSONArray, new M2.b(1, X6));
    }

    public static String[] t(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // W0.p
    public Object D(Uri uri, A0.j jVar) {
        return Long.valueOf(AbstractC1527v.P(new BufferedReader(new InputStreamReader(jVar)).readLine()));
    }

    @Override // W0.k
    public void a() {
        synchronized (X0.b.f7333a) {
            Object obj = X0.b.f7334b;
            synchronized (obj) {
                if (X0.b.f7335c) {
                    return;
                }
                long a2 = X0.b.a();
                synchronized (obj) {
                    SystemClock.elapsedRealtime();
                    X0.b.f7336d = a2;
                    X0.b.f7335c = true;
                }
            }
        }
    }

    @Override // O4.j
    public Object e(String str, Provider provider) {
        switch (this.f18060a) {
            case 13:
                return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
            case 14:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            case 15:
                return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
            default:
                return provider == null ? Signature.getInstance(str) : Signature.getInstance(str, provider);
        }
    }

    public synchronized C0086m g() {
        C0086m c0086m;
        try {
            if (C0086m.f3565e == null) {
                C0086m.f3565e = h();
            }
            c0086m = C0086m.f3565e;
            kotlin.jvm.internal.k.d(c0086m, "null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
        } catch (Throwable th) {
            throw th;
        }
        return c0086m;
    }

    @Override // K1.a
    public CharSequence i(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (TextUtils.isEmpty(null)) {
            return editTextPreference.f9166a.getString(R.string.not_set);
        }
        return null;
    }

    public int k(int i9) {
        return i9 == 7 ? 6 : 3;
    }

    @Override // Z6.p
    public void onMethodCall(o oVar, q qVar) {
        switch (this.f18060a) {
            case 28:
                ((Y6.i) qVar).c(null);
                break;
            default:
                ((Y6.i) qVar).c(null);
                break;
        }
    }

    @Override // J0.s
    public p p(J0.o oVar, l lVar) {
        return new r(oVar, lVar);
    }

    public List q(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (Z4.a aVar : componentRegistrar.getComponents()) {
            String str = aVar.f8126a;
            if (str != null) {
                D0.b bVar = new D0.b(5, str, aVar);
                aVar = new Z4.a(str, aVar.f8127b, aVar.f8128c, aVar.f8129d, aVar.f8130e, bVar, aVar.f8132g);
            }
            arrayList.add(aVar);
        }
        return arrayList;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public /* synthetic */ Object then(Task task) {
        if (task.isSuccessful()) {
            return Tasks.forResult(null);
        }
        Exception exception = task.getException();
        return Tasks.forException(new C0310j("INTERNAL_ERROR", zzae.zzb(exception != null ? exception.getMessage() : StringUtils.EMPTY)));
    }

    @Override // J0.s
    public p x() {
        return new r(J0.o.f3382n, null);
    }

    public /* synthetic */ C1563d(Object obj, int i9) {
        this.f18060a = i9;
    }

    public C1563d() {
        this.f18060a = 1;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    @Override // W0.k
    public void b() {
    }

    @Override // L1.c
    public void r() {
    }

    @Override // L1.c
    public void d(int i9, Serializable serializable) {
    }
}
