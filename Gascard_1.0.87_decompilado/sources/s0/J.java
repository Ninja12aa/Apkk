package s0;

import O2.H7;
import O2.J7;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function2;
import s5.C1686n;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J implements InterfaceC1644b {

    /* renamed from: a, reason: collision with root package name */
    public final File f12630a;

    /* renamed from: b, reason: collision with root package name */
    public final W f12631b;

    /* renamed from: c, reason: collision with root package name */
    public final C.a f12632c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f12633d;

    /* renamed from: e, reason: collision with root package name */
    public final X5.c f12634e;

    public J(File file, W w6, C.a aVar) {
        G5.i.f("coordinator", w6);
        this.f12630a = file;
        this.f12631b = w6;
        this.f12632c = aVar;
        this.f12633d = new AtomicBoolean(false);
        this.f12634e = new X5.c();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|40|41|(1:43)(1:44))(2:53|54))|13|14|15|(2:(1:18)|19)(1:21)))|56|6|7|(0)(0)|13|14|15|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[Catch: all -> 0x0072, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0072, blocks: (B:21:0x0071, B:31:0x007e, B:28:0x0081, B:27:0x0079), top: B:7:0x0022, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r9v0, types: [s0.p] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C1658p c1658p, AbstractC1903c abstractC1903c) {
        H h6;
        int i6;
        Throwable th;
        F f2;
        boolean z3;
        try {
            if (abstractC1903c instanceof H) {
                h6 = (H) abstractC1903c;
                int i7 = h6.f12623a0;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    h6.f12623a0 = i7 - Integer.MIN_VALUE;
                    Object obj = h6.f12621Y;
                    EnumC1877a enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = h6.f12623a0;
                    X5.c cVar = this.f12634e;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            c1658p = h6.f12619Q;
                            f2 = h6.f12620X;
                            try {
                                J7.b(obj);
                                z3 = c1658p;
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    f2.close();
                                } catch (Throwable th3) {
                                    H7.a(th, th3);
                                }
                                throw th;
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        J7.b(obj);
                        if (!this.f12633d.get()) {
                            boolean d6 = cVar.d();
                            try {
                                F f6 = new F(this.f12630a);
                                try {
                                    Boolean valueOf = Boolean.valueOf(d6);
                                    h6.f12620X = f6;
                                    h6.f12619Q = d6;
                                    h6.f12623a0 = 1;
                                    Object a6 = c1658p.a(f6, valueOf, h6);
                                    if (a6 == enumC1877a) {
                                        return enumC1877a;
                                    }
                                    obj = a6;
                                    z3 = d6;
                                    f2 = f6;
                                } catch (Throwable th4) {
                                    th = th4;
                                    c1658p = d6;
                                    f2 = f6;
                                    f2.close();
                                    throw th;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                c1658p = d6;
                                if (c1658p != 0) {
                                    cVar.e(null);
                                }
                                throw th;
                            }
                        } else {
                            throw new IllegalStateException("StorageConnection has already been disposed.");
                        }
                    }
                    f2.close();
                    th = null;
                    if (th != null) {
                        if (z3) {
                            cVar.e(null);
                        }
                        return obj;
                    }
                    throw th;
                }
            }
            if (i6 == 0) {
            }
            f2.close();
            th = null;
            if (th != null) {
            }
        } catch (Throwable th6) {
            th = th6;
        }
        h6 = new H(this, abstractC1903c);
        Object obj2 = h6.f12621Y;
        EnumC1877a enumC1877a2 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = h6.f12623a0;
        X5.c cVar2 = this.f12634e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0092, code lost:
    
        if (r11.c(r1) == r2) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce A[Catch: all -> 0x0105, IOException -> 0x0108, TRY_ENTER, TryCatch #8 {IOException -> 0x0108, all -> 0x0105, blocks: (B:19:0x00ce, B:21:0x00d4, B:23:0x00da, B:26:0x00e6, B:27:0x0104, B:29:0x00df, B:32:0x0114, B:41:0x011f, B:38:0x0122), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114 A[Catch: all -> 0x0105, IOException -> 0x0108, TRY_ENTER, TRY_LEAVE, TryCatch #8 {IOException -> 0x0108, all -> 0x0105, blocks: (B:19:0x00ce, B:21:0x00d4, B:23:0x00da, B:26:0x00e6, B:27:0x0104, B:29:0x00df, B:32:0x0114, B:41:0x011f, B:38:0x0122), top: B:7:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r10v28, types: [X5.a] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v8, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.io.File] */
    /* JADX WARN: Type inference failed for: r5v3, types: [s0.F, java.lang.Object, s0.L] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C c6, AbstractC1903c abstractC1903c) {
        I i6;
        Object obj;
        EnumC1877a enumC1877a;
        int i7;
        ?? r32;
        X5.c cVar;
        ?? r10;
        ?? f2;
        Throwable th;
        L l4;
        X5.a aVar;
        File file;
        boolean renameTo;
        try {
            try {
                try {
                    try {
                        if (abstractC1903c instanceof I) {
                            i6 = (I) abstractC1903c;
                            int i8 = i6.f12629b0;
                            if ((i8 & Integer.MIN_VALUE) != 0) {
                                i6.f12629b0 = i8 - Integer.MIN_VALUE;
                                obj = i6.f12627Z;
                                enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
                                i7 = i6.f12629b0;
                                File file2 = this.f12630a;
                                if (i7 == 0) {
                                    if (i7 != 1) {
                                        if (i7 == 2) {
                                            l4 = i6.f12626Y;
                                            file = (File) i6.f12625X;
                                            aVar = (X5.a) i6.f12624Q;
                                            try {
                                                J7.b(obj);
                                                try {
                                                    l4.close();
                                                    th = null;
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                }
                                                if (th != null) {
                                                    if (file.exists()) {
                                                        if (Build.VERSION.SDK_INT >= 26) {
                                                            renameTo = E2.a.n(file, file2);
                                                        } else {
                                                            renameTo = file.renameTo(file2);
                                                        }
                                                        if (!renameTo) {
                                                            throw new IOException("Unable to rename " + file + " to " + file2 + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                                        }
                                                    }
                                                    ((X5.c) aVar).e(null);
                                                    return C1686n.f12852a;
                                                }
                                                throw th;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                try {
                                                    l4.close();
                                                } catch (Throwable th4) {
                                                    H7.a(th, th4);
                                                }
                                                throw th;
                                            }
                                        }
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ?? r102 = (X5.a) i6.f12625X;
                                    Function2 function2 = (Function2) i6.f12624Q;
                                    J7.b(obj);
                                    cVar = r102;
                                    r10 = function2;
                                } else {
                                    J7.b(obj);
                                    if (!this.f12633d.get()) {
                                        File parentFile = file2.getCanonicalFile().getParentFile();
                                        if (parentFile != null) {
                                            parentFile.mkdirs();
                                            if (!parentFile.isDirectory()) {
                                                throw new IOException("Unable to create parent directories of " + file2);
                                            }
                                        }
                                        i6.f12624Q = c6;
                                        cVar = this.f12634e;
                                        i6.f12625X = cVar;
                                        i6.f12629b0 = 1;
                                        r10 = c6;
                                    } else {
                                        throw new IllegalStateException("StorageConnection has already been disposed.");
                                    }
                                }
                                r32 = new File(file2.getAbsolutePath() + ".tmp");
                                f2 = new F(r32);
                                i6.f12624Q = cVar;
                                i6.f12625X = r32;
                                i6.f12626Y = f2;
                                i6.f12629b0 = 2;
                                if (r10.invoke(f2, i6) != enumC1877a) {
                                    aVar = cVar;
                                    file = r32;
                                    l4 = f2;
                                    l4.close();
                                    th = null;
                                    if (th != null) {
                                    }
                                }
                                return enumC1877a;
                            }
                        }
                        i6.f12624Q = cVar;
                        i6.f12625X = r32;
                        i6.f12626Y = f2;
                        i6.f12629b0 = 2;
                        if (r10.invoke(f2, i6) != enumC1877a) {
                        }
                        return enumC1877a;
                    } catch (Throwable th5) {
                        th = th5;
                        l4 = f2;
                        l4.close();
                        throw th;
                    }
                    f2 = new F(r32);
                } catch (IOException e5) {
                    e = e5;
                    if (r32.exists()) {
                        r32.delete();
                    }
                    throw e;
                }
                if (i7 == 0) {
                }
                r32 = new File(file2.getAbsolutePath() + ".tmp");
            } catch (Throwable th6) {
                th = th6;
                ((X5.c) obj).e(null);
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            r32 = enumC1877a;
        } catch (Throwable th7) {
            th = th7;
            obj = i6;
            ((X5.c) obj).e(null);
            throw th;
        }
        i6 = new I(this, abstractC1903c);
        obj = i6.f12627Z;
        enumC1877a = EnumC1877a.COROUTINE_SUSPENDED;
        i7 = i6.f12629b0;
        File file22 = this.f12630a;
    }

    @Override // s0.InterfaceC1644b
    public final void close() {
        this.f12633d.set(true);
        this.f12632c.invoke();
    }
}
