package kb;

/* loaded from: classes3.dex */
public abstract class b {
    public static final byte[] a(String str) {
        aa.k.f(str, "$this$asUtf8ToByteArray");
        byte[] bytes = str.getBytes(ha.d.f28723b);
        aa.k.e(bytes, "(this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final String b(byte[] bArr) {
        aa.k.f(bArr, "$this$toUtf8String");
        return new String(bArr, ha.d.f28723b);
    }
}
