package t1;

import M1.C0150w;
import M1.EnumC0147t;
import java.util.Random;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class n extends RuntimeException {

    /* renamed from: H, reason: collision with root package name */
    public static final /* synthetic */ int f12984H = 0;

    public n() {
    }

    @Override // java.lang.Throwable
    public String toString() {
        String message = getMessage();
        if (message == null) {
            return "";
        }
        return message;
    }

    public n(String str) {
        super(str);
        Random random = new Random();
        if (str == null || !s.f13009o.get() || random.nextInt(100) <= 50) {
            return;
        }
        C0150w.a(new O3.n(str, 20), EnumC0147t.ErrorReport);
    }
}
