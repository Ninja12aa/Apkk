package Y3;

import V3.C0623a;
import V3.e;
import java.sql.Date;
import java.sql.Timestamp;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f5289a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0623a f5290b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0623a f5291c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0623a f5292d;

    static {
        boolean z3;
        try {
            Class.forName("java.sql.Date");
            z3 = true;
        } catch (ClassNotFoundException unused) {
            z3 = false;
        }
        f5289a = z3;
        if (z3) {
            new e(Date.class);
            new e(Timestamp.class);
            f5290b = a.f5284c;
            f5291c = a.f5285d;
            f5292d = a.f5286e;
            return;
        }
        f5290b = null;
        f5291c = null;
        f5292d = null;
    }
}
