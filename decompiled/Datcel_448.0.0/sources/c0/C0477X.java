package c0;

import f0.C0717g;
import java.io.FileOutputStream;
import w0.AbstractC1404c;
import x7.C1502k;

/* renamed from: c0.X, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0477X extends C0470P {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, B7.c cVar) {
        C0476W c0476w;
        int i9;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        if (cVar instanceof C0476W) {
            c0476w = (C0476W) cVar;
            int i10 = c0476w.f9590e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0476w.f9590e = i10 - Integer.MIN_VALUE;
                Object obj2 = c0476w.f9588c;
                A7.a aVar = A7.a.f168a;
                i9 = c0476w.f9590e;
                C1502k c1502k = C1502k.f17666a;
                if (i9 != 0) {
                    p8.a.B(obj2);
                    if (this.f9562b.get()) {
                        throw new IllegalStateException("This scope has already been closed.");
                    }
                    FileOutputStream fileOutputStream3 = new FileOutputStream(this.f9561a);
                    try {
                        C0717g c0717g = C0717g.f11923a;
                        C0499j0 c0499j0 = new C0499j0(fileOutputStream3);
                        c0476w.f9586a = fileOutputStream3;
                        c0476w.f9587b = fileOutputStream3;
                        c0476w.f9590e = 1;
                        c0717g.b(obj, c0499j0);
                        if (c1502k == aVar) {
                            return aVar;
                        }
                        fileOutputStream2 = fileOutputStream3;
                        fileOutputStream = fileOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream3;
                        throw th;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fileOutputStream2 = c0476w.f9587b;
                    fileOutputStream = c0476w.f9586a;
                    try {
                        p8.a.B(obj2);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            AbstractC1404c.c(fileOutputStream, th);
                            throw th3;
                        }
                    }
                }
                fileOutputStream2.getFD().sync();
                AbstractC1404c.c(fileOutputStream, null);
                return c1502k;
            }
        }
        c0476w = new C0476W(this, cVar);
        Object obj22 = c0476w.f9588c;
        A7.a aVar2 = A7.a.f168a;
        i9 = c0476w.f9590e;
        C1502k c1502k2 = C1502k.f17666a;
        if (i9 != 0) {
        }
        fileOutputStream2.getFD().sync();
        AbstractC1404c.c(fileOutputStream, null);
        return c1502k2;
    }
}
