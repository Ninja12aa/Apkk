package k1;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.google.mlkit.common.sdkinternal.Constants;
import com.medallia.digital.mobilesdk.o2;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    private static final Map f29994a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private static final Set f29995b = new HashSet();

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f29996c = {80, 75, 3, 4};

    public static y A(Context context, ZipInputStream zipInputStream, String str, boolean z10) {
        try {
            return B(context, zipInputStream, str);
        } finally {
            if (z10) {
                w1.l.c(zipInputStream);
            }
        }
    }

    private static y B(Context context, ZipInputStream zipInputStream, String str) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            i iVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (!name.contains("__MACOSX") && !nextEntry.getName().equalsIgnoreCase(Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME)) {
                    if (nextEntry.getName().contains(".json")) {
                        iVar = (i) s(v1.c.n(kb.q.d(kb.q.k(zipInputStream))), null, false).b();
                    } else {
                        if (!name.contains(".png") && !name.contains(".webp") && !name.contains(".jpg") && !name.contains(".jpeg")) {
                            if (name.contains(".ttf") || name.contains(".otf")) {
                                String[] split = name.split(o2.f23978c);
                                String str2 = split[split.length - 1];
                                String str3 = str2.split("\\.")[0];
                                File file = new File(context.getCacheDir(), str2);
                                new FileOutputStream(file);
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    try {
                                        byte[] bArr = new byte[4096];
                                        while (true) {
                                            int read = zipInputStream.read(bArr);
                                            if (read == -1) {
                                                break;
                                            }
                                            fileOutputStream.write(bArr, 0, read);
                                        }
                                        fileOutputStream.flush();
                                        fileOutputStream.close();
                                    } catch (Throwable th) {
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    w1.f.d("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                                }
                                Typeface createFromFile = Typeface.createFromFile(file);
                                if (!file.delete()) {
                                    w1.f.c("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                                }
                                hashMap2.put(str3, createFromFile);
                            }
                        }
                        String[] split2 = name.split(o2.f23978c);
                        hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                    nextEntry = zipInputStream.getNextEntry();
                }
                zipInputStream.closeEntry();
                nextEntry = zipInputStream.getNextEntry();
            }
            if (iVar == null) {
                return new y((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                u j10 = j(iVar, (String) entry.getKey());
                if (j10 != null) {
                    j10.f(w1.l.l((Bitmap) entry.getValue(), j10.e(), j10.c()));
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z10 = false;
                for (p1.c cVar : iVar.g().values()) {
                    if (cVar.a().equals(entry2.getKey())) {
                        cVar.e((Typeface) entry2.getValue());
                        z10 = true;
                    }
                }
                if (!z10) {
                    w1.f.c("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (hashMap.isEmpty()) {
                Iterator it = iVar.j().entrySet().iterator();
                while (it.hasNext()) {
                    u uVar = (u) ((Map.Entry) it.next()).getValue();
                    if (uVar == null) {
                        return null;
                    }
                    String b10 = uVar.b();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (b10.startsWith("data:") && b10.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(b10.substring(b10.indexOf(44) + 1), 0);
                            uVar.f(BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
                        } catch (IllegalArgumentException e10) {
                            w1.f.d("data URL did not have correct base64 format.", e10);
                            return null;
                        }
                    }
                }
            }
            if (str != null) {
                p1.g.b().c(str, iVar);
            }
            return new y(iVar);
        } catch (IOException e11) {
            return new y((Throwable) e11);
        }
    }

    private static boolean C(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    private static Boolean D(kb.h hVar) {
        try {
            kb.h peek = hVar.peek();
            for (byte b10 : f29996c) {
                if (peek.readByte() != b10) {
                    return Boolean.FALSE;
                }
            }
            peek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            w1.f.b("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y E(i iVar) {
        return new y(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void F(String str, AtomicBoolean atomicBoolean, i iVar) {
        Map map = f29994a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void G(String str, AtomicBoolean atomicBoolean, Throwable th) {
        Map map = f29994a;
        map.remove(str);
        atomicBoolean.set(true);
        if (map.size() == 0) {
            M(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y K(WeakReference weakReference, Context context, int i10, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return w(context, i10, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y L(Context context, String str, String str2) {
        y c10 = e.h(context).c(context, str, str2);
        if (str2 != null && c10.b() != null) {
            p1.g.b().c(str2, (i) c10.b());
        }
        return c10;
    }

    private static void M(boolean z10) {
        ArrayList arrayList = new ArrayList(f29995b);
        if (arrayList.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(arrayList.get(0));
        throw null;
    }

    private static String N(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(C(context) ? "_night_" : "_day_");
        sb2.append(i10);
        return sb2.toString();
    }

    private static com.airbnb.lottie.p i(final String str, Callable callable, Runnable runnable) {
        final i a10 = str == null ? null : p1.g.b().a(str);
        com.airbnb.lottie.p pVar = a10 != null ? new com.airbnb.lottie.p(new Callable() { // from class: k1.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y E;
                E = r.E(i.this);
                return E;
            }
        }) : null;
        if (str != null) {
            Map map = f29994a;
            if (map.containsKey(str)) {
                pVar = (com.airbnb.lottie.p) map.get(str);
            }
        }
        if (pVar != null) {
            if (runnable != null) {
                runnable.run();
            }
            return pVar;
        }
        com.airbnb.lottie.p pVar2 = new com.airbnb.lottie.p(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            pVar2.d(new v() { // from class: k1.n
                @Override // k1.v
                public final void a(Object obj) {
                    r.F(str, atomicBoolean, (i) obj);
                }
            });
            pVar2.c(new v() { // from class: k1.o
                @Override // k1.v
                public final void a(Object obj) {
                    r.G(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                Map map2 = f29994a;
                map2.put(str, pVar2);
                if (map2.size() == 1) {
                    M(false);
                }
            }
        }
        return pVar2;
    }

    private static u j(i iVar, String str) {
        for (u uVar : iVar.j().values()) {
            if (uVar.b().equals(str)) {
                return uVar;
            }
        }
        return null;
    }

    public static com.airbnb.lottie.p k(Context context, String str) {
        return l(context, str, "asset_" + str);
    }

    public static com.airbnb.lottie.p l(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return i(str2, new Callable() { // from class: k1.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y n10;
                n10 = r.n(applicationContext, str, str2);
                return n10;
            }
        }, null);
    }

    public static y m(Context context, String str) {
        return n(context, str, "asset_" + str);
    }

    public static y n(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return p(context.getAssets().open(str), str2);
            }
            return z(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new y((Throwable) e10);
        }
    }

    public static com.airbnb.lottie.p o(final InputStream inputStream, final String str) {
        return i(str, new Callable() { // from class: k1.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y p10;
                p10 = r.p(inputStream, str);
                return p10;
            }
        }, new Runnable() { // from class: k1.l
            @Override // java.lang.Runnable
            public final void run() {
                w1.l.c(inputStream);
            }
        });
    }

    public static y p(InputStream inputStream, String str) {
        return q(inputStream, str, true);
    }

    public static y q(InputStream inputStream, String str, boolean z10) {
        try {
            return r(v1.c.n(kb.q.d(kb.q.k(inputStream))), str);
        } finally {
            if (z10) {
                w1.l.c(inputStream);
            }
        }
    }

    public static y r(v1.c cVar, String str) {
        return s(cVar, str, true);
    }

    private static y s(v1.c cVar, String str, boolean z10) {
        try {
            try {
                i a10 = u1.w.a(cVar);
                if (str != null) {
                    p1.g.b().c(str, a10);
                }
                y yVar = new y(a10);
                if (z10) {
                    w1.l.c(cVar);
                }
                return yVar;
            } catch (Exception e10) {
                y yVar2 = new y((Throwable) e10);
                if (z10) {
                    w1.l.c(cVar);
                }
                return yVar2;
            }
        } catch (Throwable th) {
            if (z10) {
                w1.l.c(cVar);
            }
            throw th;
        }
    }

    public static com.airbnb.lottie.p t(Context context, int i10) {
        return u(context, i10, N(context, i10));
    }

    public static com.airbnb.lottie.p u(Context context, final int i10, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return i(str, new Callable() { // from class: k1.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y K;
                K = r.K(weakReference, applicationContext, i10, str);
                return K;
            }
        }, null);
    }

    public static y v(Context context, int i10) {
        return w(context, i10, N(context, i10));
    }

    public static y w(Context context, int i10, String str) {
        try {
            kb.h d10 = kb.q.d(kb.q.k(context.getResources().openRawResource(i10)));
            return D(d10).booleanValue() ? z(context, new ZipInputStream(d10.V0()), str) : p(d10.V0(), str);
        } catch (Resources.NotFoundException e10) {
            return new y((Throwable) e10);
        }
    }

    public static com.airbnb.lottie.p x(Context context, String str) {
        return y(context, str, "url_" + str);
    }

    public static com.airbnb.lottie.p y(final Context context, final String str, final String str2) {
        return i(str2, new Callable() { // from class: k1.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                y L;
                L = r.L(context, str, str2);
                return L;
            }
        }, null);
    }

    public static y z(Context context, ZipInputStream zipInputStream, String str) {
        return A(context, zipInputStream, str, true);
    }
}
