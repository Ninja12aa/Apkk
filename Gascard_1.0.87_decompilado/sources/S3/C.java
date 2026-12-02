package S3;

import B.AbstractC0025m0;
import a4.C0673b;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class C {
    private static final /* synthetic */ C[] $VALUES;
    public static final C BIG_DECIMAL;
    public static final C DOUBLE;
    public static final C LAZILY_PARSED_NUMBER;
    public static final C LONG_OR_DOUBLE;

    static {
        C c6 = new C() { // from class: S3.y
            @Override // S3.C
            public final Number a(C0673b c0673b) {
                return Double.valueOf(c0673b.nextDouble());
            }
        };
        DOUBLE = c6;
        C c7 = new C() { // from class: S3.z
            @Override // S3.C
            public final Number a(C0673b c0673b) {
                return new U3.k(c0673b.j());
            }
        };
        LAZILY_PARSED_NUMBER = c7;
        C c8 = new C() { // from class: S3.A
            @Override // S3.C
            public final Number a(C0673b c0673b) {
                String j = c0673b.j();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(j));
                    } catch (NumberFormatException unused) {
                        Double valueOf = Double.valueOf(j);
                        if (!valueOf.isInfinite()) {
                            if (valueOf.isNaN()) {
                            }
                            return valueOf;
                        }
                        if (!c0673b.f5477L) {
                            throw new IOException("JSON forbids NaN and infinities: " + valueOf + "; at path " + c0673b.t());
                        }
                        return valueOf;
                    }
                } catch (NumberFormatException e5) {
                    StringBuilder q6 = AbstractC0025m0.q("Cannot parse ", j, "; at path ");
                    q6.append(c0673b.t());
                    throw new RuntimeException(q6.toString(), e5);
                }
            }
        };
        LONG_OR_DOUBLE = c8;
        C c9 = new C() { // from class: S3.B
            @Override // S3.C
            public final Number a(C0673b c0673b) {
                String j = c0673b.j();
                try {
                    return new BigDecimal(j);
                } catch (NumberFormatException e5) {
                    StringBuilder q6 = AbstractC0025m0.q("Cannot parse ", j, "; at path ");
                    q6.append(c0673b.t());
                    throw new RuntimeException(q6.toString(), e5);
                }
            }
        };
        BIG_DECIMAL = c9;
        $VALUES = new C[]{c6, c7, c8, c9};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) $VALUES.clone();
    }

    public abstract Number a(C0673b c0673b);
}
