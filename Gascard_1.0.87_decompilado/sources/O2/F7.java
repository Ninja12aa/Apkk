package O2;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import s0.C1645c;
import w5.EnumC1877a;
import x5.AbstractC1903c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class F7 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(File file, Function1 function1, AbstractC1903c abstractC1903c) {
        s0.K k6;
        int i6;
        try {
            if (abstractC1903c instanceof s0.K) {
                s0.K k7 = (s0.K) abstractC1903c;
                int i7 = k7.f12637Y;
                if ((i7 & Integer.MIN_VALUE) != 0) {
                    k7.f12637Y = i7 - Integer.MIN_VALUE;
                    k6 = k7;
                    Object obj = k6.f12636X;
                    Object obj2 = EnumC1877a.COROUTINE_SUSPENDED;
                    i6 = k6.f12637Y;
                    if (i6 == 0) {
                        if (i6 == 1) {
                            File file2 = k6.f12635Q;
                            J7.b(obj);
                            return obj;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    J7.b(obj);
                    k6.f12635Q = file;
                    k6.f12637Y = 1;
                    Object invoke = function1.invoke(k6);
                    if (invoke == obj2) {
                        return obj2;
                    }
                    return invoke;
                }
            }
            if (i6 == 0) {
            }
        } catch (IOException e5) {
            if (!(e5 instanceof C1645c)) {
                G5.i.f("file", file);
                if (file.exists()) {
                    if (file.isFile()) {
                        if (file.canRead()) {
                            if (file.canWrite()) {
                                throw E7.b(file, e5);
                            }
                            throw E7.b(file, e5);
                        }
                        if (file.canWrite()) {
                            throw E7.b(file, e5);
                        }
                        throw E7.b(file, e5);
                    }
                    if (file.canRead()) {
                        if (file.canWrite()) {
                            throw E7.b(file, e5);
                        }
                        throw E7.b(file, e5);
                    }
                    if (file.canWrite()) {
                        throw E7.b(file, e5);
                    }
                    throw E7.b(file, e5);
                }
                throw E7.b(file, e5);
            }
            throw e5;
        }
        k6 = new AbstractC1903c(abstractC1903c);
        Object obj3 = k6.f12636X;
        Object obj22 = EnumC1877a.COROUTINE_SUSPENDED;
        i6 = k6.f12637Y;
    }
}
