package Q3;

import B.C0007b0;
import K3.j;
import Y2.A5;
import Y2.B5;
import Y2.T7;
import Y2.Y7;
import Y2.Z7;
import Y2.a8;
import Y2.b8;
import Y2.c8;
import Y2.d8;
import Y2.e8;
import Y2.j8;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public final class d implements f {

    /* renamed from: a, reason: collision with root package name */
    public final Context f2952a;

    /* renamed from: b, reason: collision with root package name */
    public final O3.h f2953b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2954c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f2955d;

    /* renamed from: e, reason: collision with root package name */
    public final T7 f2956e;

    /* renamed from: f, reason: collision with root package name */
    public b8 f2957f;

    public d(Context context, O3.h hVar, T7 t7) {
        this.f2952a = context;
        this.f2953b = hVar;
        this.f2956e = t7;
    }

    public static j8 c(O3.h hVar, String str) {
        boolean z2 = false;
        if ((hVar instanceof c) && ((c) hVar).zza()) {
            z2 = true;
        }
        return new j8(hVar.b(), "optional-module-text-latin", str, true, 1, "en", z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c6 A[Catch: RemoteException -> 0x00d8, TryCatch #0 {RemoteException -> 0x00d8, blocks: (B:19:0x0083, B:22:0x00cd, B:25:0x00c6), top: B:18:0x0083 }] */
    @Override // Q3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final O3.f a(M3.a r13) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.d.a(M3.a):O3.f");
    }

    @Override // Q3.f
    public final void b() {
        b8 O5;
        T7 t7 = this.f2956e;
        Context context = this.f2952a;
        O3.h hVar = this.f2953b;
        if (this.f2957f != null) {
            return;
        }
        try {
            boolean z2 = hVar instanceof b;
            IInterface iInterface = null;
            String zza = z2 ? ((b) hVar).zza() : null;
            if (hVar.d()) {
                Log.d("DecoupledTextDelegate", "Start loading thick OCR module.");
                IBinder b2 = P2.f.c(context, P2.f.f2859c, hVar.f()).b("com.google.mlkit.vision.text.bundled.common.BundledTextRecognizerCreator");
                int i5 = d8.f4691d;
                if (b2 != null) {
                    IInterface queryLocalInterface = b2.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    iInterface = queryLocalInterface instanceof e8 ? (e8) queryLocalInterface : new c8(b2, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", 4);
                }
                O5 = ((c8) iInterface).P(new O2.b(context), c(hVar, zza));
            } else if (z2) {
                Log.d("DecoupledTextDelegate", "Start loading custom OCR module.");
                IBinder b4 = P2.f.c(context, P2.f.f2858b, hVar.f()).b("com.google.android.gms.vision.text.mlkit.CommonTextRecognizerCreator");
                int i6 = Z7.f4634d;
                if (b4 != null) {
                    IInterface queryLocalInterface2 = b4.queryLocalInterface("com.google.mlkit.vision.text.aidls.ICommonTextRecognizerCreator");
                    iInterface = queryLocalInterface2 instanceof a8 ? (a8) queryLocalInterface2 : new Y7(b4, "com.google.mlkit.vision.text.aidls.ICommonTextRecognizerCreator", 4);
                }
                O5 = ((Y7) iInterface).O(new O2.b(context), c(hVar, zza));
            } else {
                Log.d("DecoupledTextDelegate", "Start loading thin OCR module.");
                IBinder b6 = P2.f.c(context, P2.f.f2858b, hVar.f()).b("com.google.android.gms.vision.text.mlkit.TextRecognizerCreator");
                int i7 = d8.f4691d;
                if (b6 != null) {
                    IInterface queryLocalInterface3 = b6.queryLocalInterface("com.google.mlkit.vision.text.aidls.ITextRecognizerCreator");
                    iInterface = queryLocalInterface3 instanceof e8 ? (e8) queryLocalInterface3 : new c8(b6, "com.google.mlkit.vision.text.aidls.ITextRecognizerCreator", 4);
                }
                O5 = ((c8) iInterface).O(new O2.b(context));
            }
            this.f2957f = O5;
            t7.b(new C0007b0(hVar.d(), A5.NO_ERROR), B5.ON_DEVICE_TEXT_LOAD);
        } catch (P2.b e6) {
            t7.b(new C0007b0(hVar.d(), A5.OPTIONAL_MODULE_NOT_AVAILABLE), B5.ON_DEVICE_TEXT_LOAD);
            if (!hVar.d()) {
                if (!this.f2955d) {
                    j.b(context, e.c(hVar));
                    this.f2955d = true;
                }
                throw new G3.a("Waiting for the text optional module to be downloaded. Please wait.", 14);
            }
            throw new G3.a("Failed to load text module " + hVar.c() + ". " + e6.getMessage(), e6);
        } catch (RemoteException e7) {
            t7.b(new C0007b0(hVar.d(), A5.OPTIONAL_MODULE_INIT_ERROR), B5.ON_DEVICE_TEXT_LOAD);
            throw new G3.a("Failed to create text recognizer ".concat(hVar.c()), e7);
        }
    }

    @Override // Q3.f
    public final void zzc() {
        b8 b8Var = this.f2957f;
        if (b8Var != null) {
            try {
                b8Var.M(b8Var.K(), 2);
            } catch (RemoteException e6) {
                Log.e("DecoupledTextDelegate", "Failed to release text recognizer ".concat(this.f2953b.c()), e6);
            }
            this.f2957f = null;
        }
        this.f2954c = false;
    }
}
