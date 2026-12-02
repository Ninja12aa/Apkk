package A4;

import com.google.android.libraries.barhopper.RecognitionOptions;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f46a = {"UPPER", "LOWER", "DIGIT", "MIXED", "PUNCT"};

    /* renamed from: b, reason: collision with root package name */
    public static final int[][] f47b = {new int[]{0, 327708, 327710, 327709, 656318}, new int[]{590318, 0, 327710, 327709, 656318}, new int[]{262158, 590300, 0, 590301, 932798}, new int[]{327709, 327708, 656318, 0, 327710}, new int[]{327711, 656380, 656382, 656381, 0}};

    /* renamed from: c, reason: collision with root package name */
    public static final int[][] f48c;

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f49d;

    static {
        int[] iArr = {5, RecognitionOptions.QR_CODE};
        Class cls = Integer.TYPE;
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) cls, iArr);
        f48c = iArr2;
        iArr2[0][32] = 1;
        for (int i6 = 65; i6 <= 90; i6++) {
            f48c[0][i6] = i6 - 63;
        }
        f48c[1][32] = 1;
        for (int i7 = 97; i7 <= 122; i7++) {
            f48c[1][i7] = i7 - 95;
        }
        f48c[2][32] = 1;
        for (int i8 = 48; i8 <= 57; i8++) {
            f48c[2][i8] = i8 - 46;
        }
        int[] iArr3 = f48c[2];
        iArr3[44] = 12;
        iArr3[46] = 13;
        int[] iArr4 = {0, 32, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 27, 28, 29, 30, 31, 64, 92, 94, 95, 96, 124, 126, 127};
        for (int i9 = 0; i9 < 28; i9++) {
            f48c[3][iArr4[i9]] = i9;
        }
        int[] iArr5 = {0, 13, 0, 0, 0, 0, 33, 39, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 58, 59, 60, 61, 62, 63, 91, 93, 123, 125};
        for (int i10 = 0; i10 < 31; i10++) {
            int i11 = iArr5[i10];
            if (i11 > 0) {
                f48c[4][i11] = i10;
            }
        }
        int[][] iArr6 = (int[][]) Array.newInstance((Class<?>) cls, 6, 6);
        f49d = iArr6;
        for (int[] iArr7 : iArr6) {
            Arrays.fill(iArr7, -1);
        }
        int[][] iArr8 = f49d;
        iArr8[0][4] = 0;
        int[] iArr9 = iArr8[1];
        iArr9[4] = 0;
        iArr9[0] = 28;
        iArr8[3][4] = 0;
        int[] iArr10 = iArr8[2];
        iArr10[4] = 0;
        iArr10[0] = 15;
    }

    public static LinkedList a(LinkedList linkedList) {
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            Iterator it2 = linkedList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    f fVar2 = (f) it2.next();
                    if (fVar2.c(fVar)) {
                        break;
                    }
                    if (fVar.c(fVar2)) {
                        it2.remove();
                    }
                } else {
                    linkedList2.add(fVar);
                    break;
                }
            }
        }
        return linkedList2;
    }
}
