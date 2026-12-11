package C0;

import X2.AbstractC0317s;
import c5.AbstractC0767v;
import f5.C1328d;
import f5.InterfaceC1329e;
import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public final class n0 implements InterfaceC0049f0 {

    /* renamed from: a, reason: collision with root package name */
    public final I4.k f691a;

    /* renamed from: b, reason: collision with root package name */
    public final File f692b;

    /* renamed from: c, reason: collision with root package name */
    public final C1328d f693c;

    /* renamed from: d, reason: collision with root package name */
    public final String f694d;

    /* renamed from: e, reason: collision with root package name */
    public final String f695e;

    /* renamed from: f, reason: collision with root package name */
    public final String f696f;

    /* renamed from: g, reason: collision with root package name */
    public final k5.d f697g;

    /* renamed from: h, reason: collision with root package name */
    public final F4.l f698h;

    /* renamed from: i, reason: collision with root package name */
    public final F4.l f699i;

    public n0(I4.k context, File file) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(file, "file");
        this.f691a = context;
        this.f692b = file;
        Object obj = r0.f718b;
        this.f693c = new C1328d(new q0(file, null), I4.l.f2130S, -2, e5.a.f8747S);
        this.f694d = ".lock";
        this.f695e = ".version";
        this.f696f = "fcntl failed: EAGAIN";
        this.f697g = new k5.d();
        this.f698h = AbstractC0317s.b(new k0(this, 2));
        this.f699i = AbstractC0317s.b(new k0(this, 1));
    }

    public static final void f(n0 n0Var, File file) {
        n0Var.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                throw new IOException("Unable to create parent directories of " + file);
            }
        }
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    @Override // C0.InterfaceC0049f0
    public final Object a(K4.c cVar) {
        if (this.f699i.f1654T != F4.n.f1659a) {
            return new Integer(v0.f737b.nativeGetCounterValue(((v0) this.f699i.getValue()).f738a));
        }
        return AbstractC0767v.s(this.f691a, new i0(this, null), cVar);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bf, blocks: (B:16:0x00bb, B:30:0x00dc, B:31:0x00df), top: B:7:0x0022, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00dc A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #7 {all -> 0x00bf, blocks: (B:16:0x00bb, B:30:0x00dc, B:31:0x00df), top: B:7:0x0022, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r1v0, types: [J4.a, java.io.Closeable, java.lang.Object] */
    @Override // C0.InterfaceC0049f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(R4.l r9, K4.c r10) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.n0.b(R4.l, K4.c):java.lang.Object");
    }

    @Override // C0.InterfaceC0049f0
    public final InterfaceC1329e c() {
        return this.f693c;
    }

    @Override // C0.InterfaceC0049f0
    public final Object d(S s6) {
        if (this.f699i.f1654T != F4.n.f1659a) {
            return new Integer(v0.f737b.nativeIncrementAndGetCounterValue(((v0) this.f699i.getValue()).f738a));
        }
        return AbstractC0767v.s(this.f691a, new j0(this, null), s6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00dd A[Catch: all -> 0x00e1, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00e1, blocks: (B:15:0x00dd, B:24:0x00f8, B:25:0x00fb), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f8 A[Catch: all -> 0x00e1, TRY_ENTER, TryCatch #0 {all -> 0x00e1, blocks: (B:15:0x00dd, B:24:0x00f8, B:25:0x00fb), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /* JADX WARN: Type inference failed for: r2v0, types: [R4.p] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [C0.m0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [k5.d] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // C0.InterfaceC0049f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(R4.p r18, K4.c r19) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: C0.n0.e(R4.p, K4.c):java.lang.Object");
    }
}
