package B;

import H.C0111y0;
import H.InterfaceC0078h0;
import H.InterfaceC0080i0;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.Surface;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.lifecycle.C0724w;
import androidx.lifecycle.EnumC0717o;
import e.C0913e;
import io.sentry.JsonObjectReader;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.android.core.C1117h0;
import io.sentry.android.core.C1119i0;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.Executor;
import m0.AbstractC1394c;
import p.C1532d;
import p.C1534f;
import u2.C1811j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0006d implements InterfaceC0080i0, u2.p {

    /* renamed from: H, reason: collision with root package name */
    public boolean f235H;

    /* renamed from: L, reason: collision with root package name */
    public Object f236L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f237M;

    public C0006d() {
        this.f237M = new Object();
    }

    public static boolean a(E e5, E e6) {
        boolean b6 = e6.b();
        int i6 = e6.f113a;
        AbstractC1394c.f("Fully specified range is not actually fully specified.", b6);
        int i7 = e5.f113a;
        if (i7 != 2 || i6 != 1) {
            if (i7 == 2 || i7 == 0 || i7 == i6) {
                int i8 = e5.f114b;
                if (i8 == 0 || i8 == e6.f114b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean b(E e5, E e6, HashSet hashSet) {
        if (!hashSet.contains(e6)) {
            E1.x.a("DynamicRangeResolver", "Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + e5 + "\nCandidate dynamic range:\n  " + e6);
            return false;
        }
        return a(e5, e6);
    }

    public static E d(E e5, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (e5.f113a != 1) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                E e6 = (E) it.next();
                AbstractC1394c.e("Fully specified DynamicRange cannot be null.", e6);
                int i6 = e6.f113a;
                AbstractC1394c.f("Fully specified DynamicRange must have fully defined encoding.", e6.b());
                if (i6 != 1 && b(e5, e6, hashSet)) {
                    return e6;
                }
            }
            return null;
        }
        return null;
    }

    public static void k(BufferedInputStream bufferedInputStream, long j) {
        while (j > 0) {
            long skip = bufferedInputStream.skip(j);
            if (skip == 0) {
                if (bufferedInputStream.read() != -1) {
                    j--;
                } else {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
            } else {
                j -= skip;
            }
        }
    }

    public static void l(HashSet hashSet, E e5, w.c cVar) {
        AbstractC1394c.f("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set c6 = ((w.b) cVar.f13853a).c(e5);
        if (!c6.isEmpty()) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet.retainAll(c6);
            if (hashSet.isEmpty()) {
                throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + e5 + "\nConstraints:\n  " + TextUtils.join("\n  ", c6) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public void E() {
        synchronized (this.f237M) {
            this.f235H = true;
            ((ImageReader) this.f236L).setOnImageAvailableListener(null, null);
        }
    }

    @Override // H.InterfaceC0080i0
    public int L() {
        int maxImages;
        synchronized (this.f237M) {
            maxImages = ((ImageReader) this.f236L).getMaxImages();
        }
        return maxImages;
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 O() {
        Image image;
        synchronized (this.f237M) {
            try {
                image = ((ImageReader) this.f236L).acquireNextImage();
            } catch (RuntimeException e5) {
                if ("ImageReaderContext is not initialized".equals(e5.getMessage())) {
                    image = null;
                } else {
                    throw e5;
                }
            }
            if (image == null) {
                return null;
            }
            return new C0000a(image);
        }
    }

    @Override // u2.p
    public void accept(Object obj, Object obj2) {
        C1811j c1811j;
        boolean z3;
        s2.d dVar;
        L2.h hVar = (L2.h) obj;
        b3.j jVar = (b3.j) obj2;
        synchronized (this) {
            c1811j = (C1811j) ((u2.l) this.f236L).f13538c;
            z3 = this.f235H;
            u2.l lVar = (u2.l) this.f236L;
            dVar = null;
            lVar.f13537b = null;
            lVar.f13538c = null;
        }
        if (c1811j == null) {
            jVar.b(Boolean.FALSE);
            return;
        }
        synchronized (hVar.f1883z) {
            try {
                L2.g gVar = (L2.g) hVar.f1883z.remove(c1811j);
                if (gVar == null) {
                    jVar.b(Boolean.FALSE);
                    return;
                }
                u2.l m6 = gVar.f1880f.m();
                m6.f13537b = null;
                m6.f13538c = null;
                if (z3) {
                    s2.d[] h6 = hVar.h();
                    if (h6 != null) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= h6.length) {
                                break;
                            }
                            s2.d dVar2 = h6[i6];
                            if ("location_updates_with_callback".equals(dVar2.f12772H)) {
                                dVar = dVar2;
                                break;
                            }
                            i6++;
                        }
                        if (dVar != null && dVar.b() >= 1) {
                            L2.w wVar = (L2.w) hVar.q();
                            int identityHashCode = System.identityHashCode(gVar);
                            StringBuilder sb = new StringBuilder(String.valueOf(identityHashCode).length() + 18);
                            sb.append("ILocationCallback@");
                            sb.append(identityHashCode);
                            L2.j jVar2 = new L2.j(2, null, gVar, null, sb.toString());
                            L2.e eVar = new L2.e(Boolean.TRUE, jVar);
                            Parcel o6 = wVar.o();
                            L2.b.b(o6, jVar2);
                            o6.writeStrongBinder(eVar);
                            wVar.r(o6, 89);
                        }
                    }
                    L2.w wVar2 = (L2.w) hVar.q();
                    L2.l lVar2 = new L2.l(2, null, null, gVar, null, new L2.f(jVar), null);
                    Parcel o7 = wVar2.o();
                    L2.b.b(o7, lVar2);
                    wVar2.r(o7, 59);
                } else {
                    jVar.b(Boolean.TRUE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public InterfaceC0019j0 acquireLatestImage() {
        Image image;
        synchronized (this.f237M) {
            try {
                image = ((ImageReader) this.f236L).acquireLatestImage();
            } catch (RuntimeException e5) {
                if ("ImageReaderContext is not initialized".equals(e5.getMessage())) {
                    image = null;
                } else {
                    throw e5;
                }
            }
            if (image == null) {
                return null;
            }
            return new C0000a(image);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1119i0 c(BufferedInputStream bufferedInputStream, int i6, File file) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f236L;
        C1119i0 c1119i0 = null;
        try {
            C1117h0 c1117h0 = new C1117h0(bufferedInputStream, i6);
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(c1117h0, StandardCharsets.UTF_8);
                try {
                    JsonObjectReader jsonObjectReader = new JsonObjectReader(inputStreamReader);
                    io.sentry.vendor.gson.stream.a aVar = jsonObjectReader.f8572H;
                    jsonObjectReader.d();
                    String str = null;
                    Date date = null;
                    while (aVar.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                        String M6 = aVar.M();
                        int hashCode = M6.hashCode();
                        if (hashCode != 55126294) {
                            if (hashCode == 1874684019 && M6.equals(SentryBaseEvent.JsonKeys.PLATFORM)) {
                                str = jsonObjectReader.z();
                                if (str == null && date != null) {
                                    break;
                                }
                            }
                            jsonObjectReader.m();
                            if (str == null) {
                            }
                        } else {
                            if (M6.equals("timestamp")) {
                                date = jsonObjectReader.O(sentryAndroidOptions.getLogger());
                                if (str == null) {
                                }
                            }
                            jsonObjectReader.m();
                            if (str == null) {
                            }
                        }
                    }
                    if ("native".equals(str) && date != null) {
                        c1119i0 = new C1119i0(file, date.getTime());
                    }
                    inputStreamReader.close();
                    c1117h0.close();
                    return c1119i0;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    c1117h0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().C(SentryLevel.DEBUG, th3, "Error parsing event JSON from: %s", file.getName());
            return null;
        }
    }

    @Override // H.InterfaceC0080i0
    public void close() {
        synchronized (this.f237M) {
            ((ImageReader) this.f236L).close();
        }
    }

    public void e(double d6, double d7) {
        double[] dArr = (double[]) this.f236L;
        double d8 = 1.0d;
        if (!this.f235H) {
            d8 = 1.0d / (((dArr[7] * d7) + (dArr[3] * d6)) + dArr[15]);
        }
        double d9 = ((dArr[4] * d7) + (dArr[0] * d6) + dArr[12]) * d8;
        double d10 = ((dArr[5] * d7) + (dArr[1] * d6) + dArr[13]) * d8;
        double[] dArr2 = (double[]) this.f237M;
        if (d9 < dArr2[0]) {
            dArr2[0] = d9;
        } else if (d9 > dArr2[1]) {
            dArr2[1] = d9;
        }
        if (d10 < dArr2[2]) {
            dArr2[2] = d10;
        } else if (d10 > dArr2[3]) {
            dArr2[3] = d10;
        }
    }

    public Properties f() {
        io.sentry.Y y2 = (io.sentry.Y) this.f237M;
        String str = (String) this.f236L;
        try {
            File file = new File(str.trim());
            if (file.isFile() && file.canRead()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    return properties;
                } finally {
                }
            }
            if (!file.isFile()) {
                if (this.f235H) {
                    y2.r(SentryLevel.ERROR, "Failed to load Sentry configuration since it is not a file or does not exist: %s", str);
                    return null;
                }
            } else if (!file.canRead()) {
                y2.r(SentryLevel.ERROR, "Failed to load Sentry configuration since it is not readable: %s", str);
            }
            return null;
        } catch (Throwable th) {
            y2.C(SentryLevel.ERROR, th, "Failed to load Sentry configuration from file: %s", str);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public D3.b g(String str) {
        try {
            Charset charset = StandardCharsets.UTF_8;
            InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(str.getBytes(charset)), charset);
            try {
                JsonObjectReader jsonObjectReader = new JsonObjectReader(inputStreamReader);
                io.sentry.vendor.gson.stream.a aVar = jsonObjectReader.f8572H;
                jsonObjectReader.d();
                int i6 = -1;
                String str2 = null;
                while (aVar.peek() == io.sentry.vendor.gson.stream.b.NAME) {
                    String M6 = aVar.M();
                    int hashCode = M6.hashCode();
                    if (hashCode != -1106363674) {
                        if (hashCode == 3575610 && M6.equals("type")) {
                            str2 = jsonObjectReader.z();
                            if (str2 == null && i6 >= 0) {
                                break;
                            }
                        }
                        jsonObjectReader.m();
                        if (str2 == null) {
                        }
                    } else {
                        if (M6.equals("length")) {
                            i6 = jsonObjectReader.nextInt();
                            if (str2 == null) {
                            }
                        }
                        jsonObjectReader.m();
                        if (str2 == null) {
                        }
                    }
                }
                if (i6 >= 0) {
                    D3.b bVar = new D3.b(i6, str2);
                    inputStreamReader.close();
                    return bVar;
                }
                inputStreamReader.close();
                return null;
            } finally {
            }
        } catch (Throwable th) {
            ((SentryAndroidOptions) this.f236L).getLogger().C(SentryLevel.DEBUG, th, "Error parsing item header", new Object[0]);
            return null;
        }
    }

    @Override // H.InterfaceC0080i0
    public int getHeight() {
        int height;
        synchronized (this.f237M) {
            height = ((ImageReader) this.f236L).getHeight();
        }
        return height;
    }

    @Override // H.InterfaceC0080i0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f237M) {
            surface = ((ImageReader) this.f236L).getSurface();
        }
        return surface;
    }

    @Override // H.InterfaceC0080i0
    public int getWidth() {
        int width;
        synchronized (this.f237M) {
            width = ((ImageReader) this.f236L).getWidth();
        }
        return width;
    }

    public void h() {
        M0.f fVar = (M0.f) this.f236L;
        C0724w a6 = fVar.a();
        if (a6.f6056c == EnumC0717o.INITIALIZED) {
            a6.a(new M0.b(0, fVar));
            M0.e eVar = (M0.e) this.f237M;
            eVar.getClass();
            if (!eVar.f1960b) {
                a6.a(new C0913e(2, eVar));
                eVar.f1960b = true;
                this.f235H = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
    }

    public void i(Bundle bundle) {
        Bundle bundle2;
        if (!this.f235H) {
            h();
        }
        C0724w a6 = ((M0.f) this.f236L).a();
        if (!a6.f6056c.a(EnumC0717o.STARTED)) {
            M0.e eVar = (M0.e) this.f237M;
            if (eVar.f1960b) {
                if (!eVar.f1962d) {
                    if (bundle != null) {
                        bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
                    } else {
                        bundle2 = null;
                    }
                    eVar.f1961c = bundle2;
                    eVar.f1962d = true;
                    return;
                }
                throw new IllegalStateException("SavedStateRegistry was already restored.");
            }
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + a6.f6056c).toString());
    }

    public void j(Bundle bundle) {
        M0.e eVar = (M0.e) this.f237M;
        eVar.getClass();
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = eVar.f1961c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        C1534f c1534f = eVar.f1959a;
        c1534f.getClass();
        C1532d c1532d = new C1532d(c1534f);
        c1534f.f12336M.put(c1532d, Boolean.FALSE);
        while (c1532d.hasNext()) {
            Map.Entry entry = (Map.Entry) c1532d.next();
            bundle2.putBundle((String) entry.getKey(), ((M0.d) entry.getValue()).a());
        }
        if (!bundle2.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
        }
    }

    public synchronized u2.l m() {
        return (u2.l) this.f236L;
    }

    public void n(b3.n nVar) {
        synchronized (this.f237M) {
            try {
                if (((ArrayDeque) this.f236L) == null) {
                    this.f236L = new ArrayDeque();
                }
                ((ArrayDeque) this.f236L).add(nVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(b3.i iVar) {
        b3.n nVar;
        synchronized (this.f237M) {
            if (((ArrayDeque) this.f236L) != null && !this.f235H) {
                this.f235H = true;
                while (true) {
                    synchronized (this.f237M) {
                        try {
                            nVar = (b3.n) ((ArrayDeque) this.f236L).poll();
                            if (nVar == null) {
                                this.f235H = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    nVar.a(iVar);
                }
            }
        }
    }

    @Override // H.InterfaceC0080i0
    public void s(final InterfaceC0078h0 interfaceC0078h0, final Executor executor) {
        synchronized (this.f237M) {
            this.f235H = false;
            ((ImageReader) this.f236L).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: B.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C0006d c0006d = C0006d.this;
                    Executor executor2 = executor;
                    InterfaceC0078h0 interfaceC0078h02 = interfaceC0078h0;
                    synchronized (c0006d.f237M) {
                        try {
                            if (!c0006d.f235H) {
                                executor2.execute(new RunnableC0004c(c0006d, 0, interfaceC0078h02));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, I.f.a());
        }
    }

    @Override // H.InterfaceC0080i0
    public int w() {
        int imageFormat;
        synchronized (this.f237M) {
            imageFormat = ((ImageReader) this.f236L).getImageFormat();
        }
        return imageFormat;
    }

    public C0006d(L2.a aVar, u2.l lVar) {
        this.f237M = aVar;
        this.f235H = true;
        this.f236L = lVar;
    }

    public C0006d(u2.o oVar, u2.l lVar, boolean z3, int i6) {
        this.f237M = oVar;
        this.f236L = lVar;
        this.f235H = z3;
    }

    public C0006d(String str, io.sentry.Y y2, boolean z3) {
        this.f236L = str;
        this.f237M = y2;
        this.f235H = z3;
    }

    public C0006d(M0.f fVar) {
        this.f236L = fVar;
        this.f237M = new M0.e();
    }

    public C0006d(SentryAndroidOptions sentryAndroidOptions) {
        this.f237M = new ArrayList();
        this.f235H = false;
        this.f236L = sentryAndroidOptions;
    }

    public C0006d(ImageReader imageReader) {
        this.f237M = new Object();
        this.f235H = true;
        this.f236L = imageReader;
    }

    public C0006d(Executor executor, CameraCharacteristics cameraCharacteristics) {
        C0111y0 c0111y0 = M.a.f1955a;
        if (M.a.f1955a.b(LowMemoryQuirk.class) != null) {
            this.f236L = new J.i(executor);
        } else {
            this.f236L = executor;
        }
        this.f237M = c0111y0;
        this.f235H = c0111y0.a(IncorrectJpegMetadataQuirk.class);
    }

    public C0006d(v.i iVar) {
        this.f236L = iVar;
        this.f237M = w.c.d(iVar);
        int[] iArr = (int[]) iVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z3 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                if (iArr[i6] == 18) {
                    z3 = true;
                    break;
                }
                i6++;
            }
        }
        this.f235H = z3;
    }

    public C0006d(boolean z3, double[] dArr, double[] dArr2) {
        this.f235H = z3;
        this.f236L = dArr;
        this.f237M = dArr2;
    }
}
