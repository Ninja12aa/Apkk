package E1;

import U4.e;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;
import u7.AbstractC1330t;
import x0.C1435b;
import x1.C1436a;
import x1.k;
import x1.l;
import x4.AbstractC1451L;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;
import y0.InterfaceC1511f;

/* loaded from: classes.dex */
public final class a implements l {

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f2016a = new C1521p();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2017b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2018c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2019d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2020e;

    /* renamed from: f, reason: collision with root package name */
    public final float f2021f;

    /* renamed from: t, reason: collision with root package name */
    public final int f2022t;

    public a(List list) {
        if (list.size() != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.f2018c = 0;
            this.f2019d = -1;
            this.f2020e = "sans-serif";
            this.f2017b = false;
            this.f2021f = 0.85f;
            this.f2022t = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.f2018c = bArr[24];
        this.f2019d = ((bArr[26] & ForkServer.ERROR) << 24) | ((bArr[27] & ForkServer.ERROR) << 16) | ((bArr[28] & ForkServer.ERROR) << 8) | (bArr[29] & ForkServer.ERROR);
        this.f2020e = "Serif".equals(new String(bArr, 43, bArr.length - 43, StandardCharsets.UTF_8)) ? "serif" : "sans-serif";
        int i9 = bArr[25] * 20;
        this.f2022t = i9;
        boolean z8 = (bArr[0] & 32) != 0;
        this.f2017b = z8;
        if (z8) {
            this.f2021f = AbstractC1527v.h(((bArr[11] & ForkServer.ERROR) | ((bArr[10] & ForkServer.ERROR) << 8)) / i9, 0.0f, 0.95f);
        } else {
            this.f2021f = 0.85f;
        }
    }

    public static void b(SpannableStringBuilder spannableStringBuilder, int i9, int i10, int i11, int i12, int i13) {
        if (i9 != i10) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i9 >>> 8) | ((i9 & 255) << 24)), i11, i12, i13 | 33);
        }
    }

    public static void c(SpannableStringBuilder spannableStringBuilder, int i9, int i10, int i11, int i12, int i13) {
        if (i9 != i10) {
            int i14 = i13 | 33;
            boolean z8 = (i9 & 1) != 0;
            boolean z9 = (i9 & 2) != 0;
            if (z8) {
                if (z9) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i11, i12, i14);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i11, i12, i14);
                }
            } else if (z9) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i11, i12, i14);
            }
            boolean z10 = (i9 & 4) != 0;
            if (z10) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i11, i12, i14);
            }
            if (z10 || z8 || z9) {
                return;
            }
            spannableStringBuilder.setSpan(new StyleSpan(0), i11, i12, i14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x1.l
    public final void C(byte[] bArr, int i9, int i10, k kVar, InterfaceC1511f interfaceC1511f) {
        String v9;
        int i11;
        int i12;
        int i13;
        int i14 = 1;
        C1521p c1521p = this.f2016a;
        c1521p.H(bArr, i9 + i10);
        c1521p.J(i9);
        int i15 = 2;
        int i16 = 0;
        AbstractC1506a.c(c1521p.a() >= 2);
        int D8 = c1521p.D();
        if (D8 == 0) {
            v9 = StringUtils.EMPTY;
        } else {
            int i17 = c1521p.f17718b;
            Charset F5 = c1521p.F();
            int i18 = D8 - (c1521p.f17718b - i17);
            if (F5 == null) {
                F5 = StandardCharsets.UTF_8;
            }
            v9 = c1521p.v(i18, F5);
        }
        if (v9.isEmpty()) {
            C1448I c1448i = AbstractC1451L.f17499b;
            interfaceC1511f.accept(new C1436a(-9223372036854775807L, -9223372036854775807L, i0.f17552e));
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(v9);
        c(spannableStringBuilder, this.f2018c, 0, 0, spannableStringBuilder.length(), 16711680);
        b(spannableStringBuilder, this.f2019d, -1, 0, spannableStringBuilder.length(), 16711680);
        int length = spannableStringBuilder.length();
        String str = this.f2020e;
        if (str != "sans-serif") {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float f9 = this.f2021f;
        while (c1521p.a() >= 8) {
            int i19 = c1521p.f17718b;
            int k2 = c1521p.k();
            int k8 = c1521p.k();
            if (k8 == 1937013100) {
                AbstractC1506a.c(c1521p.a() >= i15 ? i14 : i16);
                int D9 = c1521p.D();
                int i20 = i16;
                while (i20 < D9) {
                    AbstractC1506a.c(c1521p.a() >= 12 ? i14 : i16);
                    int D10 = c1521p.D();
                    int D11 = c1521p.D();
                    c1521p.K(i15);
                    int i21 = i20;
                    int x8 = c1521p.x();
                    c1521p.K(i14);
                    int k9 = c1521p.k();
                    int i22 = i14;
                    if (D11 > spannableStringBuilder.length()) {
                        StringBuilder k10 = e.k("Truncating styl end (", D11, ") to cueText.length() (");
                        k10.append(spannableStringBuilder.length());
                        k10.append(").");
                        AbstractC1506a.A("Tx3gParser", k10.toString());
                        D11 = spannableStringBuilder.length();
                    }
                    if (D10 >= D11) {
                        AbstractC1506a.A("Tx3gParser", AbstractC1330t.b("Ignoring styl with start (", D10, ") >= end (", D11, ")."));
                        i13 = i21;
                    } else {
                        i13 = i21;
                        int i23 = D11;
                        c(spannableStringBuilder, x8, this.f2018c, D10, i23, 0);
                        b(spannableStringBuilder, k9, this.f2019d, D10, i23, 0);
                    }
                    i20 = i13 + 1;
                    i14 = i22;
                    i15 = 2;
                    i16 = 0;
                }
                i11 = i14;
                i12 = i15;
            } else {
                i11 = i14;
                if (k8 == 1952608120 && this.f2017b) {
                    i12 = 2;
                    AbstractC1506a.c(c1521p.a() >= 2 ? i11 : 0);
                    f9 = AbstractC1527v.h(c1521p.D() / this.f2022t, 0.0f, 0.95f);
                } else {
                    i12 = 2;
                }
            }
            c1521p.J(i19 + k2);
            i15 = i12;
            i16 = 0;
            i14 = i11;
        }
        interfaceC1511f.accept(new C1436a(-9223372036854775807L, -9223372036854775807L, AbstractC1451L.H(new C1435b(spannableStringBuilder, null, null, null, f9, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f, 0))));
    }

    @Override // x1.l
    public final int y() {
        return 2;
    }
}
