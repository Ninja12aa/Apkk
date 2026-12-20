package J8;

import I8.AbstractC0635c;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.mlkit_common.z8;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;

/* JADX INFO: compiled from: SecretUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f3845a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f3846b = new Object();

    public static String a(String str) {
        String str2 = (String) f3845a.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }

    public static void b(Context context, String str) throws Throwable {
        String strA = c.a(context.getApplicationContext());
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            c("s", str, strA + "/files/s");
        } catch (IOException unused) {
            HMSLog.e("l", "save keyS IOException.");
        }
    }

    public static void c(String str, String str2, String str3) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        HMSLog.i("l", "save local secret key.");
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str3);
            AbstractC0635c.i(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.flush();
                    f3845a.put(str, str2);
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter2);
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStreamWriter = null;
        }
    }

    public static void d(String str, String str2, String str3, String str4, String str5, Context context) throws Throwable {
        String strA = c.a(context.getApplicationContext());
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            c("m", str, strA + "/files/math/m");
            c("p", str2, strA + "/files/panda/p");
            c("d", str3, strA + "/files/panda/d");
            c("t", str4, strA + "/files/math/t");
            c("s", str5, strA + "/files/s");
        } catch (IOException unused) {
            HMSLog.e("l", "save key IOException.");
        }
    }

    public static String e(Context context) {
        String strA;
        if (TextUtils.isEmpty(a("s"))) {
            HMSLog.i("l", "work key is empty, execute init.");
            g(context);
        }
        String strA2 = P8.a.a(a("s"), f());
        if (z8.c(strA2)) {
            return strA2;
        }
        synchronized (i.class) {
            strA = P8.a.a(a("s"), f());
            if (z8.c(strA)) {
                HMSLog.i("l", "keyS has been upgraded, no require operate again.");
            } else {
                strA = P8.a.a(a("s"), (byte[]) S8.d.a(a("m"), a("p"), a("d"), a("t")).f7865a.clone());
                if (z8.c(strA)) {
                    HMSLog.i("l", "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");
                    b(context, P8.a.c(strA, f()));
                } else {
                    strA = P8.a.a(a("s"), S8.a.a(a("m"), a("p"), a("d"), S8.c.b(a("t")), 32, false));
                    if (z8.c(strA)) {
                        HMSLog.i("l", "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");
                        b(context, P8.a.c(strA, f()));
                    } else {
                        HMSLog.e("l", "all mode unable to decrypt root key.");
                        strA = "";
                    }
                }
            }
        }
        return strA;
    }

    public static byte[] f() {
        return S8.a.a(a("m"), a("p"), a("d"), S8.c.b(a("t")), 32, true);
    }

    public static void g(Context context) {
        synchronized (f3846b) {
            try {
                h(context.getApplicationContext());
                if (!TextUtils.isEmpty(a("s"))) {
                    HMSLog.i("l", "The local secret is already in separate file mode.");
                    return;
                }
                File file = new File(c.a(context.getApplicationContext()) + "/shared_prefs/LocalAvengers.xml");
                if (file.exists()) {
                    if (file.exists() && !file.delete()) {
                        Log.e("IOUtil", "deleteSecure exception");
                    }
                    HMSLog.i("l", "destroy C, delete file LocalAvengers.xml.");
                }
                byte[] bArrB = S8.b.b(32);
                byte[] bArrB2 = S8.b.b(32);
                byte[] bArrB3 = S8.b.b(32);
                byte[] bArrB4 = S8.b.b(32);
                String strA = S8.c.a(bArrB);
                String strA2 = S8.c.a(bArrB2);
                String strA3 = S8.c.a(bArrB3);
                String strA4 = S8.c.a(bArrB4);
                d(strA, strA2, strA3, strA4, P8.a.c(S8.c.a(S8.b.b(32)), S8.a.a(strA, strA2, strA3, S8.c.b(strA4), 32, true)), context);
                HMSLog.i("l", "generate D.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void h(Context context) throws Throwable {
        if (!TextUtils.isEmpty(a("s"))) {
            HMSLog.i("l", "secretKeyCache not empty.");
            return;
        }
        HashMap map = f3845a;
        map.clear();
        String strA = c.a(context);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        String strD = AbstractC0635c.d(strA + "/files/math/m");
        String strD2 = AbstractC0635c.d(strA + "/files/panda/p");
        String strD3 = AbstractC0635c.d(strA + "/files/panda/d");
        String strD4 = AbstractC0635c.d(strA + "/files/math/t");
        String strD5 = AbstractC0635c.d(strA + "/files/s");
        if (z8.c(strD, strD2, strD3, strD4, strD5)) {
            map.put("m", strD);
            map.put("p", strD2);
            map.put("d", strD3);
            map.put("t", strD4);
            map.put("s", strD5);
        }
    }
}
