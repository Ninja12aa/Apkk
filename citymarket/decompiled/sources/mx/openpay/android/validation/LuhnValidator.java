package mx.openpay.android.validation;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class LuhnValidator {
    private static final int multiplicator = 2;

    public static boolean passesLuhnTest(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        for (char c10 : charArray) {
            if (Character.isDigit(c10)) {
                arrayList.add(Integer.valueOf(c10 - '0'));
            }
        }
        int i10 = 0;
        boolean z10 = false;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int intValue = ((Integer) arrayList.get(size)).intValue();
            if (z10) {
                intValue *= 2;
            }
            if (intValue > 9) {
                intValue = (intValue % 10) + (intValue / 10);
            }
            i10 += intValue;
            z10 = !z10;
        }
        return i10 % 10 == 0;
    }
}
