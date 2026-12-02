package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d {
    private static final DebugMetadata a(a aVar) {
        return (DebugMetadata) aVar.getClass().getAnnotation(DebugMetadata.class);
    }

    private static final int b(a aVar) {
        Integer num;
        int i6;
        try {
            Field declaredField = aVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(aVar);
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            if (num != null) {
                i6 = num.intValue();
            } else {
                i6 = 0;
            }
            return i6 - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement c(a aVar) {
        int i6;
        String str;
        s5.h.f(aVar, "<this>");
        DebugMetadata a7 = a(aVar);
        if (a7 == null || a7.v() < 1) {
            return null;
        }
        int b7 = b(aVar);
        if (b7 < 0) {
            i6 = -1;
        } else {
            i6 = a7.l()[b7];
        }
        String b8 = f.f13343a.b(aVar);
        if (b8 == null) {
            str = a7.c();
        } else {
            str = b8 + '/' + a7.c();
        }
        return new StackTraceElement(str, a7.m(), a7.f(), i6);
    }
}
