package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class a0 extends z {
    public static String A0(String str, int i6) {
        s5.h.f(str, "<this>");
        if (i6 >= 0) {
            String substring = str.substring(0, v5.d.c(i6, str.length()));
            s5.h.e(substring, "substring(...)");
            return substring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }
}
