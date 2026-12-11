package B;

import D.InterfaceC0086i0;
import D.InterfaceC0088j0;
import U2.C0181a;
import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.text.TextUtils;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import k3.AbstractC1497j;
import k3.C1498k;
import k3.InterfaceC1503p;
import v.C1800i;

/* renamed from: B.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0010d implements InterfaceC0088j0, E2.i, U2.j, H.c {

    /* renamed from: S, reason: collision with root package name */
    public boolean f194S;

    /* renamed from: T, reason: collision with root package name */
    public Object f195T;

    /* renamed from: U, reason: collision with root package name */
    public final Object f196U;

    public C0010d() {
        this.f196U = new Object();
    }

    public static boolean a(E e6, E e7) {
        v0.e.g(e7.b(), "Fully specified range is not actually fully specified.");
        int i5 = e6.f77a;
        int i6 = e7.f77a;
        if (i5 == 2 && i6 == 1) {
            return false;
        }
        if (i5 != 2 && i5 != 0 && i5 != i6) {
            return false;
        }
        int i7 = e6.f78b;
        return i7 == 0 || i7 == e7.f78b;
    }

    public static boolean b(E e6, E e7, HashSet hashSet) {
        if (hashSet.contains(e7)) {
            return a(e6, e7);
        }
        B5.a.b("DynamicRangeResolver", "Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + e6 + "\nCandidate dynamic range:\n  " + e7);
        return false;
    }

    public static E f(E e6, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (e6.f77a == 1) {
            return null;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            E e7 = (E) it.next();
            v0.e.f(e7, "Fully specified DynamicRange cannot be null.");
            v0.e.g(e7.b(), "Fully specified DynamicRange must have fully defined encoding.");
            if (e7.f77a != 1 && b(e6, e7, hashSet)) {
                return e7;
            }
        }
        return null;
    }

    public static void g(HashSet hashSet, E e6, i1.n nVar) {
        v0.e.g(!hashSet.isEmpty(), "Cannot update already-empty constraints.");
        Set c6 = ((w.c) nVar.f9994T).c(e6);
        if (c6.isEmpty()) {
            return;
        }
        HashSet hashSet2 = new HashSet(hashSet);
        hashSet.retainAll(c6);
        if (hashSet.isEmpty()) {
            throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + e6 + "\nConstraints:\n  " + TextUtils.join("\n  ", c6) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
        }
    }

    @Override // D.InterfaceC0088j0
    public InterfaceC0021i0 acquireLatestImage() {
        Image image;
        synchronized (this.f196U) {
            try {
                image = ((ImageReader) this.f195T).acquireLatestImage();
            } catch (RuntimeException e6) {
                if (!"ImageReaderContext is not initialized".equals(e6.getMessage())) {
                    throw e6;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new C0004a(image);
        }
    }

    @Override // U2.j
    public synchronized void c(C2.k kVar) {
        C2.k kVar2 = (C2.k) this.f195T;
        if (kVar2 != kVar) {
            kVar2.f831b = null;
            this.f195T = kVar;
        }
    }

    @Override // D.InterfaceC0088j0
    public void close() {
        synchronized (this.f196U) {
            ((ImageReader) this.f195T).close();
        }
    }

    @Override // D.InterfaceC0088j0
    public int d() {
        int imageFormat;
        synchronized (this.f196U) {
            imageFormat = ((ImageReader) this.f195T).getImageFormat();
        }
        return imageFormat;
    }

    @Override // D.InterfaceC0088j0
    public void e() {
        synchronized (this.f196U) {
            this.f194S = true;
            ((ImageReader) this.f195T).setOnImageAvailableListener(null, null);
        }
    }

    @Override // D.InterfaceC0088j0
    public int getHeight() {
        int height;
        synchronized (this.f196U) {
            height = ((ImageReader) this.f195T).getHeight();
        }
        return height;
    }

    @Override // D.InterfaceC0088j0
    public Surface getSurface() {
        Surface surface;
        synchronized (this.f196U) {
            surface = ((ImageReader) this.f195T).getSurface();
        }
        return surface;
    }

    @Override // D.InterfaceC0088j0
    public int getWidth() {
        int width;
        synchronized (this.f196U) {
            width = ((ImageReader) this.f195T).getWidth();
        }
        return width;
    }

    @Override // D.InterfaceC0088j0
    public int h() {
        int maxImages;
        synchronized (this.f196U) {
            maxImages = ((ImageReader) this.f195T).getMaxImages();
        }
        return maxImages;
    }

    @Override // D.InterfaceC0088j0
    public void i(final InterfaceC0086i0 interfaceC0086i0, final Executor executor) {
        synchronized (this.f196U) {
            this.f194S = false;
            ((ImageReader) this.f195T).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: B.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    C0010d c0010d = C0010d.this;
                    Executor executor2 = executor;
                    InterfaceC0086i0 interfaceC0086i02 = interfaceC0086i0;
                    synchronized (c0010d.f196U) {
                        try {
                            if (!c0010d.f194S) {
                                executor2.execute(new RunnableC0008c(0, c0010d, interfaceC0086i02));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, F.r.b());
        }
    }

    @Override // D.InterfaceC0088j0
    public InterfaceC0021i0 j() {
        Image image;
        synchronized (this.f196U) {
            try {
                image = ((ImageReader) this.f195T).acquireNextImage();
            } catch (RuntimeException e6) {
                if (!"ImageReaderContext is not initialized".equals(e6.getMessage())) {
                    throw e6;
                }
                image = null;
            }
            if (image == null) {
                return null;
            }
            return new C0004a(image);
        }
    }

    public void k(InterfaceC1503p interfaceC1503p) {
        synchronized (this.f196U) {
            try {
                if (((ArrayDeque) this.f195T) == null) {
                    this.f195T = new ArrayDeque();
                }
                ((ArrayDeque) this.f195T).add(interfaceC1503p);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void l(AbstractC1497j abstractC1497j) {
        InterfaceC1503p interfaceC1503p;
        synchronized (this.f196U) {
            if (((ArrayDeque) this.f195T) != null && !this.f194S) {
                this.f194S = true;
                while (true) {
                    synchronized (this.f196U) {
                        try {
                            interfaceC1503p = (InterfaceC1503p) ((ArrayDeque) this.f195T).poll();
                            if (interfaceC1503p == null) {
                                this.f194S = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC1503p.a(abstractC1497j);
                }
            }
        }
    }

    @Override // H.c
    public void onSuccess(Object obj) {
        int i5;
        V.O o6 = (V.O) this.f196U;
        if (((androidx.concurrent.futures.n) this.f195T) != o6.f3304s || (i5 = o6.f3306u) == 3) {
            return;
        }
        int i6 = this.f194S ? 1 : 2;
        if (i6 != i5) {
            o6.f3306u = i6;
            o6.K().g(i6);
        }
    }

    @Override // H.c
    public void q(Throwable th) {
        if (th instanceof CancellationException) {
            return;
        }
        B5.a.d("VideoCapture", "Surface update completed with unexpected exception", th);
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        E2.g gVar;
        boolean z2;
        U2.l lVar = (U2.l) obj;
        C1498k c1498k = (C1498k) obj2;
        synchronized (this) {
            gVar = (E2.g) ((C2.k) this.f195T).f831b;
            z2 = this.f194S;
            ((C2.k) this.f195T).f831b = null;
        }
        if (gVar == null) {
            c1498k.b(Boolean.FALSE);
        } else {
            lVar.y(gVar, z2, c1498k);
        }
    }

    @Override // U2.j
    public synchronized C2.k zza() {
        return (C2.k) this.f195T;
    }

    @Override // U2.j
    public void zzc() {
        E2.g gVar;
        synchronized (this) {
            this.f194S = false;
            gVar = (E2.g) ((C2.k) this.f195T).f831b;
        }
        if (gVar != null) {
            ((C0181a) this.f196U).c(gVar, 2441);
        }
    }

    public C0010d(C0181a c0181a, C2.k kVar) {
        this.f196U = c0181a;
        this.f194S = true;
        this.f195T = kVar;
    }

    public C0010d(ImageReader imageReader) {
        this.f196U = new Object();
        this.f194S = true;
        this.f195T = imageReader;
    }

    public C0010d(C1800i c1800i) {
        this.f195T = c1800i;
        this.f196U = i1.n.i(c1800i);
        int[] iArr = (int[]) c1800i.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z2 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length) {
                    break;
                }
                if (iArr[i5] == 18) {
                    z2 = true;
                    break;
                }
                i5++;
            }
        }
        this.f194S = z2;
    }

    public C0010d(V.O o6, androidx.concurrent.futures.n nVar, boolean z2) {
        this.f196U = o6;
        this.f195T = nVar;
        this.f194S = z2;
    }
}
