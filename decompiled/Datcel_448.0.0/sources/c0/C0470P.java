package c0;

import f0.C0712b;
import f0.C0717g;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;
import w0.AbstractC1404c;

/* renamed from: c0.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0470P implements InterfaceC0480a {

    /* renamed from: a, reason: collision with root package name */
    public final File f9561a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f9562b = new AtomicBoolean(false);

    public C0470P(File file) {
        this.f9561a = file;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:(5:11|12|13|14|15)(2:25|26))(3:27|28|29))(2:40|(6:44|45|47|48|(1:50)|51)(2:42|43))|30|31))|69|6|7|(0)(0)|30|31|(3:(1:21)|(1:36)|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0070, code lost:
    
        r9 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9, types: [c0.P] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(C0470P c0470p, B7.c cVar) {
        C0469O c0469o;
        ?? r22;
        Throwable th;
        Closeable closeable;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        Throwable th2;
        if (cVar instanceof C0469O) {
            c0469o = (C0469O) cVar;
            int i9 = c0469o.f9560e;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c0469o.f9560e = i9 - Integer.MIN_VALUE;
                Object obj = c0469o.f9558c;
                A7.a aVar = A7.a.f168a;
                r22 = c0469o.f9560e;
                C0717g c0717g = C0717g.f11923a;
                boolean z8 = true;
                if (r22 != 0) {
                    p8.a.B(obj);
                    if (c0470p.f9562b.get()) {
                        throw new IllegalStateException("This scope has already been closed.");
                    }
                    try {
                        fileInputStream = new FileInputStream(c0470p.f9561a);
                    } catch (FileNotFoundException unused) {
                        if (!c0470p.f9561a.exists()) {
                            return new C0712b(z8);
                        }
                        FileInputStream fileInputStream3 = new FileInputStream(c0470p.f9561a);
                        try {
                            c0469o.f9556a = fileInputStream3;
                            c0469o.f9557b = null;
                            c0469o.f9560e = 2;
                            C0712b a2 = c0717g.a(fileInputStream3);
                            if (a2 != aVar) {
                                obj = a2;
                                closeable = fileInputStream3;
                                AbstractC1404c.c(closeable, null);
                                return obj;
                            }
                            return aVar;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = fileInputStream3;
                            throw th;
                        }
                    }
                    try {
                        c0469o.f9556a = c0470p;
                        c0469o.f9557b = fileInputStream;
                        c0469o.f9560e = 1;
                        C0712b a4 = c0717g.a(fileInputStream);
                        if (a4 != aVar) {
                            fileInputStream2 = fileInputStream;
                            obj = a4;
                        }
                        return aVar;
                    } catch (Throwable th4) {
                        r22 = c0470p;
                        fileInputStream2 = fileInputStream;
                        th2 = th4;
                        throw th;
                    }
                }
                if (r22 != 1) {
                    if (r22 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    closeable = (Closeable) c0469o.f9556a;
                    try {
                        p8.a.B(obj);
                        AbstractC1404c.c(closeable, null);
                        return obj;
                    } catch (Throwable th5) {
                        th = th5;
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                fileInputStream2 = c0469o.f9557b;
                r22 = (C0470P) c0469o.f9556a;
                try {
                    p8.a.B(obj);
                } catch (Throwable th6) {
                    th2 = th6;
                    try {
                        throw th;
                    } finally {
                    }
                }
                AbstractC1404c.c(fileInputStream2, null);
                return obj;
            }
        }
        c0469o = new C0469O(c0470p, cVar);
        Object obj2 = c0469o.f9558c;
        A7.a aVar2 = A7.a.f168a;
        r22 = c0469o.f9560e;
        C0717g c0717g2 = C0717g.f11923a;
        boolean z82 = true;
        if (r22 != 0) {
        }
        AbstractC1404c.c(fileInputStream2, null);
        return obj2;
    }

    @Override // c0.InterfaceC0480a
    public final void close() {
        this.f9562b.set(true);
    }
}
