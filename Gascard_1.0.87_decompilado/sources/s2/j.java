package s2;

import O2.R0;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import io.flutter.embedding.engine.FlutterJNI;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import s2.j;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class j implements Z4.a {

    /* renamed from: b, reason: collision with root package name */
    public static j f12786b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f12787a;

    public j(Context context) {
        this.f12787a = context.getApplicationContext();
    }

    public static void b(j jVar, ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo) {
        imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
        imageDecoder.setAllocator(1);
        W4.k kVar = (W4.k) jVar.f12787a;
        if (kVar != null) {
            Size size = imageInfo.getSize();
            FlutterJNI.nativeImageHeaderCallback(kVar.f4985a, size.getWidth(), size.getHeight());
        }
    }

    public static j c(Context context) {
        v.g(context);
        synchronized (j.class) {
            if (f12786b == null) {
                n nVar = r.f12802a;
                synchronized (r.class) {
                    if (r.f12804c == null) {
                        r.f12804c = context.getApplicationContext();
                    } else {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                }
                f12786b = new j(context);
            }
        }
        return f12786b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f6, code lost:
    
        r5 = r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean d(PackageInfo packageInfo, boolean z3) {
        o e5;
        K2.f fVar;
        SigningInfo signingInfo;
        K2.f fVar2;
        K2.f fVar3;
        int i6;
        if (packageInfo != null) {
            if (z3 && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                if (applicationInfo == null || (applicationInfo.flags & 129) == 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            try {
                if (z3) {
                    fVar = q.f12801c;
                } else {
                    fVar = q.f12800b;
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 < 28) {
                    Signature[] signatureArr = packageInfo.signatures;
                    byte[] bArr = null;
                    if (signatureArr != null && signatureArr.length == 1) {
                        bArr = signatureArr[0].toByteArray();
                    }
                    if (bArr != null) {
                        K2.b bVar = K2.e.f1659L;
                        Object[] objArr = {bArr};
                        R0.a(1, objArr);
                        fVar2 = new K2.f(1, objArr);
                    } else {
                        K2.b bVar2 = K2.e.f1659L;
                        fVar2 = K2.f.f1660X;
                    }
                } else if (i7 >= 28) {
                    signingInfo = packageInfo.signingInfo;
                    if (signingInfo != null && !signingInfo.hasMultipleSigners() && signingInfo.getSigningCertificateHistory() != null) {
                        K2.b bVar3 = K2.e.f1659L;
                        Object[] objArr2 = new Object[4];
                        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                        int length = signingCertificateHistory.length;
                        int i8 = 0;
                        int i9 = 0;
                        while (i8 < length) {
                            byte[] byteArray = signingCertificateHistory[i8].toByteArray();
                            byteArray.getClass();
                            int length2 = objArr2.length;
                            int i10 = i9 + 1;
                            if (i10 >= 0) {
                                if (i10 <= length2) {
                                    i6 = length2;
                                } else {
                                    i6 = (length2 >> 1) + length2 + 1;
                                    if (i6 < i10) {
                                        int highestOneBit = Integer.highestOneBit(i9);
                                        i6 = highestOneBit + highestOneBit;
                                    }
                                    if (i6 < 0) {
                                        i6 = Integer.MAX_VALUE;
                                    }
                                }
                                if (i6 > length2) {
                                    objArr2 = Arrays.copyOf(objArr2, i6);
                                }
                                objArr2[i9] = byteArray;
                                i8++;
                                i9 = i10;
                            } else {
                                throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                            }
                        }
                        if (i9 == 0) {
                            fVar3 = K2.f.f1660X;
                        } else {
                            fVar3 = new K2.f(i9, objArr2);
                        }
                        fVar2 = fVar3;
                    }
                    K2.b bVar4 = K2.e.f1659L;
                    fVar2 = K2.f.f1660X;
                } else {
                    throw new IllegalStateException();
                }
            } catch (IllegalArgumentException unused) {
                Log.i("GoogleSignatureVerifier", "package info is not set correctly");
                if (z3) {
                    e5 = e(packageInfo, q.f12799a);
                } else {
                    e5 = e(packageInfo, q.f12799a[0]);
                }
                if (e5 != null) {
                }
            }
            if (!fVar2.isEmpty()) {
                K2.e h6 = fVar2.h();
                int size = h6.size();
                int i11 = 0;
                while (i11 < size) {
                    byte[] bArr2 = (byte[]) h6.get(i11);
                    K2.b listIterator = fVar.listIterator(0);
                    do {
                        int i12 = i11 + 1;
                        if (listIterator.hasNext()) {
                        }
                    } while (!Arrays.equals(bArr2, (byte[]) listIterator.next()));
                    return true;
                }
            }
            throw new IllegalArgumentException("Unable to obtain package certificate history.");
        }
        return false;
    }

    public static o e(PackageInfo packageInfo, o... oVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            p pVar = new p(packageInfo.signatures[0].toByteArray());
            for (int i6 = 0; i6 < oVarArr.length; i6++) {
                if (oVarArr[i6].equals(pVar)) {
                    return oVarArr[i6];
                }
            }
        }
        return null;
    }

    @Override // Z4.a
    public Bitmap a(ByteBuffer byteBuffer, Z4.e eVar) {
        try {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteBuffer), new ImageDecoder.OnHeaderDecodedListener() { // from class: Z4.b
                @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                    j.b(j.this, imageDecoder, imageInfo);
                }
            });
        } catch (IOException e5) {
            Log.e("FlutterImageDecoderImplDefault", "Failed to decode image", e5);
            return null;
        }
    }

    public j(W4.k kVar) {
        this.f12787a = kVar;
    }
}
