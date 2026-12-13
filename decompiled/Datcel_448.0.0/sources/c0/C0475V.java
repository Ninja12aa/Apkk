package c0;

import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import x7.C1502k;

/* renamed from: c0.V, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0475V implements InterfaceC0480a {

    /* renamed from: a, reason: collision with root package name */
    public final File f9581a;

    /* renamed from: b, reason: collision with root package name */
    public final C0493g0 f9582b;

    /* renamed from: c, reason: collision with root package name */
    public final Y1.g f9583c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f9584d;

    /* renamed from: e, reason: collision with root package name */
    public final Z7.d f9585e;

    public C0475V(File file, C0493g0 coordinator, Y1.g gVar) {
        kotlin.jvm.internal.k.f(coordinator, "coordinator");
        this.f9581a = file;
        this.f9582b = coordinator;
        this.f9583c = gVar;
        this.f9584d = new AtomicBoolean(false);
        this.f9585e = new Z7.d();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|7|(1:(3:10|11|12)(2:32|33))(2:34|(6:36|37|38|39|40|(1:42)(1:43))(2:53|54))|13|14|15|(2:(1:18)|19)(1:21)))|56|6|7|(0)(0)|13|14|15|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078 A[Catch: all -> 0x0079, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0079, blocks: (B:21:0x0078, B:28:0x008b, B:31:0x0088, B:27:0x0083), top: B:7:0x0020, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13, types: [c0.V] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v2, types: [B7.c, c0.T] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [c0.V] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r7v0, types: [c0.q] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(C0508q c0508q, B7.c cVar) {
        ?? r02;
        int i9;
        Throwable th;
        C0470P c0470p;
        boolean z8;
        C0475V c0475v;
        try {
            if (cVar instanceof C0473T) {
                C0473T c0473t = (C0473T) cVar;
                int i10 = c0473t.f9573f;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    c0473t.f9573f = i10 - Integer.MIN_VALUE;
                    r02 = c0473t;
                    Object obj = r02.f9571d;
                    A7.a aVar = A7.a.f168a;
                    i9 = r02.f9573f;
                    if (i9 != 0) {
                        p8.a.B(obj);
                        if (this.f9584d.get()) {
                            throw new IllegalStateException("StorageConnection has already been disposed.");
                        }
                        boolean d4 = this.f9585e.d();
                        try {
                            C0470P c0470p2 = new C0470P(this.f9581a);
                            try {
                                Boolean valueOf = Boolean.valueOf(d4);
                                r02.f9568a = this;
                                r02.f9569b = c0470p2;
                                r02.f9570c = d4;
                                r02.f9573f = 1;
                                Object b9 = c0508q.b(c0470p2, valueOf, r02);
                                if (b9 == aVar) {
                                    return aVar;
                                }
                                obj = b9;
                                z8 = d4;
                                c0475v = this;
                                c0470p = c0470p2;
                            } catch (Throwable th2) {
                                th = th2;
                                c0508q = d4;
                                r02 = this;
                                c0470p = c0470p2;
                                c0470p.close();
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            c0508q = d4;
                            r02 = this;
                            if (c0508q != 0) {
                            }
                            throw th;
                        }
                    } else {
                        if (i9 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c0508q = r02.f9570c;
                        c0470p = r02.f9569b;
                        r02 = r02.f9568a;
                        try {
                            p8.a.B(obj);
                            c0475v = r02;
                            z8 = c0508q;
                        } catch (Throwable th4) {
                            th = th4;
                            try {
                                c0470p.close();
                            } catch (Throwable th5) {
                                android.support.v4.media.session.b.a(th, th5);
                            }
                            throw th;
                        }
                    }
                    c0470p.close();
                    th = null;
                    if (th == null) {
                        throw th;
                    }
                    if (z8) {
                        c0475v.f9585e.e(null);
                    }
                    return obj;
                }
            }
            if (i9 != 0) {
            }
            c0470p.close();
            th = null;
            if (th == null) {
            }
        } catch (Throwable th6) {
            th = th6;
            if (c0508q != 0) {
                r02.f9585e.e(null);
            }
            throw th;
        }
        r02 = new C0473T(this, cVar);
        Object obj2 = r02.f9571d;
        A7.a aVar2 = A7.a.f168a;
        i9 = r02.f9573f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(7:(2:3|(11:5|6|7|(1:(1:(7:11|12|13|14|15|16|(4:18|(3:20|(1:22)(1:28)|(1:24)(2:25|26))|29|30)(1:31))(2:42|43))(1:44))(2:62|(5:64|(2:66|(2:68|69))|70|(1:72)|51)(2:73|74))|45|46|47|48|49|(5:52|14|15|16|(0)(0))|51))|46|47|48|49|(0)|51)|7|(0)(0)|45) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0118, code lost:
    
        r11 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0119, code lost:
    
        r12 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00db A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #0 {IOException -> 0x0118, blocks: (B:18:0x00db, B:20:0x00e1, B:22:0x00e9, B:25:0x00f5, B:26:0x0115, B:28:0x00ee, B:31:0x0123, B:38:0x0130, B:41:0x012d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0123 A[Catch: all -> 0x0116, IOException -> 0x0118, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IOException -> 0x0118, blocks: (B:18:0x00db, B:20:0x00e1, B:22:0x00e9, B:25:0x00f5, B:26:0x0115, B:28:0x00ee, B:31:0x0123, B:38:0x0130, B:41:0x012d), top: B:7:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C0467M c0467m, B7.c cVar) {
        C0474U c0474u;
        A7.a aVar;
        ?? r32;
        File file;
        C0475V c0475v;
        Z7.a aVar2;
        I7.p pVar;
        C0477X c0477x;
        Throwable th;
        C0477X c0477x2;
        File file2;
        C0475V c0475v2;
        try {
            try {
                try {
                    if (cVar instanceof C0474U) {
                        c0474u = (C0474U) cVar;
                        int i9 = c0474u.f9580t;
                        if ((i9 & Integer.MIN_VALUE) != 0) {
                            c0474u.f9580t = i9 - Integer.MIN_VALUE;
                            Object obj = c0474u.f9578e;
                            aVar = A7.a.f168a;
                            r32 = c0474u.f9580t;
                            if (r32 != 0) {
                                p8.a.B(obj);
                                if (this.f9584d.get()) {
                                    throw new IllegalStateException("StorageConnection has already been disposed.");
                                }
                                File file3 = this.f9581a;
                                File parentFile = file3.getCanonicalFile().getParentFile();
                                if (parentFile != null) {
                                    parentFile.mkdirs();
                                    if (!parentFile.isDirectory()) {
                                        throw new IOException("Unable to create parent directories of " + file3);
                                    }
                                }
                                c0474u.f9574a = this;
                                c0474u.f9575b = c0467m;
                                Z7.d dVar = this.f9585e;
                                c0474u.f9576c = dVar;
                                c0474u.f9580t = 1;
                                if (dVar.c(c0474u) != aVar) {
                                    c0475v = this;
                                    aVar2 = dVar;
                                    pVar = c0467m;
                                }
                                return aVar;
                            }
                            if (r32 != 1) {
                                if (r32 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c0477x2 = c0474u.f9577d;
                                file2 = (File) c0474u.f9576c;
                                aVar2 = (Z7.a) c0474u.f9575b;
                                c0475v2 = c0474u.f9574a;
                                try {
                                    p8.a.B(obj);
                                    try {
                                        c0477x2.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (file2.exists()) {
                                        File file4 = c0475v2.f9581a;
                                        if (!(Build.VERSION.SDK_INT >= 26 ? M.a.d(file2, file4) : file2.renameTo(file4))) {
                                            throw new IOException("Unable to rename " + file2 + " to " + c0475v2.f9581a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                        }
                                    }
                                    ((Z7.d) aVar2).e(null);
                                    return C1502k.f17666a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        c0477x2.close();
                                    } catch (Throwable th4) {
                                        android.support.v4.media.session.b.a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            Z7.a aVar3 = (Z7.a) c0474u.f9576c;
                            I7.p pVar2 = (I7.p) c0474u.f9575b;
                            c0475v = c0474u.f9574a;
                            p8.a.B(obj);
                            aVar2 = aVar3;
                            pVar = pVar2;
                            file = new File(c0475v.f9581a.getAbsolutePath() + ".tmp");
                            c0477x = new C0477X(file);
                            c0474u.f9574a = c0475v;
                            c0474u.f9575b = aVar2;
                            c0474u.f9576c = file;
                            c0474u.f9577d = c0477x;
                            c0474u.f9580t = 2;
                            if (pVar.invoke(c0477x, c0474u) != aVar) {
                                file2 = file;
                                c0475v2 = c0475v;
                                c0477x2 = c0477x;
                                c0477x2.close();
                                th = null;
                                if (th == null) {
                                }
                            }
                            return aVar;
                        }
                    }
                    c0474u.f9574a = c0475v;
                    c0474u.f9575b = aVar2;
                    c0474u.f9576c = file;
                    c0474u.f9577d = c0477x;
                    c0474u.f9580t = 2;
                    if (pVar.invoke(c0477x, c0474u) != aVar) {
                    }
                    return aVar;
                } catch (Throwable th5) {
                    th = th5;
                    c0477x2 = c0477x;
                    c0477x2.close();
                    throw th;
                }
                c0477x = new C0477X(file);
            } catch (IOException e9) {
                e = e9;
                if (file.exists()) {
                    file.delete();
                }
                throw e;
            }
            if (r32 != 0) {
            }
            file = new File(c0475v.f9581a.getAbsolutePath() + ".tmp");
        } catch (Throwable th6) {
            ((Z7.d) r32).e(null);
            throw th6;
        }
        c0474u = new C0474U(this, cVar);
        Object obj2 = c0474u.f9578e;
        aVar = A7.a.f168a;
        r32 = c0474u.f9580t;
    }

    @Override // c0.InterfaceC0480a
    public final void close() {
        this.f9584d.set(true);
        this.f9583c.invoke();
    }
}
