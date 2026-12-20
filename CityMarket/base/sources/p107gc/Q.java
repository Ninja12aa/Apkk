package p107gc;

import I8.AbstractC0635c;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Q implements E3, O1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long[] f27924o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f27925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f27927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f27928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f27929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f27930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f27931g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f27932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f27933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f27934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f27935k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f27936l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long[] f27937m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f27938n;

    public Q() {
        this.f27925a = new byte[8];
        this.f27937m = new long[80];
        this.f27926b = 0;
        b();
    }

    public Q(Q q10) {
        this.f27925a = new byte[8];
        this.f27937m = new long[80];
        g(q10);
    }

    public static long f(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    public static long h(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    public static long j(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    public static long k(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    @Override // p107gc.InterfaceC2821u1
    public void b() {
        this.f27927c = 0L;
        this.f27928d = 0L;
        int i10 = 0;
        this.f27926b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f27925a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f27938n = 0;
        while (true) {
            long[] jArr = this.f27937m;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    @Override // p107gc.InterfaceC2821u1
    public final void b(int i10, int i11, byte[] bArr) {
        while (this.f27926b != 0 && i11 > 0) {
            c(bArr[i10]);
            i10++;
            i11--;
        }
        while (true) {
            byte[] bArr2 = this.f27925a;
            if (i11 <= bArr2.length) {
                break;
            }
            i(i10, bArr);
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f27927c += (long) bArr2.length;
        }
        while (i11 > 0) {
            c(bArr[i10]);
            i10++;
            i11--;
        }
    }

    @Override // p107gc.InterfaceC2821u1
    public final void c(byte b10) {
        int i10 = this.f27926b;
        int i11 = i10 + 1;
        this.f27926b = i11;
        byte[] bArr = this.f27925a;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            i(0, bArr);
            this.f27926b = 0;
        }
        this.f27927c++;
    }

    @Override // p107gc.E3
    public final int e() {
        return 128;
    }

    public final void g(Q q10) {
        byte[] bArr = q10.f27925a;
        System.arraycopy(bArr, 0, this.f27925a, 0, bArr.length);
        this.f27926b = q10.f27926b;
        this.f27927c = q10.f27927c;
        this.f27928d = q10.f27928d;
        this.f27929e = q10.f27929e;
        this.f27930f = q10.f27930f;
        this.f27931g = q10.f27931g;
        this.f27932h = q10.f27932h;
        this.f27933i = q10.f27933i;
        this.f27934j = q10.f27934j;
        this.f27935k = q10.f27935k;
        this.f27936l = q10.f27936l;
        long[] jArr = q10.f27937m;
        System.arraycopy(jArr, 0, this.f27937m, 0, jArr.length);
        this.f27938n = q10.f27938n;
    }

    public final void i(int i10, byte[] bArr) {
        int i11 = this.f27938n;
        int iA = AbstractC0635c.a(i10, bArr);
        int iA2 = AbstractC0635c.a(i10 + 4, bArr);
        this.f27937m[i11] = (((long) iA2) & KeyboardMap.kValueMask) | ((((long) iA) & KeyboardMap.kValueMask) << 32);
        int i12 = this.f27938n + 1;
        this.f27938n = i12;
        if (i12 == 16) {
            m();
        }
    }

    public final void l() {
        long j10 = this.f27927c;
        if (j10 > 2305843009213693951L) {
            this.f27928d += j10 >>> 61;
            this.f27927c = j10 & 2305843009213693951L;
        }
        long j11 = this.f27927c << 3;
        long j12 = this.f27928d;
        byte b10 = -128;
        while (true) {
            c(b10);
            if (this.f27926b == 0) {
                break;
            } else {
                b10 = 0;
            }
        }
        if (this.f27938n > 14) {
            m();
        }
        long[] jArr = this.f27937m;
        jArr[14] = j12;
        jArr[15] = j11;
        m();
    }

    public final void m() {
        long[] jArr;
        long j10 = this.f27927c;
        if (j10 > 2305843009213693951L) {
            this.f27928d += j10 >>> 61;
            this.f27927c = j10 & 2305843009213693951L;
        }
        int i10 = 16;
        while (true) {
            jArr = this.f27937m;
            if (i10 > 79) {
                break;
            }
            long j11 = jArr[i10 - 2];
            long j12 = ((j11 >>> 6) ^ (((j11 << 45) | (j11 >>> 19)) ^ ((j11 << 3) | (j11 >>> 61)))) + jArr[i10 - 7];
            long j13 = jArr[i10 - 15];
            jArr[i10] = j12 + ((((j13 >>> 8) | (j13 << 56)) ^ ((j13 << 63) | (j13 >>> 1))) ^ (j13 >>> 7)) + jArr[i10 - 16];
            i10++;
        }
        long j14 = this.f27929e;
        long j15 = this.f27930f;
        long j16 = this.f27931g;
        long j17 = this.f27932h;
        long j18 = this.f27933i;
        long j19 = this.f27934j;
        long j20 = this.f27935k;
        long j21 = j19;
        long j22 = this.f27936l;
        int i11 = 0;
        int i12 = 0;
        long j23 = j16;
        long j24 = j18;
        long j25 = j15;
        long j26 = j17;
        long j27 = j14;
        while (i11 < 10) {
            long jK = k(j24) + f(j24, j21, j20);
            long[] jArr2 = f27924o;
            int i13 = i12 + 1;
            long j28 = jK + jArr2[i12] + jArr[i12] + j22;
            long j29 = j26 + j28;
            long j30 = j(j27) + h(j27, j25, j23) + j28;
            int i14 = i12 + 2;
            long jK2 = j20 + k(j29) + f(j29, j24, j21) + jArr2[i13] + jArr[i13];
            long j31 = j23 + jK2;
            long j32 = j(j30) + h(j30, j27, j25) + jK2;
            int i15 = i12 + 3;
            long jK3 = k(j31) + f(j31, j29, j24) + jArr2[i14] + jArr[i14] + j21;
            long j33 = j25 + jK3;
            long j34 = j(j32) + h(j32, j30, j27) + jK3;
            int i16 = i12 + 4;
            long jK4 = k(j33) + f(j33, j31, j29) + jArr2[i15] + jArr[i15] + j24;
            long j35 = j27 + jK4;
            long j36 = j(j34) + h(j34, j32, j30) + jK4;
            int i17 = i12 + 5;
            long jK5 = k(j35) + f(j35, j33, j31) + jArr2[i16] + jArr[i16] + j29;
            j22 = j30 + jK5;
            long j37 = j(j36) + h(j36, j34, j32) + jK5;
            int i18 = i12 + 6;
            long jK6 = k(j22) + f(j22, j35, j33) + jArr2[i17] + jArr[i17] + j31;
            j20 = j32 + jK6;
            j23 = j(j37) + h(j37, j36, j34) + jK6;
            int i19 = i12 + 7;
            long jK7 = k(j20) + f(j20, j22, j35) + jArr2[i18] + jArr[i18] + j33;
            j21 = j34 + jK7;
            j25 = j(j23) + h(j23, j37, j36) + jK7;
            i12 += 8;
            long jK8 = k(j21) + f(j21, j20, j22) + jArr2[i19] + jArr[i19] + j35;
            long j38 = j(j25) + h(j25, j23, j37) + jK8;
            i11++;
            j24 = j36 + jK8;
            j27 = j38;
            j26 = j37;
        }
        this.f27929e += j27;
        this.f27930f += j25;
        this.f27931g += j23;
        this.f27932h += j26;
        this.f27933i += j24;
        this.f27934j += j21;
        this.f27935k += j20;
        this.f27936l += j22;
        this.f27938n = 0;
        for (int i20 = 0; i20 < 16; i20++) {
            jArr[i20] = 0;
        }
    }
}
