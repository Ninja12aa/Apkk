package O0;

import java.util.regex.Pattern;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: O0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0191b {

    /* renamed from: a, reason: collision with root package name */
    public final int f4827a;

    /* renamed from: b, reason: collision with root package name */
    public final String f4828b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4829c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4830d;

    public C0191b(int i9, int i10, int i11, String str) {
        this.f4827a = i9;
        this.f4828b = str;
        this.f4829c = i10;
        this.f4830d = i11;
    }

    public static C0191b a(String str) {
        String str2 = AbstractC1527v.f17731a;
        String[] split = str.split(StringUtils.SPACE, 2);
        AbstractC1506a.c(split.length == 2);
        String str3 = split[0];
        Pattern pattern = A.f4767a;
        try {
            int parseInt = Integer.parseInt(str3);
            int i9 = -1;
            String[] split2 = split[1].trim().split("/", -1);
            AbstractC1506a.c(split2.length >= 2);
            String str4 = split2[1];
            try {
                int parseInt2 = Integer.parseInt(str4);
                if (split2.length == 3) {
                    String str5 = split2[2];
                    try {
                        i9 = Integer.parseInt(str5);
                    } catch (NumberFormatException e9) {
                        throw C1342E.b(str5, e9);
                    }
                }
                return new C0191b(parseInt, parseInt2, i9, split2[0]);
            } catch (NumberFormatException e10) {
                throw C1342E.b(str4, e10);
            }
        } catch (NumberFormatException e11) {
            throw C1342E.b(str3, e11);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0191b.class == obj.getClass()) {
            C0191b c0191b = (C0191b) obj;
            if (this.f4827a == c0191b.f4827a && this.f4828b.equals(c0191b.f4828b) && this.f4829c == c0191b.f4829c && this.f4830d == c0191b.f4830d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC1330t.a((217 + this.f4827a) * 31, 31, this.f4828b) + this.f4829c) * 31) + this.f4830d;
    }
}
