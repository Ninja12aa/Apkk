package f7;

import aa.g;
import aa.k;

/* loaded from: classes3.dex */
public enum b {
    IAM("iam"),
    NOTIFICATION("notification");


    /* renamed from: e, reason: collision with root package name */
    public static final a f27839e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f27840a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final b a(String str) {
            b bVar;
            if (str != null) {
                b[] values = b.values();
                int length = values.length;
                while (true) {
                    length--;
                    if (length < 0) {
                        bVar = null;
                        break;
                    }
                    bVar = values[length];
                    if (bVar.a(str)) {
                        break;
                    }
                }
                if (bVar != null) {
                    return bVar;
                }
            }
            return b.NOTIFICATION;
        }
    }

    b(String str) {
        this.f27840a = str;
    }

    public final boolean a(String str) {
        k.f(str, "otherName");
        return k.a(this.f27840a, str);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f27840a;
    }
}
