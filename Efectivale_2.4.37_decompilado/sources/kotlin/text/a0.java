package kotlin.text;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
