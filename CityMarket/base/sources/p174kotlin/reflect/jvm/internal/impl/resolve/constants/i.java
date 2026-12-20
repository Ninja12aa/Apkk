package p174kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.InterfaceC3385x;

/* JADX INFO: compiled from: ConstantValueFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final i f32644a = new i();

    private i() {
    }

    public final C3032b a(List<?> list, InterfaceC3385x interfaceC3385x, PrimitiveType primitiveType) {
        List listI0 = CollectionsKt.i0(list);
        ArrayList arrayList = new ArrayList();
        Iterator it = listI0.iterator();
        while (it.hasNext()) {
            g<?> gVarB = b(it.next(), null);
            if (gVarB != null) {
                arrayList.add(gVarB);
            }
        }
        if (interfaceC3385x == null) {
            return new C3032b(arrayList, new h(primitiveType));
        }
        Y yR = interfaceC3385x.p().r(primitiveType);
        Intrinsics.checkNotNullExpressionValue(yR, "getPrimitiveArrayKotlinType(...)");
        return new y(arrayList, yR);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v23, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v29, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v34, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v39, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v45, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v50, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v51, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v55, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v58, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.reflect.jvm.internal.impl.resolve.constants.i] */
    @Nullable
    public final g<?> b(@Nullable Object obj, @Nullable InterfaceC3385x interfaceC3385x) {
        ?? C10;
        ?? C11;
        ?? C12;
        ?? C13;
        ?? C14;
        ?? C15;
        ?? C16;
        ?? C17;
        if (obj instanceof Byte) {
            return new C3034d(((Number) obj).byteValue());
        }
        if (obj instanceof Short) {
            return new v(((Number) obj).shortValue());
        }
        if (obj instanceof Integer) {
            return new n(((Number) obj).intValue());
        }
        if (obj instanceof Long) {
            return new t(((Number) obj).longValue());
        }
        if (obj instanceof Character) {
            return new e(((Character) obj).charValue());
        }
        if (obj instanceof Float) {
            return new m(((Number) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new j(((Number) obj).doubleValue());
        }
        if (obj instanceof Boolean) {
            return new C3033c(((Boolean) obj).booleanValue());
        }
        if (obj instanceof String) {
            return new w((String) obj);
        }
        int i10 = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int length = bArr.length;
            if (length == 0) {
                C17 = EmptyList.f31207a;
            } else if (length != 1) {
                Intrinsics.checkNotNullParameter(bArr, "<this>");
                C17 = new ArrayList(bArr.length);
                int length2 = bArr.length;
                while (i10 < length2) {
                    C17.add(Byte.valueOf(bArr[i10]));
                    i10++;
                }
            } else {
                C17 = C2979o.c(Byte.valueOf(bArr[0]));
            }
            return a(C17, interfaceC3385x, PrimitiveType.BYTE);
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 == 0) {
                C16 = EmptyList.f31207a;
            } else if (length3 != 1) {
                Intrinsics.checkNotNullParameter(sArr, "<this>");
                C16 = new ArrayList(sArr.length);
                int length4 = sArr.length;
                while (i10 < length4) {
                    C16.add(Short.valueOf(sArr[i10]));
                    i10++;
                }
            } else {
                C16 = C2979o.c(Short.valueOf(sArr[0]));
            }
            return a(C16, interfaceC3385x, PrimitiveType.SHORT);
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            int length5 = iArr.length;
            if (length5 == 0) {
                C15 = EmptyList.f31207a;
            } else if (length5 != 1) {
                Intrinsics.checkNotNullParameter(iArr, "<this>");
                C15 = new ArrayList(iArr.length);
                int length6 = iArr.length;
                while (i10 < length6) {
                    C15.add(Integer.valueOf(iArr[i10]));
                    i10++;
                }
            } else {
                C15 = C2979o.c(Integer.valueOf(iArr[0]));
            }
            return a(C15, interfaceC3385x, PrimitiveType.INT);
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            int length7 = jArr.length;
            if (length7 == 0) {
                C14 = EmptyList.f31207a;
            } else if (length7 != 1) {
                Intrinsics.checkNotNullParameter(jArr, "<this>");
                C14 = new ArrayList(jArr.length);
                int length8 = jArr.length;
                while (i10 < length8) {
                    C14.add(Long.valueOf(jArr[i10]));
                    i10++;
                }
            } else {
                C14 = C2979o.c(Long.valueOf(jArr[0]));
            }
            return a(C14, interfaceC3385x, PrimitiveType.LONG);
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            Intrinsics.checkNotNullParameter(cArr, "<this>");
            int length9 = cArr.length;
            if (length9 == 0) {
                C13 = EmptyList.f31207a;
            } else if (length9 != 1) {
                Intrinsics.checkNotNullParameter(cArr, "<this>");
                C13 = new ArrayList(cArr.length);
                int length10 = cArr.length;
                while (i10 < length10) {
                    C13.add(Character.valueOf(cArr[i10]));
                    i10++;
                }
            } else {
                C13 = C2979o.c(Character.valueOf(cArr[0]));
            }
            return a(C13, interfaceC3385x, PrimitiveType.CHAR);
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            Intrinsics.checkNotNullParameter(fArr, "<this>");
            int length11 = fArr.length;
            if (length11 == 0) {
                C12 = EmptyList.f31207a;
            } else if (length11 != 1) {
                Intrinsics.checkNotNullParameter(fArr, "<this>");
                C12 = new ArrayList(fArr.length);
                int length12 = fArr.length;
                while (i10 < length12) {
                    C12.add(Float.valueOf(fArr[i10]));
                    i10++;
                }
            } else {
                C12 = C2979o.c(Float.valueOf(fArr[0]));
            }
            return a(C12, interfaceC3385x, PrimitiveType.FLOAT);
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            Intrinsics.checkNotNullParameter(dArr, "<this>");
            int length13 = dArr.length;
            if (length13 == 0) {
                C11 = EmptyList.f31207a;
            } else if (length13 != 1) {
                Intrinsics.checkNotNullParameter(dArr, "<this>");
                C11 = new ArrayList(dArr.length);
                int length14 = dArr.length;
                while (i10 < length14) {
                    C11.add(Double.valueOf(dArr[i10]));
                    i10++;
                }
            } else {
                C11 = C2979o.c(Double.valueOf(dArr[0]));
            }
            return a(C11, interfaceC3385x, PrimitiveType.DOUBLE);
        }
        if (!(obj instanceof boolean[])) {
            if (obj == null) {
                return new u();
            }
            return null;
        }
        boolean[] zArr = (boolean[]) obj;
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        int length15 = zArr.length;
        if (length15 == 0) {
            C10 = EmptyList.f31207a;
        } else if (length15 != 1) {
            Intrinsics.checkNotNullParameter(zArr, "<this>");
            C10 = new ArrayList(zArr.length);
            int length16 = zArr.length;
            while (i10 < length16) {
                C10.add(Boolean.valueOf(zArr[i10]));
                i10++;
            }
        } else {
            C10 = C2979o.c(Boolean.valueOf(zArr[0]));
        }
        return a(C10, interfaceC3385x, PrimitiveType.BOOLEAN);
    }
}
