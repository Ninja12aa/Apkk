package b5;

import W2.u;
import X2.R3;
import kotlin.jvm.internal.l;
import u.AbstractC1781v;

/* renamed from: b5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0704a implements Comparable {

    /* renamed from: T, reason: collision with root package name */
    public static final u f6386T = new u(16);

    /* renamed from: U, reason: collision with root package name */
    public static final long f6387U = R3.a(4611686018427387903L);

    /* renamed from: V, reason: collision with root package name */
    public static final long f6388V = R3.a(-4611686018427387903L);

    /* renamed from: S, reason: collision with root package name */
    public final long f6389S;

    public static final void a(StringBuilder sb, int i5, int i6, int i7, String str, boolean z2) {
        CharSequence charSequence;
        sb.append(i5);
        if (i6 != 0) {
            sb.append('.');
            String valueOf = String.valueOf(i6);
            l.f(valueOf, "<this>");
            if (i7 < 0) {
                throw new IllegalArgumentException(AbstractC1781v.c(i7, "Desired length ", " is less than zero."));
            }
            if (i7 <= valueOf.length()) {
                charSequence = valueOf.subSequence(0, valueOf.length());
            } else {
                StringBuilder sb2 = new StringBuilder(i7);
                int length = i7 - valueOf.length();
                int i8 = 1;
                if (1 <= length) {
                    while (true) {
                        sb2.append('0');
                        if (i8 == length) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
                sb2.append((CharSequence) valueOf);
                charSequence = sb2;
            }
            String obj = charSequence.toString();
            int i9 = -1;
            int length2 = obj.length() - 1;
            if (length2 >= 0) {
                while (true) {
                    int i10 = length2 - 1;
                    if (obj.charAt(length2) != '0') {
                        i9 = length2;
                        break;
                    } else if (i10 < 0) {
                        break;
                    } else {
                        length2 = i10;
                    }
                }
            }
            int i11 = i9 + 1;
            if (z2 || i11 >= 3) {
                sb.append((CharSequence) obj, 0, ((i9 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) obj, 0, i11);
            }
        }
        sb.append(str);
    }

    public static int b(long j, long j6) {
        long j7 = j ^ j6;
        if (j7 >= 0 && (((int) j7) & 1) != 0) {
            int i5 = (((int) j) & 1) - (((int) j6) & 1);
            return j < 0 ? -i5 : i5;
        }
        if (j < j6) {
            return -1;
        }
        return j == j6 ? 0 : 1;
    }

    public static final boolean c(long j) {
        return j == f6387U || j == f6388V;
    }

    public static final long d(long j, c unit) {
        l.f(unit, "unit");
        if (j == f6387U) {
            return Long.MAX_VALUE;
        }
        if (j == f6388V) {
            return Long.MIN_VALUE;
        }
        long j6 = j >> 1;
        c sourceUnit = (((int) j) & 1) == 0 ? c.f6391T : c.f6392U;
        l.f(sourceUnit, "sourceUnit");
        return unit.f6398S.convert(j6, sourceUnit.f6398S);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return b(this.f6389S, ((C0704a) obj).f6389S);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0704a) {
            return this.f6389S == ((C0704a) obj).f6389S;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f6389S);
    }

    public final String toString() {
        long j;
        int d4;
        int i5;
        int i6;
        int i7;
        long j6 = this.f6389S;
        if (j6 == 0) {
            return "0s";
        }
        if (j6 == f6387U) {
            return "Infinity";
        }
        if (j6 == f6388V) {
            return "-Infinity";
        }
        boolean z2 = j6 < 0;
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append('-');
        }
        if (j6 < 0) {
            j6 = (((int) j6) & 1) + ((-(j6 >> 1)) << 1);
            int i8 = b.f6390a;
        }
        long d6 = d(j6, c.f6396Y);
        if (c(j6)) {
            j = 0;
            d4 = 0;
        } else {
            j = 0;
            d4 = (int) (d(j6, c.f6395X) % 24);
        }
        int d7 = c(j6) ? 0 : (int) (d(j6, c.f6394W) % 60);
        int d8 = c(j6) ? 0 : (int) (d(j6, c.f6393V) % 60);
        if (c(j6)) {
            i5 = 0;
        } else {
            i5 = (int) ((((int) j6) & 1) == 1 ? ((j6 >> 1) % 1000) * 1000000 : (j6 >> 1) % 1000000000);
        }
        boolean z6 = d6 != j;
        boolean z7 = d4 != 0;
        boolean z8 = d7 != 0;
        boolean z9 = (d8 == 0 && i5 == 0) ? false : true;
        if (z6) {
            sb.append(d6);
            sb.append('d');
            i6 = 1;
        } else {
            i6 = 0;
        }
        if (z7 || (z6 && (z8 || z9))) {
            int i9 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            sb.append(d4);
            sb.append('h');
            i6 = i9;
        }
        if (z8 || (z9 && (z7 || z6))) {
            int i10 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            sb.append(d7);
            sb.append('m');
            i6 = i10;
        }
        if (z9) {
            i7 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            if (d8 != 0 || z6 || z7 || z8) {
                a(sb, d8, i5, 9, "s", false);
            } else if (i5 >= 1000000) {
                a(sb, i5 / 1000000, i5 % 1000000, 6, "ms", false);
            } else if (i5 >= 1000) {
                a(sb, i5 / 1000, i5 % 1000, 3, "us", false);
            } else {
                sb.append(i5);
                sb.append("ns");
            }
        } else {
            i7 = i6;
        }
        if (z2 && i7 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }
}
