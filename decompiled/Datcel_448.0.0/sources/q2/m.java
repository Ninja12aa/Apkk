package q2;

import J2.C0091s;
import J2.EnumC0090q;
import J5.C0137o;
import java.util.Random;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public class m extends RuntimeException {
    public static final long serialVersionUID = 1;

    public m(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !s.f15577o.get() || random.nextInt(100) <= 50) {
            return;
        }
        C0091s.a(new C0137o(str, 2), EnumC0090q.ErrorReport);
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        return message == null ? StringUtils.EMPTY : message;
    }
}
