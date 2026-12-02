package v4;

import M1.C0153z;
import N2.r;
import O2.RunnableC0402y8;
import P2.C0466g3;
import P2.EnumC0430a3;
import P2.EnumC0460f3;
import P2.EnumC0496l3;
import P2.N4;
import P2.P4;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.MediaStore;
import b3.o;
import io.sentry.internal.debugmeta.b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import o4.l;
import q2.C1567k;
import u0.j;
import v2.C1846h;
import v2.v;
import w4.C1872b;
import z0.C1938g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1853a {

    /* renamed from: a, reason: collision with root package name */
    public volatile Bitmap f13837a;

    /* renamed from: b, reason: collision with root package name */
    public volatile io.flutter.plugin.editing.a f13838b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13839c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13840d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13841e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13842f;

    public C1853a(Bitmap bitmap, int i6) {
        v.g(bitmap);
        this.f13837a = bitmap;
        this.f13839c = bitmap.getWidth();
        this.f13840d = bitmap.getHeight();
        c(i6);
        this.f13841e = i6;
        this.f13842f = -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a2 A[PHI: r7
      0x00a2: PHI (r7v5 android.graphics.Matrix) = (r7v1 android.graphics.Matrix), (r7v2 android.graphics.Matrix) binds: [B:11:0x009f, B:28:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a4 A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a8 A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00af A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3 A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ba A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c5 A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083 A[Catch: FileNotFoundException -> 0x003a, TryCatch #5 {FileNotFoundException -> 0x003a, blocks: (B:3:0x0018, B:5:0x001e, B:7:0x002c, B:10:0x008a, B:11:0x009f, B:14:0x00d0, B:16:0x00d9, B:21:0x00a4, B:23:0x00a8, B:24:0x00af, B:25:0x00b3, B:26:0x00ba, B:27:0x00be, B:28:0x00c5, B:36:0x0083, B:42:0x0073, B:64:0x00f6, B:65:0x00fd), top: B:2:0x0018 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1853a a(Context context, Uri uri) {
        IOException iOException;
        C1938g c1938g;
        int c6;
        Matrix matrix;
        Bitmap createBitmap;
        v.h("Please provide a valid Context", context);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C1872b c1872b = C1872b.f13988b;
        ContentResolver contentResolver = context.getContentResolver();
        c1872b.getClass();
        C0153z c0153z = C1872b.f13987a;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap != null) {
                Matrix matrix2 = null;
                if ("content".equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                    try {
                        InputStream openInputStream = contentResolver.openInputStream(uri);
                        if (openInputStream != null) {
                            try {
                                c1938g = new C1938g(openInputStream);
                            } finally {
                            }
                        } else {
                            c1938g = null;
                        }
                        if (openInputStream != null) {
                            try {
                                openInputStream.close();
                            } catch (IOException e5) {
                                iOException = e5;
                                c0153z.a("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), iOException);
                                if (c1938g == null) {
                                }
                            }
                        }
                    } catch (IOException e6) {
                        iOException = e6;
                        c1938g = null;
                    }
                    if (c1938g == null) {
                        c6 = c1938g.c(1, "Orientation");
                        Matrix matrix3 = new Matrix();
                        int width = bitmap.getWidth();
                        int height = bitmap.getHeight();
                        switch (c6) {
                            case 2:
                                matrix2 = new Matrix();
                                matrix2.postScale(-1.0f, 1.0f);
                                matrix = matrix2;
                                break;
                            case 3:
                                matrix3.postRotate(180.0f);
                                matrix = matrix3;
                                break;
                            case 4:
                                matrix3.postScale(1.0f, -1.0f);
                                matrix = matrix3;
                                break;
                            case 5:
                                matrix3.postRotate(90.0f);
                                matrix3.postScale(-1.0f, 1.0f);
                                matrix = matrix3;
                                break;
                            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                matrix3.postRotate(90.0f);
                                matrix = matrix3;
                                break;
                            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                matrix3.postRotate(-90.0f);
                                matrix3.postScale(-1.0f, 1.0f);
                                matrix = matrix3;
                                break;
                            case 8:
                                matrix3.postRotate(-90.0f);
                                matrix = matrix3;
                                break;
                            default:
                                matrix = matrix2;
                                break;
                        }
                        if (matrix != null && bitmap != (createBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true))) {
                            bitmap.recycle();
                            bitmap = createBitmap;
                        }
                        C1853a c1853a = new C1853a(bitmap, 0);
                        Bitmap bitmap2 = bitmap;
                        d(-1, 4, elapsedRealtime, bitmap.getHeight(), bitmap2.getWidth(), bitmap2.getAllocationByteCount(), 0);
                        return c1853a;
                    }
                }
                c6 = 0;
                Matrix matrix32 = new Matrix();
                int width2 = bitmap.getWidth();
                int height2 = bitmap.getHeight();
                switch (c6) {
                }
                if (matrix != null) {
                    bitmap.recycle();
                    bitmap = createBitmap;
                }
                C1853a c1853a2 = new C1853a(bitmap, 0);
                Bitmap bitmap22 = bitmap;
                d(-1, 4, elapsedRealtime, bitmap.getHeight(), bitmap22.getWidth(), bitmap22.getAllocationByteCount(), 0);
                return c1853a2;
            }
            throw new IOException("The image Uri could not be resolved.");
        } catch (FileNotFoundException e7) {
            c0153z.a("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e7);
            throw e7;
        }
    }

    public static void c(int i6) {
        boolean z3 = true;
        if (i6 != 0 && i6 != 90 && i6 != 180 && i6 != 270) {
            z3 = false;
        }
        v.a("Invalid rotation. Only 0, 90, 180, 270 are supported currently.", z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004a  */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object, n.H0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(int i6, int i7, long j, int i8, int i9, int i10, int i11) {
        N4 n42;
        EnumC0496l3 enumC0496l3;
        o oVar;
        HashMap hashMap;
        long j6;
        EnumC0430a3 enumC0430a3;
        EnumC0460f3 enumC0460f3;
        String a6;
        synchronized (P4.class) {
            byte b6 = (byte) (((byte) 1) | 2);
            if (b6 == 3) {
                Object obj = new Object();
                synchronized (P4.class) {
                    try {
                        if (P4.f3460a == null) {
                            P4.f3460a = new r(2);
                        }
                        n42 = (N4) P4.f3460a.d(obj);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                long elapsedRealtime = SystemClock.elapsedRealtime() - j;
                enumC0496l3 = EnumC0496l3.INPUT_IMAGE_CONSTRUCTION;
                oVar = n42.f3447e;
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                hashMap = n42.f3451i;
                if (hashMap.get(enumC0496l3) != null) {
                    j6 = elapsedRealtime;
                } else {
                    j6 = elapsedRealtime;
                    if (elapsedRealtime2 - ((Long) hashMap.get(enumC0496l3)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
                        return;
                    }
                }
                hashMap.put(enumC0496l3, Long.valueOf(elapsedRealtime2));
                ?? obj2 = new Object();
                if (i6 == -1) {
                    if (i6 != 35) {
                        if (i6 != 842094169) {
                            if (i6 != 16) {
                                if (i6 != 17) {
                                    enumC0430a3 = EnumC0430a3.UNKNOWN_FORMAT;
                                } else {
                                    enumC0430a3 = EnumC0430a3.NV21;
                                }
                            } else {
                                enumC0430a3 = EnumC0430a3.NV16;
                            }
                        } else {
                            enumC0430a3 = EnumC0430a3.YV12;
                        }
                    } else {
                        enumC0430a3 = EnumC0430a3.YUV_420_888;
                    }
                } else {
                    enumC0430a3 = EnumC0430a3.BITMAP;
                }
                obj2.f11849M = enumC0430a3;
                if (i7 == 1) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 != 4) {
                                enumC0460f3 = EnumC0460f3.ANDROID_MEDIA_IMAGE;
                            } else {
                                enumC0460f3 = EnumC0460f3.FILEPATH;
                            }
                        } else {
                            enumC0460f3 = EnumC0460f3.BYTEBUFFER;
                        }
                    } else {
                        enumC0460f3 = EnumC0460f3.BYTEARRAY;
                    }
                } else {
                    enumC0460f3 = EnumC0460f3.BITMAP;
                }
                obj2.f11848L = enumC0460f3;
                obj2.f11850Q = Integer.valueOf(i10 & Integer.MAX_VALUE);
                obj2.f11852Y = Integer.valueOf(i8 & Integer.MAX_VALUE);
                obj2.f11851X = Integer.valueOf(i9 & Integer.MAX_VALUE);
                obj2.f11847H = Long.valueOf(j6 & Long.MAX_VALUE);
                obj2.f11853Z = Integer.valueOf(i11 & Integer.MAX_VALUE);
                C0466g3 c0466g3 = new C0466g3(obj2);
                C1567k c1567k = new C1567k(13);
                c1567k.f12440Q = c0466g3;
                b bVar = new b(c1567k);
                if (!oVar.g()) {
                    a6 = (String) oVar.d();
                } else {
                    a6 = C1846h.f13782c.a(n42.f3449g);
                }
                l.zza.execute(new RunnableC0402y8(n42, bVar, enumC0496l3, a6, 1));
            }
            StringBuilder sb = new StringBuilder();
            if ((b6 & 1) == 0) {
                sb.append(" enableFirelog");
            }
            if ((b6 & 2) == 0) {
                sb.append(" firelogEventType");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        long elapsedRealtime3 = SystemClock.elapsedRealtime() - j;
        enumC0496l3 = EnumC0496l3.INPUT_IMAGE_CONSTRUCTION;
        oVar = n42.f3447e;
        long elapsedRealtime22 = SystemClock.elapsedRealtime();
        hashMap = n42.f3451i;
        if (hashMap.get(enumC0496l3) != null) {
        }
        hashMap.put(enumC0496l3, Long.valueOf(elapsedRealtime22));
        ?? obj22 = new Object();
        if (i6 == -1) {
        }
        obj22.f11849M = enumC0430a3;
        if (i7 == 1) {
        }
        obj22.f11848L = enumC0460f3;
        obj22.f11850Q = Integer.valueOf(i10 & Integer.MAX_VALUE);
        obj22.f11852Y = Integer.valueOf(i8 & Integer.MAX_VALUE);
        obj22.f11851X = Integer.valueOf(i9 & Integer.MAX_VALUE);
        obj22.f11847H = Long.valueOf(j6 & Long.MAX_VALUE);
        obj22.f11853Z = Integer.valueOf(i11 & Integer.MAX_VALUE);
        C0466g3 c0466g32 = new C0466g3(obj22);
        C1567k c1567k2 = new C1567k(13);
        c1567k2.f12440Q = c0466g32;
        b bVar2 = new b(c1567k2);
        if (!oVar.g()) {
        }
        l.zza.execute(new RunnableC0402y8(n42, bVar2, enumC0496l3, a6, 1));
    }

    public final Image.Plane[] b() {
        if (this.f13838b == null) {
            return null;
        }
        return ((Image) this.f13838b.f7823L).getPlanes();
    }

    public C1853a(Image image, int i6, int i7, int i8) {
        this.f13838b = new io.flutter.plugin.editing.a(20, image);
        this.f13839c = i6;
        this.f13840d = i7;
        c(i8);
        this.f13841e = i8;
        this.f13842f = 35;
    }
}
