package G1;

import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;
import y0.C1521p;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f2380c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f2381d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f2382a = new C1521p();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f2383b = new StringBuilder();

    public static String a(C1521p c1521p, StringBuilder sb) {
        boolean z8 = false;
        sb.setLength(0);
        int i9 = c1521p.f17718b;
        int i10 = c1521p.f17719c;
        while (i9 < i10 && !z8) {
            char c3 = (char) c1521p.f17717a[i9];
            if ((c3 < 'A' || c3 > 'Z') && ((c3 < 'a' || c3 > 'z') && !((c3 >= '0' && c3 <= '9') || c3 == '#' || c3 == '-' || c3 == '.' || c3 == '_'))) {
                z8 = true;
            } else {
                i9++;
                sb.append(c3);
            }
        }
        c1521p.K(i9 - c1521p.f17718b);
        return sb.toString();
    }

    public static String b(C1521p c1521p, StringBuilder sb) {
        c(c1521p);
        if (c1521p.a() == 0) {
            return null;
        }
        String a2 = a(c1521p, sb);
        if (!a2.isEmpty()) {
            return a2;
        }
        return StringUtils.EMPTY + ((char) c1521p.x());
    }

    public static void c(C1521p c1521p) {
        while (true) {
            for (boolean z8 = true; c1521p.a() > 0 && z8; z8 = false) {
                int i9 = c1521p.f17718b;
                byte[] bArr = c1521p.f17717a;
                byte b9 = bArr[i9];
                char c3 = (char) b9;
                if (c3 == '\t' || c3 == '\n' || c3 == '\f' || c3 == '\r' || c3 == ' ') {
                    c1521p.K(1);
                } else {
                    int i10 = c1521p.f17719c;
                    int i11 = i9 + 2;
                    if (i11 <= i10) {
                        int i12 = i9 + 1;
                        if (b9 == 47 && bArr[i12] == 42) {
                            while (true) {
                                int i13 = i11 + 1;
                                if (i13 >= i10) {
                                    break;
                                }
                                if (((char) bArr[i11]) == '*' && ((char) bArr[i13]) == '/') {
                                    i11 += 2;
                                    i10 = i11;
                                } else {
                                    i11 = i13;
                                }
                            }
                            c1521p.K(i10 - c1521p.f17718b);
                        }
                    }
                }
            }
            return;
        }
    }
}
