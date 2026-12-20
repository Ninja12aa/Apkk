package bb;

import ha.q;
import java.net.ProtocolException;
import org.locationtech.spatial4j.io.PolyshapeWriter;
import va.a0;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: d, reason: collision with root package name */
    public static final a f5296d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final a0 f5297a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5298b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5299c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final k a(String str) {
            a0 a0Var;
            int i10;
            String str2;
            aa.k.f(str, "statusLine");
            if (q.B(str, "HTTP/1.", false, 2, null)) {
                i10 = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                int charAt = str.charAt(7) - '0';
                if (charAt == 0) {
                    a0Var = a0.HTTP_1_0;
                } else {
                    if (charAt != 1) {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    a0Var = a0.HTTP_1_1;
                }
            } else {
                if (!q.B(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                a0Var = a0.HTTP_1_0;
                i10 = 4;
            }
            int i11 = i10 + 3;
            if (str.length() < i11) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            try {
                String substring = str.substring(i10, i11);
                aa.k.e(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                int parseInt = Integer.parseInt(substring);
                if (str.length() <= i11) {
                    str2 = "";
                } else {
                    if (str.charAt(i11) != ' ') {
                        throw new ProtocolException("Unexpected status line: " + str);
                    }
                    str2 = str.substring(i10 + 4);
                    aa.k.e(str2, "(this as java.lang.String).substring(startIndex)");
                }
                return new k(a0Var, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        }
    }

    public k(a0 a0Var, int i10, String str) {
        aa.k.f(a0Var, "protocol");
        aa.k.f(str, "message");
        this.f5297a = a0Var;
        this.f5298b = i10;
        this.f5299c = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f5297a == a0.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        sb2.append(this.f5298b);
        sb2.append(PolyshapeWriter.KEY_SEPERATOR);
        sb2.append(this.f5299c);
        String sb3 = sb2.toString();
        aa.k.e(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
