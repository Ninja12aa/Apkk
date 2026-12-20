package y3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.medallia.digital.mobilesdk.j3;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.Thread;
import java.lang.ref.SoftReference;
import java.net.CookieHandler;
import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLProtocolException;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import y3.x0;

/* loaded from: classes.dex */
public class x0 {

    /* renamed from: d, reason: collision with root package name */
    private static final androidx.collection.e f36369d = u();

    /* renamed from: e, reason: collision with root package name */
    private static final ConcurrentHashMap f36370e = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    private static b f36371f = new b(u3.g0.f34456a.i());

    /* renamed from: a, reason: collision with root package name */
    private final e f36372a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f36373b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList f36374c = new ArrayList();

    class a extends androidx.collection.e {
        a(int i10) {
            super(i10);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.collection.e
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String str, Bitmap bitmap) {
            if (bitmap != null) {
                return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
            }
            return 0;
        }
    }

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Context f36375a;

        /* renamed from: b, reason: collision with root package name */
        private File f36376b;

        class a implements Comparator {
            a() {
            }

            @Override // java.util.Comparator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compare(C0324b c0324b, C0324b c0324b2) {
                return Long.compare(c0324b.f36380c, c0324b2.f36380c);
            }
        }

        /* renamed from: y3.x0$b$b, reason: collision with other inner class name */
        private static class C0324b {

            /* renamed from: a, reason: collision with root package name */
            File f36378a;

            /* renamed from: b, reason: collision with root package name */
            long f36379b;

            /* renamed from: c, reason: collision with root package name */
            long f36380c;

            private C0324b() {
            }

            /* synthetic */ C0324b(a aVar) {
                this();
            }
        }

        public b(Context context) {
            this.f36375a = context;
        }

        private synchronized File c() {
            try {
                if (this.f36376b == null) {
                    File file = new File(this.f36375a.getCacheDir(), "ImageLoader");
                    if (!file.exists() && !file.mkdirs()) {
                        u3.g0.f34465j.t("ImageLoader", "Could not create ImageLoader cache dir! All operations will fail.");
                    }
                    this.f36376b = file;
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.f36376b;
        }

        private static String e(String str) {
            if (str == null) {
                return str;
            }
            for (int i10 = 0; i10 < 14; i10++) {
                str = str.replace("|\\?*<\":>+[]/' ".charAt(i10), '_');
            }
            return str.length() > 127 ? str.substring(str.length() - j3.f23712d) : str;
        }

        void a() {
            b(c());
        }

        void b(File file) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length <= 0) {
                return;
            }
            u3.g0.f34465j.b("Clear Cache Directory: " + file.getPath());
            for (File file2 : listFiles) {
                if (!file2.isDirectory()) {
                    FileUtils.deleteQuietly(file2);
                }
            }
        }

        File d(String str) {
            return new File(c(), e(str));
        }

        void f() {
            g(c());
        }

        void g(File file) {
            if (u3.g0.f34458c.l()) {
                throw new IllegalStateException("This method must be called from a background thread.");
            }
            long sizeOfDirectory = FileUtils.sizeOfDirectory(file);
            if (sizeOfDirectory > 52428800) {
                u3.g0.f34465j.b("Trim cache directory : " + file.getPath());
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    ArrayList arrayList = new ArrayList();
                    for (File file2 : listFiles) {
                        if (!file2.isDirectory()) {
                            C0324b c0324b = new C0324b(null);
                            c0324b.f36378a = file2;
                            c0324b.f36380c = file2.lastModified();
                            c0324b.f36379b = file2.length();
                            arrayList.add(c0324b);
                        }
                    }
                    Collections.sort(arrayList, new a());
                    while (arrayList.size() > 0 && sizeOfDirectory > 26214400) {
                        C0324b c0324b2 = (C0324b) arrayList.get(0);
                        FileUtils.deleteQuietly(c0324b2.f36378a);
                        sizeOfDirectory -= c0324b2.f36379b;
                        arrayList.remove(0);
                    }
                }
            }
        }
    }

    public static class c {

        /* renamed from: c, reason: collision with root package name */
        private static final c f36381c = new c(null, false);

        /* renamed from: a, reason: collision with root package name */
        private final File f36382a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f36383b;

        private c(File file, boolean z10) {
            this.f36382a = file;
            this.f36383b = z10;
        }

        public void b() {
            File file;
            if (!this.f36383b || (file = this.f36382a) == null) {
                return;
            }
            FileUtils.deleteQuietly(file);
        }

        public boolean c() {
            File file = this.f36382a;
            return file != null && file.exists();
        }

        public File d() {
            return this.f36382a;
        }

        /* synthetic */ c(File file, boolean z10, a aVar) {
            this(file, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class d extends Thread {
        private d() {
        }

        private void b(g4.k kVar) {
            e(new f(x0.this.f36373b, kVar));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void c(a4.i iVar, File file) {
            ((g4.j) iVar.a()).setGifImageFile(file);
        }

        private void d(Drawable drawable, a4.i iVar, boolean z10) {
            new a4.a(iVar, z10).a(drawable);
        }

        private void e(Runnable runnable) {
            u3.g0.f34458c.h(runnable);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0135 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0000 A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            final a4.i iVar;
            while (true) {
                try {
                    synchronized (x0.this.f36372a.f36385a) {
                        while (x0.this.f36372a.f36385a.size() == 0) {
                            try {
                                x0.this.f36372a.f36385a.wait();
                            } finally {
                            }
                        }
                        iVar = (a4.i) x0.this.f36372a.f36385a.get(0);
                        x0.this.f36372a.f36385a.remove(0);
                    }
                    if (iVar.d()) {
                        final File r10 = x0.this.r(iVar.b());
                        if (iVar.d()) {
                            if (r10 != null) {
                                String b10 = iVar.b();
                                String str = null;
                                if (x3.v.d(b10) && b10.endsWith(".tmp")) {
                                    try {
                                        FileInputStream fileInputStream = new FileInputStream(r10);
                                        try {
                                            str = URLConnection.guessContentTypeFromStream(new BufferedInputStream(fileInputStream));
                                            fileInputStream.close();
                                        } catch (Throwable th) {
                                            try {
                                                fileInputStream.close();
                                            } catch (Throwable th2) {
                                                th.addSuppressed(th2);
                                            }
                                            throw th;
                                        }
                                    } catch (IOException e10) {
                                        u3.g0.f34465j.w(e10);
                                    }
                                }
                                if (x3.v.d(b10) && b10.endsWith(".gif") && (iVar.a() instanceof g4.j)) {
                                    e(new Runnable() { // from class: y3.y0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            x0.d.c(a4.i.this, r10);
                                        }
                                    });
                                } else if ((x3.v.d(b10) && b10.endsWith(".svg")) || "application/xml".equals(str)) {
                                    try {
                                        FileInputStream fileInputStream2 = new FileInputStream(r10);
                                        try {
                                            d(new PictureDrawable(e2.g.i(fileInputStream2).n()), iVar, true);
                                            fileInputStream2.close();
                                        } catch (Throwable th3) {
                                            try {
                                                fileInputStream2.close();
                                            } catch (Throwable th4) {
                                                th3.addSuppressed(th4);
                                            }
                                            throw th3;
                                        }
                                    } catch (e2.j | IOException e11) {
                                        u3.g0.f34465j.w(e11);
                                    }
                                } else {
                                    Bitmap h10 = x0.h(r10, 0, iVar.c(), true);
                                    if (h10 != null) {
                                        x0.y(iVar.b(), h10);
                                        d(new BitmapDrawable(x0.this.f36373b.getResources(), h10), iVar, false);
                                    }
                                }
                                if (!Thread.interrupted()) {
                                    return;
                                }
                            }
                            b(iVar.a());
                            if (!Thread.interrupted()) {
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }

        /* synthetic */ d(x0 x0Var, a aVar) {
            this();
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private final ArrayList f36385a;

        private e() {
            this.f36385a = new ArrayList();
        }

        public void b(g4.k kVar) {
            int i10 = 0;
            for (int size = this.f36385a.size() - 1; size >= 0; size--) {
                if (this.f36385a.get(size) != null && ((a4.i) this.f36385a.get(size)).a() == kVar) {
                    this.f36385a.remove(size);
                    i10++;
                }
            }
            if (i10 != 0) {
                u3.g0.f34465j.h("ImageLoader", String.format("Cancel() cleared %s pending operations.", Integer.valueOf(i10)));
            }
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }

    private static class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private final Context f36386a;

        /* renamed from: b, reason: collision with root package name */
        private final g4.k f36387b;

        f(Context context, g4.k kVar) {
            this.f36386a = context;
            this.f36387b = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Drawable d10 = u3.g0.f34471p.d(this.f36386a, "imageStub");
            y4.c.h(this.f36387b);
            y4.c.f(this.f36387b, d10, true);
        }
    }

    public x0(Context context) {
        a aVar = null;
        this.f36372a = new e(aVar);
        this.f36373b = context;
        for (int i10 = 0; i10 < 2; i10++) {
            d dVar = new d(this, aVar);
            dVar.setPriority(4);
            this.f36374c.add(dVar);
        }
    }

    public static void B() {
        f36371f.f();
    }

    public static void C(File file) {
        if (file.exists()) {
            f36371f.g(file);
        }
    }

    public static void e() {
        f();
        File cacheDir = u3.g0.f34456a.i().getCacheDir();
        if (cacheDir.exists()) {
            f36371f.b(cacheDir);
        }
        f36371f.a();
    }

    public static void f() {
        f36369d.evictAll();
        f36370e.clear();
    }

    private static void g(CookieManager cookieManager) {
        List<HttpCookie> cookies = u3.g0.f34461f.k().getCookieStore().getCookies();
        CookieStore cookieStore = cookieManager.getCookieStore();
        for (HttpCookie httpCookie : cookies) {
            HttpCookie httpCookie2 = new HttpCookie(httpCookie.getName(), httpCookie.getValue());
            httpCookie2.setPath(httpCookie.getPath());
            httpCookie2.setDomain(httpCookie.getDomain());
            httpCookie2.setVersion(httpCookie.getVersion());
            try {
                cookieStore.add(new URI(httpCookie.getDomain()), httpCookie2);
            } catch (URISyntaxException e10) {
                u3.g0.f34465j.w(e10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap h(File file, int i10, boolean z10, boolean z11) {
        Bitmap w10 = w(file, i10, z10);
        return (w10 == null || !z11) ? w10 : v(file, w10);
    }

    public static x0 j(Context context) {
        com.genexus.android.core.activities.a0 a0Var = (com.genexus.android.core.activities.a0) n5.d.a(com.genexus.android.core.activities.a0.class, context);
        if (a0Var != null) {
            return a0Var.G();
        }
        throw new IllegalArgumentException(String.format("Context '%s' does not have an ImageLoader.", context));
    }

    public static Drawable l(Context context, String str) {
        ConcurrentHashMap concurrentHashMap = f36370e;
        SoftReference softReference = (SoftReference) concurrentHashMap.get(str);
        if (softReference == null) {
            return null;
        }
        Drawable drawable = (Drawable) softReference.get();
        if (drawable == null) {
            concurrentHashMap.remove(str);
        }
        return drawable instanceof BitmapDrawable ? new BitmapDrawable(context.getResources(), ((BitmapDrawable) drawable).getBitmap()) : drawable;
    }

    public static File m(String str) {
        return f36371f.d(str);
    }

    public static Drawable n(Context context, String str, String str2, boolean z10) {
        Drawable drawable;
        try {
            Drawable l10 = l(context, str);
            if (l10 != null) {
                return l10;
            }
            u3.g0.f34465j.b(" getDrawable " + str);
            x();
            InputStream openStream = new URL(str).openStream();
            try {
                if (z10) {
                    new BitmapFactory.Options().inDensity = 240;
                    drawable = o(context.getResources(), openStream, str2);
                } else {
                    Drawable o10 = o(null, openStream, str2);
                    if (o10 instanceof BitmapDrawable) {
                        ((BitmapDrawable) o10).setTargetDensity(context.getResources().getDisplayMetrics());
                    }
                    drawable = o10;
                }
                IOUtils.closeQuietly(openStream);
                f36370e.put(str, new SoftReference(drawable));
                return drawable;
            } catch (Throwable th) {
                IOUtils.closeQuietly(openStream);
                throw th;
            }
        } catch (IOException e10) {
            u3.g0.f34465j.j("ImageLoader", "Exception during getDrawable()", e10);
            return null;
        } catch (OutOfMemoryError e11) {
            f();
            u3.g0.f34465j.j("ImageLoader", String.format("Out of memory reading '%s'.", str), e11);
            return null;
        }
    }

    private static Drawable o(Resources resources, InputStream inputStream, String str) {
        if (!str.toLowerCase().endsWith(".svg")) {
            return resources == null ? Drawable.createFromStream(inputStream, str) : Drawable.createFromResourceStream(resources, null, inputStream, str);
        }
        try {
            return new PictureDrawable(e2.g.i(inputStream).n());
        } catch (e2.j e10) {
            throw new IOException(e10);
        }
    }

    private static Bitmap p(String str) {
        Bitmap bitmap;
        androidx.collection.e eVar = f36369d;
        synchronized (eVar) {
            bitmap = (Bitmap) eVar.get(str);
        }
        return bitmap;
    }

    public static c q(Context context, String str) {
        boolean z10 = false;
        a aVar = null;
        if (x3.v.h(str, "file://")) {
            return new c(new File(str.substring(7)), z10, aVar);
        }
        if (n2.k(str)) {
            return new c(new File(str), z10, aVar);
        }
        Uri parse = Uri.parse(str);
        if (n5.f.a(parse)) {
            try {
                return new c(n5.f.b(context, parse, context.getCacheDir()), true, aVar);
            } catch (IOException e10) {
                u3.g0.f34465j.e("Error getting file from imagePath", e10);
                return c.f36381c;
            }
        }
        String i10 = u3.g0.f34456a.get().f27247h.i(str);
        File m10 = m(i10);
        if (!m10.exists()) {
            try {
                m10 = f36371f.d(i10);
                u3.g0.f34465j.b(" getImageFile " + i10);
                x();
                InputStream openStream = new URL(i10).openStream();
                FileOutputStream fileOutputStream = new FileOutputStream(m10);
                IOUtils.copy(openStream, fileOutputStream);
                fileOutputStream.close();
                openStream.close();
            } catch (IOException e11) {
                u3.g0.f34465j.j("ImageLoader", "Exception during getImage()", e11);
                return c.f36381c;
            }
        }
        return new c(m10, z10, aVar);
    }

    private static int s(BitmapFactory.Options options) {
        int f10 = u3.g0.f34458c.f((int) (r0.j() * 1.5d));
        int i10 = options.outWidth;
        int i11 = options.outHeight;
        int i12 = 1;
        int i13 = i11;
        int i14 = i10;
        while (true) {
            if (i14 <= f10 && i13 <= f10) {
                return i12;
            }
            i12++;
            i14 = i10 / i12;
            i13 = i11 / i12;
        }
    }

    private static BitmapFactory.Options t(int i10) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i10;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inTempStorage = new byte[16384];
        return options;
    }

    private static androidx.collection.e u() {
        return new a(((int) (Runtime.getRuntime().maxMemory() / FileUtils.ONE_KB)) / 8);
    }

    private static Bitmap v(File file, Bitmap bitmap) {
        if (file == null || !file.exists() || bitmap == null) {
            throw new IllegalArgumentException("Invalid parameters for internalApplyExifRotation().");
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilenameUtils.getExtension(file.getAbsolutePath()));
        if (mimeTypeFromExtension == null || !mimeTypeFromExtension.equals("image/jpeg")) {
            return bitmap;
        }
        try {
            int f10 = new e0.a(file.getAbsolutePath()).f("Orientation", 1);
            if (f10 == 1) {
                return bitmap;
            }
            Matrix matrix = new Matrix();
            if (f10 == 6) {
                matrix.setRotate(90.0f);
            } else if (f10 == 3) {
                matrix.setRotate(180.0f);
            } else if (f10 == 8) {
                matrix.setRotate(270.0f);
            }
            if (matrix.isIdentity()) {
                return bitmap;
            }
            Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
            bitmap.recycle();
            return createBitmap;
        } catch (IOException e10) {
            e = e10;
            u3.g0.f34465j.r("ImageLoader", "Exception trying to apply EXIF orientation; returning original bitmap", e);
            return bitmap;
        } catch (OutOfMemoryError e11) {
            e = e11;
            u3.g0.f34465j.r("ImageLoader", "Exception trying to apply EXIF orientation; returning original bitmap", e);
            return bitmap;
        }
    }

    private static Bitmap w(File file, int i10, boolean z10) {
        u3.q qVar;
        String format;
        if (file != null && file.exists()) {
            try {
                if (z10) {
                    BitmapFactory.Options t10 = t(1);
                    FileInputStream fileInputStream = new FileInputStream(file);
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, t10);
                        fileInputStream.close();
                        return decodeStream;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    BitmapFactory.decodeStream(fileInputStream2, null, options);
                    fileInputStream2.close();
                    if (i10 == 0) {
                        i10 = s(options);
                    }
                    BitmapFactory.Options t11 = t(i10);
                    FileInputStream fileInputStream3 = new FileInputStream(file);
                    Bitmap decodeStream2 = BitmapFactory.decodeStream(fileInputStream3, null, t11);
                    fileInputStream3.close();
                    if (decodeStream2 == null) {
                        u3.g0.f34465j.b("Failed when attempting to decode image: " + file.getAbsolutePath());
                        return null;
                    }
                    if (decodeStream2.getWidth() != 0 && decodeStream2.getHeight() != 0) {
                        int i11 = options.outWidth / i10;
                        int i12 = options.outHeight / i10;
                        if (i11 >= t11.outWidth && i12 >= t11.outHeight) {
                            return decodeStream2;
                        }
                        u3.g0.f34465j.b("Using createScaledBitmap to resize to scale " + i10);
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(decodeStream2, i11, i12, true);
                        decodeStream2.recycle();
                        return createScaledBitmap;
                    }
                    u3.g0.f34465j.b("Image was decoded but width or height is equal to 0: " + file.getAbsolutePath());
                    return null;
                } catch (Throwable th3) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (IOException e10) {
                e = e10;
                qVar = u3.g0.f34465j;
                format = String.format("IOException decoding file '%s'.", file.getName());
                qVar.j("ImageLoader", format, e);
                return null;
            } catch (OutOfMemoryError e11) {
                e = e11;
                f();
                qVar = u3.g0.f34465j;
                format = String.format("Out of memory decoding file '%s'.", file.getName());
                qVar.j("ImageLoader", format, e);
                return null;
            }
        }
        return null;
    }

    private static void x() {
        CookieManager cookieManager = new CookieManager();
        g(cookieManager);
        CookieHandler.setDefault(cookieManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void y(String str, Bitmap bitmap) {
        androidx.collection.e eVar = f36369d;
        synchronized (eVar) {
            eVar.put(str, bitmap);
        }
    }

    private void z(String str, g4.k kVar, boolean z10, boolean z11) {
        a4.i iVar = new a4.i(str, kVar, z10, z11);
        synchronized (this.f36372a.f36385a) {
            this.f36372a.b(kVar);
            this.f36372a.f36385a.add(iVar);
            this.f36372a.f36385a.notifyAll();
        }
        Iterator it = this.f36374c.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.getState() == Thread.State.NEW) {
                dVar.start();
            }
        }
    }

    public void A() {
        Iterator it = this.f36374c.iterator();
        while (it.hasNext()) {
            ((d) it.next()).interrupt();
        }
    }

    public void i(String str, g4.k kVar, boolean z10, boolean z11, boolean z12) {
        Bitmap p10 = !z11 ? p(str) : null;
        if (p10 != null) {
            y4.c.h(kVar);
            kVar.setImageBitmap(p10);
        } else {
            if (z10) {
                y4.c.g(kVar);
            }
            z(str, kVar, z11, z12);
        }
    }

    public Bitmap k(String str, boolean z10) {
        File r10 = r(str);
        if (r10 == null) {
            return null;
        }
        Bitmap h10 = h(r10, 0, z10, true);
        if (h10 != null) {
            y(str, h10);
        }
        return h10;
    }

    public File r(String str) {
        InputStream openStream;
        if (n2.k(str)) {
            if (str.startsWith("file")) {
                str = Uri.parse(str).getPath();
            }
            return new File(str);
        }
        File m10 = m(str);
        if (m10.exists()) {
            return m10;
        }
        try {
            Uri parse = Uri.parse(str);
            if (FirebaseAnalytics.Param.CONTENT.equalsIgnoreCase(parse.getScheme())) {
                openStream = this.f36373b.getContentResolver().openInputStream(parse);
            } else {
                u3.g0.f34465j.b(" getInputFile " + str);
                x();
                openStream = new URL(str).openStream();
            }
            try {
                if (openStream == null) {
                    u3.g0.f34465j.t("ImageLoader", "Could not open input stream from " + str);
                    return null;
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(m10);
                    try {
                        IOUtils.copy(openStream, fileOutputStream);
                        fileOutputStream.close();
                        openStream.close();
                        return m10;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (SSLProtocolException e10) {
                    if (!x3.v.d(u3.g0.f34456a.get().f27247h.w())) {
                        throw e10;
                    }
                    u3.g0.f34465j.t("VisualTesting", "IOUtils.copy(is, os) failed, retrying with os.write(IOUtils.toByteArray(is))...");
                    openStream.close();
                    openStream = new URL(str).openStream();
                    FileOutputStream fileOutputStream2 = new FileOutputStream(m10);
                    try {
                        fileOutputStream2.write(IOUtils.toByteArray(openStream));
                        u3.g0.f34465j.v("VisualTesting", "os.write(IOUtils.toByteArray(is)) succeeded");
                        fileOutputStream2.close();
                        openStream.close();
                        return m10;
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                openStream.close();
                throw th3;
            }
        } catch (InterruptedIOException unused) {
            u3.g0.f34465j.t("ImageLoader", "InterruptedIOException during getInputFile(), loading " + str + " canceled ");
            FileUtils.deleteQuietly(m10);
            return null;
        } catch (IOException e11) {
            u3.g0.f34465j.j("ImageLoader", "Exception during getInputFile(), loading " + str, e11);
            FileUtils.deleteQuietly(m10);
            return null;
        }
    }
}
