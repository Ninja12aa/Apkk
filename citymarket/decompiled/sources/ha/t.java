package ha;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class t extends s {
    public static String H0(String str, int i10) {
        int c10;
        aa.k.f(str, "<this>");
        if (i10 >= 0) {
            c10 = ea.g.c(i10, str.length());
            String substring = str.substring(0, c10);
            aa.k.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i10 + " is less than zero.").toString());
    }
}
