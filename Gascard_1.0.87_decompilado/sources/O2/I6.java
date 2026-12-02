package O2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class I6 {
    public static double[] a(int i6, double d6) {
        double[] dArr = new double[(i6 * 2) + 1];
        int i7 = -i6;
        if (i7 <= i6) {
            while (true) {
                dArr[i7 + i6] = Math.exp(((-i7) * i7) / ((2 * d6) * d6));
                if (i7 == i6) {
                    break;
                }
                i7++;
            }
        }
        return dArr;
    }
}
