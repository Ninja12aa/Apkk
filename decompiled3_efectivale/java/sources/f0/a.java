package f0;

import androidx.sqlite.db.SupportSQLiteProgram;
import androidx.sqlite.db.SupportSQLiteQuery;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class a implements SupportSQLiteQuery {

    /* renamed from: b, reason: collision with root package name */
    private final String f11760b;

    /* renamed from: e, reason: collision with root package name */
    private final Object[] f11761e;

    public a(String str, Object[] objArr) {
        this.f11760b = str;
        this.f11761e = objArr;
    }

    private static void a(SupportSQLiteProgram supportSQLiteProgram, int i6, Object obj) {
        long j6;
        if (obj == null) {
            supportSQLiteProgram.V(i6);
            return;
        }
        if (obj instanceof byte[]) {
            supportSQLiteProgram.G(i6, (byte[]) obj);
            return;
        }
        if (obj instanceof Float) {
            supportSQLiteProgram.r(i6, ((Float) obj).floatValue());
            return;
        }
        if (obj instanceof Double) {
            supportSQLiteProgram.r(i6, ((Double) obj).doubleValue());
            return;
        }
        if (obj instanceof Long) {
            supportSQLiteProgram.D(i6, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof Integer) {
            supportSQLiteProgram.D(i6, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Short) {
            supportSQLiteProgram.D(i6, ((Short) obj).shortValue());
            return;
        }
        if (obj instanceof Byte) {
            supportSQLiteProgram.D(i6, ((Byte) obj).byteValue());
            return;
        }
        if (obj instanceof String) {
            supportSQLiteProgram.l(i6, (String) obj);
            return;
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                j6 = 1;
            } else {
                j6 = 0;
            }
            supportSQLiteProgram.D(i6, j6);
            return;
        }
        throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i6 + " Supported types: null, byte[], float, double, long, int, short, byte, string");
    }

    public static void d(SupportSQLiteProgram supportSQLiteProgram, Object[] objArr) {
        if (objArr != null) {
            int length = objArr.length;
            int i6 = 0;
            while (i6 < length) {
                Object obj = objArr[i6];
                i6++;
                a(supportSQLiteProgram, i6, obj);
            }
        }
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public String b() {
        return this.f11760b;
    }

    @Override // androidx.sqlite.db.SupportSQLiteQuery
    public void c(SupportSQLiteProgram supportSQLiteProgram) {
        d(supportSQLiteProgram, this.f11761e);
    }

    public a(String str) {
        this(str, null);
    }
}
