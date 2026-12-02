package androidx.datastore.preferences.protobuf;

import com.google.android.libraries.barhopper.RecognitionOptions;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final L f5848a;

    public M(x0 x0Var, x0 x0Var2, u0.j jVar) {
        this.f5848a = new L(x0Var, x0Var2, jVar);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0112. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0025. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(L l4, Object obj, Object obj2) {
        int k6;
        int a6;
        int j;
        x0 x0Var;
        int a7;
        int j6;
        x0 x0Var2 = l4.f5845a;
        int i6 = C0696t.f5966c;
        int i7 = 1;
        int i8 = C0691n.i(1);
        x0 x0Var3 = x0.GROUP;
        if (x0Var2 == x0Var3) {
            i8 *= 2;
        }
        int[] iArr = AbstractC0695s.f5964b;
        switch (iArr[x0Var2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                k6 = 8;
                int i9 = k6 + i8;
                x0Var = l4.f5846b;
                int i10 = C0691n.i(2);
                if (x0Var == x0Var3) {
                    i10 *= 2;
                }
                switch (iArr[x0Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i7 = 8;
                        return i7 + i10 + i9;
                    case 2:
                        ((Float) obj2).getClass();
                        i7 = 4;
                        return i7 + i10 + i9;
                    case 3:
                        i7 = C0691n.k(((Long) obj2).longValue());
                        return i7 + i10 + i9;
                    case 4:
                        i7 = C0691n.k(((Long) obj2).longValue());
                        return i7 + i10 + i9;
                    case 5:
                        i7 = C0691n.k(((Integer) obj2).intValue());
                        return i7 + i10 + i9;
                    case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                        ((Long) obj2).getClass();
                        i7 = 8;
                        return i7 + i10 + i9;
                    case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                        ((Integer) obj2).getClass();
                        i7 = 4;
                        return i7 + i10 + i9;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i7 + i10 + i9;
                    case 9:
                        i7 = ((B) ((AbstractC0678a) obj2)).a(null);
                        return i7 + i10 + i9;
                    case 10:
                        a7 = ((B) ((AbstractC0678a) obj2)).a(null);
                        j6 = C0691n.j(a7);
                        i7 = j6 + a7;
                        return i7 + i10 + i9;
                    case 11:
                        if (obj2 instanceof C0684g) {
                            a7 = ((C0684g) obj2).size();
                            j6 = C0691n.j(a7);
                            i7 = j6 + a7;
                            return i7 + i10 + i9;
                        }
                        i7 = C0691n.h((String) obj2);
                        return i7 + i10 + i9;
                    case 12:
                        if (obj2 instanceof C0684g) {
                            a7 = ((C0684g) obj2).size();
                            j6 = C0691n.j(a7);
                        } else {
                            a7 = ((byte[]) obj2).length;
                            j6 = C0691n.j(a7);
                        }
                        i7 = j6 + a7;
                        return i7 + i10 + i9;
                    case 13:
                        i7 = C0691n.j(((Integer) obj2).intValue());
                        return i7 + i10 + i9;
                    case 14:
                        ((Integer) obj2).getClass();
                        i7 = 4;
                        return i7 + i10 + i9;
                    case 15:
                        ((Long) obj2).getClass();
                        i7 = 8;
                        return i7 + i10 + i9;
                    case RecognitionOptions.DATA_MATRIX /* 16 */:
                        int intValue = ((Integer) obj2).intValue();
                        i7 = C0691n.j((intValue >> 31) ^ (intValue << 1));
                        return i7 + i10 + i9;
                    case 17:
                        long longValue = ((Long) obj2).longValue();
                        i7 = C0691n.k((longValue >> 63) ^ (longValue << 1));
                        return i7 + i10 + i9;
                    case 18:
                        i7 = C0691n.k(((Integer) obj2).intValue());
                        return i7 + i10 + i9;
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            case 2:
                ((Float) obj).getClass();
                k6 = 4;
                int i92 = k6 + i8;
                x0Var = l4.f5846b;
                int i102 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 3:
                k6 = C0691n.k(((Long) obj).longValue());
                int i922 = k6 + i8;
                x0Var = l4.f5846b;
                int i1022 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 4:
                k6 = C0691n.k(((Long) obj).longValue());
                int i9222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 5:
                k6 = C0691n.k(((Integer) obj).intValue());
                int i92222 = k6 + i8;
                x0Var = l4.f5846b;
                int i102222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Long) obj).getClass();
                k6 = 8;
                int i922222 = k6 + i8;
                x0Var = l4.f5846b;
                int i1022222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj).getClass();
                k6 = 4;
                int i9222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 8:
                ((Boolean) obj).getClass();
                k6 = 1;
                int i92222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i102222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 9:
                k6 = ((B) ((AbstractC0678a) obj)).a(null);
                int i922222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i1022222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 10:
                a6 = ((B) ((AbstractC0678a) obj)).a(null);
                j = C0691n.j(a6);
                k6 = a6 + j;
                int i9222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 11:
                if (obj instanceof C0684g) {
                    a6 = ((C0684g) obj).size();
                    j = C0691n.j(a6);
                    k6 = a6 + j;
                    int i92222222222 = k6 + i8;
                    x0Var = l4.f5846b;
                    int i102222222222 = C0691n.i(2);
                    if (x0Var == x0Var3) {
                    }
                    switch (iArr[x0Var.ordinal()]) {
                    }
                } else {
                    k6 = C0691n.h((String) obj);
                    int i922222222222 = k6 + i8;
                    x0Var = l4.f5846b;
                    int i1022222222222 = C0691n.i(2);
                    if (x0Var == x0Var3) {
                    }
                    switch (iArr[x0Var.ordinal()]) {
                    }
                }
            case 12:
                if (obj instanceof C0684g) {
                    a6 = ((C0684g) obj).size();
                    j = C0691n.j(a6);
                } else {
                    a6 = ((byte[]) obj).length;
                    j = C0691n.j(a6);
                }
                k6 = a6 + j;
                int i9222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 13:
                k6 = C0691n.j(((Integer) obj).intValue());
                int i92222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i102222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 14:
                ((Integer) obj).getClass();
                k6 = 4;
                int i922222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i1022222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 15:
                ((Long) obj).getClass();
                k6 = 8;
                int i9222222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case RecognitionOptions.DATA_MATRIX /* 16 */:
                int intValue2 = ((Integer) obj).intValue();
                k6 = C0691n.j((intValue2 >> 31) ^ (intValue2 << 1));
                int i92222222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i102222222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 17:
                long longValue2 = ((Long) obj).longValue();
                k6 = C0691n.k((longValue2 >> 63) ^ (longValue2 << 1));
                int i922222222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i1022222222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            case 18:
                k6 = C0691n.k(((Integer) obj).intValue());
                int i9222222222222222222 = k6 + i8;
                x0Var = l4.f5846b;
                int i10222222222222222222 = C0691n.i(2);
                if (x0Var == x0Var3) {
                }
                switch (iArr[x0Var.ordinal()]) {
                }
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }
}
