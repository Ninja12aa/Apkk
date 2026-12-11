package P3;

import F2.C;
import S3.b;
import S3.c;
import S3.d;
import S3.e;
import W2.u;
import X2.I2;
import X2.U2;
import X2.V2;
import X2.W2;
import Y2.C0562w;
import Y2.C0571x;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1102k3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.AbstractC1157r3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1031b4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1039c4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1047d4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1055e4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1071g4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1086i3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1110l3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1119m4;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1134o3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1142p3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1146q;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1171t3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.E5;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.InterfaceC1094j3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.O1;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.V3;
import com.google.android.gms.internal.mlkit_vision_text_bundled_common.X3;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class a extends C1 implements X3 {

    /* renamed from: c, reason: collision with root package name */
    public final Context f2875c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2876d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f2877e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2878f;

    /* renamed from: g, reason: collision with root package name */
    public final String f2879g;

    /* renamed from: h, reason: collision with root package name */
    public e f2880h;

    public a(Context context, String str, String str2, String str3, boolean z2) {
        super("com.google.mlkit.vision.text.aidls.ITextRecognizer");
        this.f2875c = context;
        this.f2876d = str;
        this.f2878f = str2;
        this.f2879g = str3;
        this.f2877e = z2;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_bundled_common.C1
    public final boolean d(int i5, Parcel parcel, Parcel parcel2) {
        boolean z2;
        S3.a a3;
        AbstractC1102k3 a6;
        int i6;
        int i7;
        Matrix matrix;
        C1171t3 c1171t3;
        C1134o3 c1134o3;
        int i8;
        C1171t3 c1171t32;
        C1134o3 c1134o32;
        C1134o3 c1134o33;
        int i9 = 1;
        if (i5 == 1) {
            if (this.f2880h == null) {
                System.loadLibrary("mlkit_google_ocr_pipeline");
                String str = this.f2879g;
                if (str == null || str.isEmpty()) {
                    str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
                }
                String str2 = this.f2876d;
                if (str2 == null) {
                    throw new NullPointerException("Null configLabel");
                }
                String str3 = this.f2878f;
                if (str3 == null) {
                    str3 = "mlkit-google-ocr-models";
                }
                e eVar = new e(this.f2875c, new c(str2, str3, str, this.f2877e));
                this.f2880h = eVar;
                b a7 = eVar.a();
                if (a7.f3046b.c()) {
                    throw ((RemoteException) a7.f3046b.a());
                }
            }
            parcel2.writeNoException();
            return true;
        }
        if (i5 == 2) {
            e eVar2 = this.f2880h;
            if (eVar2 != null) {
                d dVar = (d) eVar2.f3056f;
                if (dVar != null) {
                    if (eVar2.f3052b) {
                        long j = dVar.f8031c;
                        if (j == 0) {
                            throw new IllegalStateException("Pipeline has been closed or was not initialized");
                        }
                        if (!dVar.f8030b.stop(j)) {
                            throw new IllegalStateException("Pipeline did not stop successfully.");
                        }
                    }
                    d dVar2 = (d) eVar2.f3056f;
                    synchronized (dVar2) {
                        long j6 = dVar2.f8031c;
                        if (j6 != 0) {
                            dVar2.f8030b.stop(j6);
                            dVar2.f8030b.close(dVar2.f8031c, dVar2.f8032d, dVar2.f8033e, dVar2.f8034f, dVar2.f8035g);
                            dVar2.f8031c = 0L;
                            dVar2.f8030b.r();
                        }
                    }
                    eVar2.f3056f = null;
                }
                eVar2.f3052b = false;
                z2 = true;
                eVar2.f3053c = true;
                this.f2880h = null;
            } else {
                z2 = true;
            }
            parcel2.writeNoException();
            return z2;
        }
        if (i5 != 3) {
            if (i5 != 4) {
                return false;
            }
            O2.b.M(parcel.readStrongBinder());
            Parcelable.Creator<V3> creator = V3.CREATOR;
            int i10 = O1.f7728a;
            V3 createFromParcel = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
            O1.a(parcel);
            throw new RemoteException("#recognizeBitmap should not be triggered from text thick client.");
        }
        O2.a M5 = O2.b.M(parcel.readStrongBinder());
        Parcelable.Creator<V3> creator2 = V3.CREATOR;
        int i11 = O1.f7728a;
        V3 createFromParcel2 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
        O1.a(parcel);
        e eVar3 = this.f2880h;
        if (eVar3 == null) {
            throw new RemoteException("Process is started without initiation.");
        }
        b a8 = eVar3.a();
        if (a8.f3046b.c()) {
            a3 = S3.a.a(a8);
        } else {
            try {
                int i12 = createFromParcel2.f7781S;
                int i13 = createFromParcel2.f7784V;
                if (i12 == -1) {
                    Log.d("PipelineManager", "Start process bitmap");
                    Bitmap bitmap = (Bitmap) O2.b.N(M5);
                    C.h(bitmap);
                    Bitmap.Config config = bitmap.getConfig();
                    Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                    if (config != config2) {
                        Log.d("PipelineManager", "Input bitmap is not ARGB_8888 config. Converting it to ARGB_8888 from ".concat(String.valueOf(bitmap.getConfig())));
                        bitmap = bitmap.copy(config2, bitmap.isMutable());
                    }
                    d dVar3 = (d) eVar3.f3056f;
                    C.h(dVar3);
                    a6 = dVar3.b(SystemClock.elapsedRealtime() * 1000, bitmap, i13 != 1 ? i13 != 2 ? i13 != 3 ? 1 : 2 : 3 : 4);
                } else if (i12 == 35) {
                    Log.d("PipelineManager", "Start process YUV");
                    Object N5 = O2.b.N(M5);
                    C.h(N5);
                    Image.Plane[] planes = ((Image) N5).getPlanes();
                    d dVar4 = (d) eVar3.f3056f;
                    C.h(dVar4);
                    long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                    Image.Plane plane = planes[0];
                    C.h(plane);
                    ByteBuffer buffer = plane.getBuffer();
                    Image.Plane plane2 = planes[1];
                    C.h(plane2);
                    ByteBuffer buffer2 = plane2.getBuffer();
                    Image.Plane plane3 = planes[2];
                    C.h(plane3);
                    ByteBuffer buffer3 = plane3.getBuffer();
                    int i14 = createFromParcel2.f7782T;
                    int i15 = createFromParcel2.f7783U;
                    Image.Plane plane4 = planes[0];
                    C.h(plane4);
                    int rowStride = plane4.getRowStride();
                    Image.Plane plane5 = planes[1];
                    C.h(plane5);
                    int rowStride2 = plane5.getRowStride();
                    Image.Plane plane6 = planes[1];
                    C.h(plane6);
                    int pixelStride = plane6.getPixelStride();
                    if (i13 != 1) {
                        i6 = i14;
                        i7 = i13 != 2 ? i13 != 3 ? 1 : 2 : 3;
                    } else {
                        i6 = i14;
                        i7 = 4;
                    }
                    a6 = dVar4.c(elapsedRealtime, buffer, buffer2, buffer3, i6, i15, rowStride, rowStride2, pixelStride, i7);
                } else if (i12 == 17) {
                    Log.d("PipelineManager", "Start process NV21");
                    ByteBuffer byteBuffer = (ByteBuffer) O2.b.N(M5);
                    C.h(byteBuffer);
                    if (!byteBuffer.hasArray()) {
                        byteBuffer.rewind();
                        byte[] bArr = new byte[byteBuffer.limit()];
                        byteBuffer.get(bArr);
                        byteBuffer = ByteBuffer.wrap(bArr);
                    }
                    d dVar5 = (d) eVar3.f3056f;
                    C.h(dVar5);
                    a6 = dVar5.a(W2.a(byteBuffer, createFromParcel2));
                } else {
                    if (i12 != 842094169) {
                        throw new G3.a("Unsupported image format: " + createFromParcel2.f7781S, 3);
                    }
                    Log.d("PipelineManager", "Start process YV12");
                    Object N6 = O2.b.N(M5);
                    C.h(N6);
                    ByteBuffer a9 = I2.a((ByteBuffer) N6);
                    d dVar6 = (d) eVar3.f3056f;
                    C.h(dVar6);
                    a6 = dVar6.a(W2.a(a9, createFromParcel2));
                }
                if (a6.c()) {
                    Log.d("PipelineManager", "OCR process succeeded via visionkit pipeline.");
                    l3.C c6 = (l3.C) a6.a();
                    N3.a.f2754b.getClass();
                    if (i13 == 0) {
                        matrix = null;
                    } else {
                        Matrix matrix2 = new Matrix();
                        int i16 = createFromParcel2.f7782T;
                        int i17 = createFromParcel2.f7783U;
                        matrix2.postTranslate((-i16) / 2.0f, (-i17) / 2.0f);
                        matrix2.postRotate(i13 * 90);
                        int i18 = i13 % 2;
                        int i19 = i18 != 0 ? i17 : i16;
                        if (i18 == 0) {
                            i16 = i17;
                        }
                        matrix2.postTranslate(i19 / 2.0f, i16 / 2.0f);
                        matrix = matrix2;
                    }
                    boolean z6 = eVar3.f3053c;
                    b bVar = new b(0, C1086i3.f7884S);
                    E5<C1146q> p6 = c6.q().p();
                    HashMap hashMap = new HashMap();
                    HashMap hashMap2 = new HashMap();
                    HashMap hashMap3 = new HashMap();
                    for (C1146q c1146q : p6) {
                        if (c1146q.p() == 6) {
                            C1119m4 b2 = U2.b(c1146q.s());
                            List c7 = U2.c(b2);
                            C1071g4 c1071g4 = new C1071g4(c1146q.o(), U2.a(c7, matrix), c7, c1146q.q(), b2.o());
                            Integer valueOf = Integer.valueOf(c1146q.r());
                            if (hashMap2.containsKey(valueOf)) {
                                c1134o33 = (C1134o3) hashMap2.get(valueOf);
                            } else {
                                C1134o3 c1134o34 = new C1134o3();
                                hashMap2.put(valueOf, c1134o34);
                                c1134o33 = c1134o34;
                            }
                            C.h(c1134o33);
                            c1134o33.a(c1071g4);
                        }
                    }
                    int i20 = 0;
                    while (i20 < p6.size()) {
                        C1146q c1146q2 = (C1146q) p6.get(i20);
                        if (c1146q2.p() != i9) {
                            i8 = i9;
                        } else {
                            C1119m4 b4 = U2.b(c1146q2.s());
                            List c8 = U2.c(b4);
                            i8 = i9;
                            Integer valueOf2 = Integer.valueOf(i20);
                            if (hashMap2.containsKey(valueOf2)) {
                                C1134o3 c1134o35 = (C1134o3) hashMap2.get(valueOf2);
                                C.h(c1134o35);
                                c1171t32 = c1134o35.b();
                            } else {
                                C1142p3 c1142p3 = AbstractC1157r3.f7953T;
                                c1171t32 = C1171t3.f7960W;
                            }
                            C1171t3 c1171t33 = c1171t32;
                            String o6 = c1146q2.o();
                            Rect a10 = U2.a(c8, matrix);
                            String a11 = V2.a(c1146q2.t().p());
                            float q2 = c1146q2.q();
                            float o7 = b4.o();
                            C.h(c1171t33);
                            C1039c4 c1039c4 = new C1039c4(q2, o7, a10, o6, a11, c8, c1171t33);
                            Integer valueOf3 = Integer.valueOf(c1146q2.r());
                            if (hashMap.containsKey(valueOf3)) {
                                c1134o32 = (C1134o3) hashMap.get(valueOf3);
                            } else {
                                C1134o3 c1134o36 = new C1134o3();
                                hashMap.put(valueOf3, c1134o36);
                                c1134o32 = c1134o36;
                            }
                            C.h(c1134o32);
                            c1134o32.a(c1039c4);
                        }
                        i20++;
                        i9 = i8;
                    }
                    int i21 = i9;
                    for (int i22 = 0; i22 < p6.size(); i22++) {
                        C1146q c1146q3 = (C1146q) p6.get(i22);
                        if (c1146q3.p() == 3) {
                            C1119m4 b6 = U2.b(c1146q3.s());
                            List c9 = U2.c(b6);
                            Integer valueOf4 = Integer.valueOf(i22);
                            if (hashMap.containsKey(valueOf4)) {
                                C1134o3 c1134o37 = (C1134o3) hashMap.get(valueOf4);
                                C.h(c1134o37);
                                c1171t3 = c1134o37.b();
                            } else {
                                C1142p3 c1142p32 = AbstractC1157r3.f7953T;
                                c1171t3 = C1171t3.f7960W;
                            }
                            C1171t3 c1171t34 = c1171t3;
                            String o8 = c1146q3.o();
                            Rect a12 = U2.a(c9, matrix);
                            String a13 = V2.a(c1146q3.t().p());
                            C.h(c1171t34);
                            C1047d4 c1047d4 = new C1047d4(c1146q3.q(), b6.o(), a12, o8, a13, c9, c1171t34);
                            Integer valueOf5 = Integer.valueOf(c1146q3.r());
                            if (hashMap3.containsKey(valueOf5)) {
                                c1134o3 = (C1134o3) hashMap3.get(valueOf5);
                            } else {
                                C1134o3 c1134o38 = new C1134o3();
                                hashMap3.put(Integer.valueOf(c1146q3.r()), c1134o38);
                                c1134o3 = c1134o38;
                            }
                            C.h(c1134o3);
                            c1134o3.a(c1047d4);
                        }
                    }
                    C1134o3 c1134o39 = new C1134o3();
                    for (int i23 = 0; i23 < p6.size(); i23++) {
                        C1146q c1146q4 = (C1146q) p6.get(i23);
                        if (c1146q4.p() == 4) {
                            List c10 = U2.c(U2.b(c1146q4.s()));
                            C1142p3 c1142p33 = AbstractC1157r3.f7953T;
                            C1171t3 c1171t35 = C1171t3.f7960W;
                            Integer valueOf6 = Integer.valueOf(i23);
                            if (hashMap3.containsKey(valueOf6)) {
                                C1134o3 c1134o310 = (C1134o3) hashMap3.get(valueOf6);
                                C.h(c1134o310);
                                c1171t35 = c1134o310.b();
                                hashMap3.remove(valueOf6);
                            }
                            L3.a aVar = new L3.a(10);
                            String a14 = X2.V3.a(c1171t35 != null ? new C0562w(c1171t35, (InterfaceC1094j3) aVar) : new C0571x(c1171t35, (InterfaceC1094j3) aVar));
                            Rect a15 = U2.a(c10, matrix);
                            String a16 = V2.a(c1146q4.t().p());
                            C.h(c1171t35);
                            c1134o39.a(new C1031b4(a14, a15, c10, a16, c1171t35));
                        }
                    }
                    Iterator it = hashMap3.values().iterator();
                    while (it.hasNext()) {
                        C1171t3 b7 = ((C1134o3) it.next()).b();
                        int i24 = b7.f7962V;
                        int i25 = 0;
                        while (i25 < i24) {
                            C1047d4 c1047d42 = (C1047d4) b7.get(i25);
                            c1134o39.a(new C1031b4(c1047d42.f7849S, c1047d42.f7850T, c1047d42.f7851U, c1047d42.f7852V, new C1171t3(i21, new Object[]{c1047d42})));
                            i25++;
                            i21 = 1;
                        }
                        i21 = 1;
                    }
                    C1171t3 b8 = c1134o39.b();
                    u uVar = new u(10);
                    S3.a aVar2 = new S3.a(bVar, new C1055e4(X2.V3.a(b8 != null ? new C0562w(b8, (InterfaceC1094j3) uVar) : new C0571x(b8, (InterfaceC1094j3) uVar)), b8), C1171t3.f7960W, z6);
                    eVar3.f3053c = false;
                    a3 = aVar2;
                } else {
                    a3 = S3.a.a(new b(3, new C1110l3(new RemoteException("VisionKit pipeline returns empty result."))));
                }
            } catch (G3.a e6) {
                a3 = S3.a.a(new b(2, new C1110l3(new RemoteException("Failed to process input image.".concat(String.valueOf(e6.getMessage()))))));
            }
        }
        b bVar2 = a3.f3041a;
        if (bVar2.f3046b.c()) {
            throw ((RemoteException) bVar2.f3046b.a());
        }
        C1055e4 c1055e4 = a3.f3042b;
        parcel2.writeNoException();
        parcel2.writeInt(1);
        c1055e4.writeToParcel(parcel2, 1);
        return true;
    }
}
