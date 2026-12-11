package H0;

import com.google.android.gms.internal.measurement.AbstractC0868j5;
import com.google.android.gms.internal.measurement.C0832g;
import com.google.android.gms.internal.measurement.E8;
import com.google.android.gms.internal.measurement.U7;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1792a;

    /* renamed from: b, reason: collision with root package name */
    public int f1793b;

    /* renamed from: c, reason: collision with root package name */
    public int f1794c;

    /* renamed from: d, reason: collision with root package name */
    public int f1795d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f1796e;

    /* renamed from: f, reason: collision with root package name */
    public Object f1797f;

    /* renamed from: g, reason: collision with root package name */
    public Object f1798g;

    public p(C0832g c0832g, Object[] objArr, StringBuilder sb) {
        this.f1792a = 2;
        this.f1793b = 0;
        this.f1794c = -1;
        AbstractC0868j5.b(c0832g, "context");
        this.f1796e = c0832g;
        this.f1795d = 0;
        this.f1797f = objArr;
        this.f1798g = sb;
    }

    public static void h(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(E8.a(obj));
        sb.append("]");
    }

    public void a() {
        this.f1793b = 1;
        this.f1797f = (s) this.f1796e;
        this.f1795d = 0;
    }

    public boolean b() {
        I0.a b2 = ((s) this.f1797f).f1812b.b();
        int a3 = b2.a(6);
        return !(a3 == 0 || ((ByteBuffer) b2.f2035V).get(a3 + b2.f2032S) == 0) || this.f1794c == 65039;
    }

    public void c() {
        if (this.f1794c == 0) {
            return;
        }
        HashMap hashMap = ((U7) this.f1798g).f7148d;
        int i5 = this.f1793b;
        int[] iArr = (int[]) this.f1796e;
        U7 u7 = (U7) hashMap.get(Integer.valueOf(iArr[i5]));
        while (true) {
            int i6 = (u7.f7146b - u7.f7145a) + 1;
            int i7 = this.f1794c;
            if (i6 > i7) {
                return;
            }
            int i8 = this.f1793b + i6;
            this.f1793b = i8;
            this.f1798g = u7;
            int i9 = i7 - i6;
            this.f1794c = i9;
            if (i9 > 0) {
                u7 = (U7) u7.f7148d.get(Integer.valueOf(iArr[i8]));
            }
        }
    }

    public void d() {
        U7 u7 = ((U7) this.f1798g).f7147c;
        if (u7 != null) {
            this.f1798g = u7;
        } else {
            this.f1798g = (U7) this.f1797f;
            int i5 = this.f1794c;
            if (i5 > 0) {
                this.f1794c = i5 - 1;
            }
            if (this.f1795d > 0) {
                this.f1793b++;
            }
        }
        c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if ((r10 instanceof java.math.BigDecimal) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0041, code lost:
    
        if ((r10 instanceof java.math.BigInteger) == false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(java.lang.Object r10, com.google.android.gms.internal.measurement.B8 r11, com.google.android.gms.internal.measurement.C8 r12) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.p.e(java.lang.Object, com.google.android.gms.internal.measurement.B8, com.google.android.gms.internal.measurement.C8):void");
    }

    public void f(U7 u7, StringBuilder sb) {
        for (U7 u72 : u7.f7148d.values()) {
            sb.append("  ");
            sb.append(u7);
            sb.append(" -> ");
            sb.append(u72);
            sb.append(" [label=\"");
            int i5 = u72.f7145a;
            int i6 = u72.f7146b + 1;
            int[] iArr = (int[]) this.f1796e;
            sb.append(Arrays.toString(Arrays.copyOfRange(iArr, i5, Math.min(iArr.length, i6))));
            sb.append("\"]\n");
            f(u72, sb);
        }
    }

    public boolean g(int i5, int i6, int i7, int i8) {
        if (i5 >= 0 && i7 >= 0) {
            int[] iArr = (int[]) this.f1796e;
            int length = iArr.length;
            int min = Math.min(length, i6);
            if (min - i5 == Math.min(length, i8) - i7) {
                for (int i9 = i5; i9 <= min; i9++) {
                    if (iArr[i9] != iArr[(i7 + i9) - i5]) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public String toString() {
        switch (this.f1792a) {
            case 1:
                StringBuilder sb = new StringBuilder("digraph {\n");
                f((U7) this.f1797f, sb);
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public p(int[] iArr) {
        this.f1792a = 1;
        this.f1796e = iArr;
        U7 u7 = new U7(-1, -1);
        this.f1797f = u7;
        this.f1798g = u7;
    }

    public p(s sVar) {
        this.f1792a = 0;
        this.f1793b = 1;
        this.f1796e = sVar;
        this.f1797f = sVar;
    }
}
