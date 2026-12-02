package u4;

import A2.i;
import B.AbstractC0025m0;
import O2.AbstractC0270l5;
import O2.AbstractC0291n6;
import O2.AbstractC0332r8;
import O2.AbstractC0383x;
import O2.C8;
import O2.E;
import O2.EnumC0251j6;
import O2.G;
import O2.K;
import O2.Z8;
import O2.a9;
import O2.b9;
import O2.c9;
import O2.d9;
import P2.AbstractC0462g;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.Image;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import b3.k;
import b3.o;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import io.flutter.plugins.googlemaps.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import k4.C1373a;
import o4.p;
import q4.C1623b;
import t2.AbstractC1711g;
import t2.C1710f;
import t2.InterfaceC1707c;
import v2.v;
import v4.C1853a;
import w4.C1872b;
import z2.C1941a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: h, reason: collision with root package name */
    public static final K f13612h;

    /* renamed from: a, reason: collision with root package name */
    public boolean f13613a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13614b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13615c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f13616d;

    /* renamed from: e, reason: collision with root package name */
    public final C1623b f13617e;

    /* renamed from: f, reason: collision with root package name */
    public final C8 f13618f;

    /* renamed from: g, reason: collision with root package name */
    public a9 f13619g;

    static {
        E e5 = G.f2389L;
        Object[] objArr = {"com.google.android.gms.vision.barcode", "com.google.android.gms.tflite_dynamite"};
        AbstractC0270l5.a(2, objArr);
        f13612h = new K(2, objArr);
    }

    public h(Context context, C1623b c1623b, C8 c8) {
        this.f13616d = context;
        this.f13617e = c1623b;
        this.f13618f = c8;
    }

    @Override // u4.g
    public final ArrayList a(C1853a c1853a) {
        F2.b bVar;
        if (this.f13619g == null) {
            c();
        }
        a9 a9Var = this.f13619g;
        v.g(a9Var);
        if (!this.f13613a) {
            try {
                a9Var.r(a9Var.o(), 1);
                this.f13613a = true;
            } catch (RemoteException e5) {
                throw new C1373a("Failed to init barcode scanner.", e5);
            }
        }
        int i6 = c1853a.f13839c;
        if (c1853a.f13842f == 35) {
            Image.Plane[] b6 = c1853a.b();
            v.g(b6);
            i6 = b6[0].getRowStride();
        }
        int i7 = c1853a.f13842f;
        int i8 = c1853a.f13840d;
        int a6 = AbstractC0462g.a(c1853a.f13841e);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1872b.f13988b.getClass();
        int i9 = c1853a.f13842f;
        if (i9 != -1) {
            Image image = null;
            if (i9 != 17) {
                if (i9 != 35) {
                    if (i9 != 842094169) {
                        throw new C1373a(AbstractC0025m0.i(c1853a.f13842f, "Unsupported image format: "), 3);
                    }
                } else {
                    if (c1853a.f13838b != null) {
                        image = (Image) c1853a.f13838b.f7823L;
                    }
                    bVar = new F2.b(image);
                }
            }
            v.g(null);
            throw null;
        }
        Bitmap bitmap = c1853a.f13837a;
        v.g(bitmap);
        bVar = new F2.b(bitmap);
        try {
            Parcel o6 = a9Var.o();
            int i10 = AbstractC0383x.f3125a;
            o6.writeStrongBinder(bVar);
            o6.writeInt(1);
            int l4 = AbstractC0332r8.l(o6, 20293);
            AbstractC0332r8.k(o6, 1, 4);
            o6.writeInt(i7);
            AbstractC0332r8.k(o6, 2, 4);
            o6.writeInt(i6);
            AbstractC0332r8.k(o6, 3, 4);
            o6.writeInt(i8);
            AbstractC0332r8.k(o6, 4, 4);
            o6.writeInt(a6);
            AbstractC0332r8.k(o6, 5, 8);
            o6.writeLong(elapsedRealtime);
            AbstractC0332r8.m(o6, l4);
            Parcel p6 = a9Var.p(o6, 3);
            ArrayList createTypedArrayList = p6.createTypedArrayList(Z8.CREATOR);
            p6.recycle();
            ArrayList arrayList = new ArrayList();
            Iterator it = createTypedArrayList.iterator();
            while (it.hasNext()) {
                arrayList.add(new s4.g(new r((Z8) it.next())));
            }
            return arrayList;
        } catch (RemoteException e6) {
            throw new C1373a("Failed to run barcode scanner.", e6);
        }
    }

    @Override // u4.g
    public final void b() {
        a9 a9Var = this.f13619g;
        if (a9Var != null) {
            try {
                a9Var.r(a9Var.o(), 2);
            } catch (RemoteException e5) {
                Log.e("DecoupledBarcodeScanner", "Failed to release barcode scanner.", e5);
            }
            this.f13619g = null;
            this.f13613a = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12, types: [t2.g, A2.i] */
    /* JADX WARN: Type inference failed for: r1v13, types: [b3.e, java.lang.Object] */
    @Override // u4.g
    public final boolean c() {
        if (this.f13619g != null) {
            return this.f13614b;
        }
        Context context = this.f13616d;
        int a6 = G2.f.a(context, ModuleDescriptor.MODULE_ID);
        C8 c8 = this.f13618f;
        if (a6 > 0) {
            this.f13614b = true;
            try {
                this.f13619g = d(G2.f.f1094c, ModuleDescriptor.MODULE_ID, "com.google.mlkit.vision.barcode.bundled.internal.ThickBarcodeScannerCreator");
            } catch (G2.b e5) {
                throw new C1373a("Failed to load the bundled barcode module.", e5);
            } catch (RemoteException e6) {
                throw new C1373a("Failed to create thick barcode scanner.", e6);
            }
        } else {
            boolean z3 = false;
            this.f13614b = false;
            s2.d[] dVarArr = o4.h.f12206a;
            s2.f.f12779b.getClass();
            int a7 = s2.f.a(context);
            K k6 = f13612h;
            if (a7 >= 221500000) {
                try {
                    o e7 = new AbstractC1711g(context, null, i.f39k, InterfaceC1707c.f13019V, C1710f.f13021c).e(new p(o4.h.b(o4.h.f12209d, k6), 1));
                    ?? obj = new Object();
                    e7.getClass();
                    e7.a(k.f6234a, obj);
                    z3 = ((C1941a) AbstractC0291n6.a(e7)).f14213H;
                } catch (InterruptedException | ExecutionException e8) {
                    Log.e("OptionalModuleUtils", "Failed to complete the task of features availability check", e8);
                }
            } else {
                try {
                    E listIterator = k6.listIterator(0);
                    while (listIterator.hasNext()) {
                        G2.f.c(context, G2.f.f1093b, (String) listIterator.next());
                    }
                    z3 = true;
                } catch (G2.b unused) {
                }
            }
            if (!z3) {
                if (!this.f13615c) {
                    Object[] objArr = {"barcode", "tflite_dynamite"};
                    AbstractC0270l5.a(2, objArr);
                    o4.h.a(context, new K(2, objArr));
                    this.f13615c = true;
                }
                AbstractC1814a.b(c8, EnumC0251j6.OPTIONAL_MODULE_NOT_AVAILABLE);
                throw new C1373a("Waiting for the barcode module to be downloaded. Please wait.", 14);
            }
            try {
                this.f13619g = d(G2.f.f1093b, "com.google.android.gms.vision.barcode", "com.google.android.gms.vision.barcode.mlkit.BarcodeScannerCreator");
            } catch (G2.b | RemoteException e9) {
                AbstractC1814a.b(c8, EnumC0251j6.OPTIONAL_MODULE_INIT_ERROR);
                throw new C1373a("Failed to create thin barcode scanner.", e9);
            }
        }
        AbstractC1814a.b(c8, EnumC0251j6.NO_ERROR);
        return this.f13614b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [H2.a] */
    public final a9 d(G2.e eVar, String str, String str2) {
        IInterface aVar;
        int i6;
        Context context = this.f13616d;
        IBinder b6 = G2.f.c(context, eVar, str).b(str2);
        int i7 = c9.f2779f;
        a9 a9Var = null;
        if (b6 == null) {
            aVar = null;
        } else {
            IInterface queryLocalInterface = b6.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
            if (queryLocalInterface instanceof d9) {
                aVar = (d9) queryLocalInterface;
            } else {
                aVar = new H2.a(b6, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator", 5);
            }
        }
        F2.b bVar = new F2.b(context);
        C1623b c1623b = this.f13617e;
        int i8 = c1623b.f12478a;
        if (c1623b.f12479b != null) {
            i6 = 1;
        } else {
            i6 = 0;
        }
        b9 b9Var = (b9) aVar;
        Parcel o6 = b9Var.o();
        int i9 = AbstractC0383x.f3125a;
        o6.writeStrongBinder(bVar);
        o6.writeInt(1);
        int l4 = AbstractC0332r8.l(o6, 20293);
        AbstractC0332r8.k(o6, 1, 4);
        o6.writeInt(i8);
        AbstractC0332r8.k(o6, 2, 4);
        o6.writeInt(i6);
        AbstractC0332r8.m(o6, l4);
        Parcel p6 = b9Var.p(o6, 1);
        IBinder readStrongBinder = p6.readStrongBinder();
        if (readStrongBinder != null) {
            IInterface queryLocalInterface2 = readStrongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            if (queryLocalInterface2 instanceof a9) {
                a9Var = (a9) queryLocalInterface2;
            } else {
                a9Var = new H2.a(readStrongBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner", 5);
            }
        }
        p6.recycle();
        return a9Var;
    }
}
