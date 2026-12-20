package Ke;

import okhttp3.internal.ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: Ke.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractJsonLexer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LKe/g;", "", "<init>", "()V", "kotlinx-serialization-json"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0888g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0888g f4474a = new C0888g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final char[] f4475b = new char[117];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final byte[] f4476c = new byte[WebSocketProtocol.PAYLOAD_SHORT];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 32; i11++) {
        }
        a(8, 'b');
        a(9, 't');
        a(10, 'n');
        a(12, 'f');
        a(13, 'r');
        a(47, '/');
        a(34, '\"');
        a(92, '\\');
        f4474a.getClass();
        while (true) {
            byte[] bArr = f4476c;
            if (i10 >= 33) {
                bArr[9] = 3;
                bArr[10] = 3;
                bArr[13] = 3;
                bArr[32] = 3;
                bArr[44] = 4;
                bArr[58] = 5;
                bArr[123] = 6;
                bArr[125] = 7;
                bArr[91] = 8;
                bArr[93] = 9;
                bArr[34] = 1;
                bArr[92] = 2;
                return;
            }
            bArr[i10] = 127;
            i10++;
        }
    }

    private C0888g() {
    }

    public static void a(int i10, char c10) {
        if (c10 != 'u') {
            f4475b[c10] = (char) i10;
        }
    }
}
