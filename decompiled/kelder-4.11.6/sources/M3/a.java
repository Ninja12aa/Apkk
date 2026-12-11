package M3;

import F2.C;
import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public volatile Bitmap f2473a;

    /* renamed from: b, reason: collision with root package name */
    public volatile ByteBuffer f2474b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2475c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2476d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2477e;

    /* renamed from: f, reason: collision with root package name */
    public final int f2478f;

    public a(Bitmap bitmap, int i5) {
        C.h(bitmap);
        this.f2473a = bitmap;
        this.f2475c = bitmap.getWidth();
        this.f2476d = bitmap.getHeight();
        boolean z2 = true;
        if (i5 != 0 && i5 != 90 && i5 != 180 && i5 != 270) {
            z2 = false;
        }
        C.b(z2, "Invalid rotation. Only 0, 90, 180, 270 are supported currently.");
        this.f2477e = i5;
        this.f2478f = -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00a7 A[PHI: r7
      0x00a7: PHI (r7v5 android.graphics.Matrix) = (r7v1 android.graphics.Matrix), (r7v2 android.graphics.Matrix) binds: [B:11:0x00a4, B:28:0x00ca] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00a9 A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00b4 A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8 A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c3 A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0088 A[Catch: FileNotFoundException -> 0x003f, TryCatch #2 {FileNotFoundException -> 0x003f, blocks: (B:3:0x001d, B:5:0x0023, B:7:0x0031, B:10:0x008f, B:11:0x00a4, B:14:0x00d5, B:16:0x00de, B:21:0x00a9, B:23:0x00ad, B:24:0x00b4, B:25:0x00b8, B:26:0x00bf, B:27:0x00c3, B:28:0x00ca, B:36:0x0088, B:42:0x0078, B:65:0x00fb, B:66:0x0102), top: B:2:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static M3.a a(android.content.Context r14, android.net.Uri r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M3.a.a(android.content.Context, android.net.Uri):M3.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(int r16, int r17, long r18, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M3.a.b(int, int, long, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(java.nio.ByteBuffer r5, int r6, int r7, int r8, int r9) {
        /*
            r4 = this;
            r4.<init>()
            r0 = 842094169(0x32315659, float:1.0322389E-8)
            r1 = 0
            r2 = 1
            if (r9 == r0) goto Lf
            r0 = 17
            if (r9 != r0) goto L11
            r9 = r0
        Lf:
            r0 = r2
            goto L12
        L11:
            r0 = r1
        L12:
            F2.C.a(r0)
            F2.C.h(r5)
            r4.f2474b = r5
            int r0 = r5.limit()
            int r3 = r6 * r7
            if (r0 <= r3) goto L24
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            java.lang.String r3 = "Image dimension, ByteBuffer size and format don't match. Please check if the ByteBuffer is in the decalred format."
            F2.C.b(r0, r3)
            r5.rewind()
            r4.f2475c = r6
            r4.f2476d = r7
            if (r8 == 0) goto L3f
            r5 = 90
            if (r8 == r5) goto L3f
            r5 = 180(0xb4, float:2.52E-43)
            if (r8 == r5) goto L3f
            r5 = 270(0x10e, float:3.78E-43)
            if (r8 != r5) goto L40
        L3f:
            r1 = r2
        L40:
            java.lang.String r5 = "Invalid rotation. Only 0, 90, 180, 270 are supported currently."
            F2.C.b(r1, r5)
            r4.f2477e = r8
            r4.f2478f = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M3.a.<init>(java.nio.ByteBuffer, int, int, int, int):void");
    }
}
