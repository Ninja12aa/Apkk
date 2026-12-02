package j$.time.format;

import okhttp3.internal.connection.RealConnection;

/* loaded from: classes2.dex */
public class i implements f {

    /* renamed from: f, reason: collision with root package name */
    public static final long[] f12216f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, RealConnection.IDLE_CONNECTION_HEALTHY_NS};

    /* renamed from: a, reason: collision with root package name */
    public final j$.time.temporal.q f12217a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12218b;

    /* renamed from: c, reason: collision with root package name */
    public final int f12219c;

    /* renamed from: d, reason: collision with root package name */
    public final u f12220d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12221e;

    public i(j$.time.temporal.q qVar, int i6, int i7, u uVar) {
        this.f12217a = qVar;
        this.f12218b = i6;
        this.f12219c = i7;
        this.f12220d = uVar;
        this.f12221e = 0;
    }

    public i(j$.time.temporal.q qVar, int i6, int i7, u uVar, int i8) {
        this.f12217a = qVar;
        this.f12218b = i6;
        this.f12219c = i7;
        this.f12220d = uVar;
        this.f12221e = i8;
    }

    public i a() {
        if (this.f12221e == -1) {
            return this;
        }
        return new i(this.f12217a, this.f12218b, this.f12219c, this.f12220d, -1);
    }

    public i b(int i6) {
        return new i(this.f12217a, this.f12218b, this.f12219c, this.f12220d, this.f12221e + i6);
    }

    @Override // j$.time.format.f
    public boolean h(p pVar, StringBuilder sb) {
        j$.time.temporal.q qVar = this.f12217a;
        Long a7 = pVar.a(qVar);
        if (a7 == null) {
            return false;
        }
        long longValue = a7.longValue();
        s sVar = pVar.f12244b.f12205c;
        String l6 = longValue == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(longValue));
        int length = l6.length();
        int i6 = this.f12219c;
        if (length > i6) {
            throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " exceeds the maximum print width of " + i6);
        }
        sVar.getClass();
        int i7 = this.f12218b;
        u uVar = this.f12220d;
        if (longValue >= 0) {
            int i8 = c.f12210a[uVar.ordinal()];
            if (i8 != 1) {
                if (i8 == 2) {
                    sb.append('+');
                }
            } else if (i7 < 19 && longValue >= f12216f[i7]) {
                sb.append('+');
            }
        } else {
            int i9 = c.f12210a[uVar.ordinal()];
            if (i9 == 1 || i9 == 2 || i9 == 3) {
                sb.append('-');
            } else if (i9 == 4) {
                throw new RuntimeException("Field " + qVar + " cannot be printed as the value " + longValue + " cannot be negative according to the SignStyle");
            }
        }
        for (int i10 = 0; i10 < i7 - l6.length(); i10++) {
            sb.append('0');
        }
        sb.append(l6);
        return true;
    }

    public String toString() {
        int i6 = this.f12219c;
        j$.time.temporal.q qVar = this.f12217a;
        u uVar = this.f12220d;
        int i7 = this.f12218b;
        if (i7 == 1 && i6 == 19 && uVar == u.NORMAL) {
            return "Value(" + qVar + ")";
        }
        if (i7 == i6 && uVar == u.NOT_NEGATIVE) {
            return "Value(" + qVar + "," + i7 + ")";
        }
        return "Value(" + qVar + "," + i7 + "," + i6 + "," + uVar + ")";
    }
}
