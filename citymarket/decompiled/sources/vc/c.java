package vc;

import com.google.common.primitives.UnsignedBytes;

/* loaded from: classes3.dex */
public abstract class c implements uc.a {

    /* renamed from: o, reason: collision with root package name */
    static final long[] f35253o = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* renamed from: c, reason: collision with root package name */
    private long f35256c;

    /* renamed from: d, reason: collision with root package name */
    private long f35257d;

    /* renamed from: e, reason: collision with root package name */
    protected long f35258e;

    /* renamed from: f, reason: collision with root package name */
    protected long f35259f;

    /* renamed from: g, reason: collision with root package name */
    protected long f35260g;

    /* renamed from: h, reason: collision with root package name */
    protected long f35261h;

    /* renamed from: i, reason: collision with root package name */
    protected long f35262i;

    /* renamed from: j, reason: collision with root package name */
    protected long f35263j;

    /* renamed from: k, reason: collision with root package name */
    protected long f35264k;

    /* renamed from: l, reason: collision with root package name */
    protected long f35265l;

    /* renamed from: n, reason: collision with root package name */
    private int f35267n;

    /* renamed from: a, reason: collision with root package name */
    private byte[] f35254a = new byte[8];

    /* renamed from: m, reason: collision with root package name */
    private long[] f35266m = new long[80];

    /* renamed from: b, reason: collision with root package name */
    private int f35255b = 0;

    protected c() {
        q();
    }

    private long f(long j10, long j11, long j12) {
        return ((~j10) & j12) ^ (j11 & j10);
    }

    private long g(long j10, long j11, long j12) {
        return ((j10 & j12) ^ (j10 & j11)) ^ (j11 & j12);
    }

    private long h(long j10) {
        return (j10 >>> 7) ^ (((j10 << 63) | (j10 >>> 1)) ^ ((j10 << 56) | (j10 >>> 8)));
    }

    private long i(long j10) {
        return (j10 >>> 6) ^ (((j10 << 45) | (j10 >>> 19)) ^ ((j10 << 3) | (j10 >>> 61)));
    }

    private long j(long j10) {
        return ((j10 >>> 39) | (j10 << 25)) ^ (((j10 << 36) | (j10 >>> 28)) ^ ((j10 << 30) | (j10 >>> 34)));
    }

    private long k(long j10) {
        return ((j10 >>> 41) | (j10 << 23)) ^ (((j10 << 50) | (j10 >>> 14)) ^ ((j10 << 46) | (j10 >>> 18)));
    }

    private void l() {
        long j10 = this.f35256c;
        if (j10 > 2305843009213693951L) {
            this.f35257d += j10 >>> 61;
            this.f35256c = j10 & 2305843009213693951L;
        }
    }

    @Override // uc.a
    public void b(byte b10) {
        byte[] bArr = this.f35254a;
        int i10 = this.f35255b;
        int i11 = i10 + 1;
        this.f35255b = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            p(bArr, 0);
            this.f35255b = 0;
        }
        this.f35256c++;
    }

    public void m() {
        l();
        long j10 = this.f35256c << 3;
        long j11 = this.f35257d;
        byte b10 = UnsignedBytes.MAX_POWER_OF_TWO;
        while (true) {
            b(b10);
            if (this.f35255b == 0) {
                o(j10, j11);
                n();
                return;
            }
            b10 = 0;
        }
    }

    protected void n() {
        l();
        for (int i10 = 16; i10 <= 79; i10++) {
            long[] jArr = this.f35266m;
            long i11 = i(jArr[i10 - 2]);
            long[] jArr2 = this.f35266m;
            jArr[i10] = i11 + jArr2[i10 - 7] + h(jArr2[i10 - 15]) + this.f35266m[i10 - 16];
        }
        long j10 = this.f35258e;
        long j11 = this.f35259f;
        long j12 = this.f35260g;
        long j13 = this.f35261h;
        long j14 = this.f35262i;
        long j15 = this.f35263j;
        long j16 = this.f35264k;
        long j17 = j15;
        long j18 = j13;
        int i12 = 0;
        long j19 = j11;
        long j20 = j12;
        long j21 = j14;
        int i13 = 0;
        long j22 = this.f35265l;
        long j23 = j10;
        long j24 = j16;
        while (i13 < 10) {
            long j25 = j21;
            long k10 = k(j21) + f(j21, j17, j24);
            long[] jArr3 = f35253o;
            int i14 = i12 + 1;
            long j26 = j22 + k10 + jArr3[i12] + this.f35266m[i12];
            long j27 = j18 + j26;
            long j28 = j26 + j(j23) + g(j23, j19, j20);
            int i15 = i12 + 2;
            long k11 = j24 + k(j27) + f(j27, j25, j17) + jArr3[i14] + this.f35266m[i14];
            long j29 = j20 + k11;
            long j30 = k11 + j(j28) + g(j28, j23, j19);
            int i16 = i12 + 3;
            long k12 = j17 + k(j29) + f(j29, j27, j25) + jArr3[i15] + this.f35266m[i15];
            long j31 = j19 + k12;
            long j32 = k12 + j(j30) + g(j30, j28, j23);
            int i17 = i12 + 4;
            long k13 = j25 + k(j31) + f(j31, j29, j27) + jArr3[i16] + this.f35266m[i16];
            long j33 = j23 + k13;
            long j34 = k13 + j(j32) + g(j32, j30, j28);
            int i18 = i12 + 5;
            long k14 = j27 + k(j33) + f(j33, j31, j29) + jArr3[i17] + this.f35266m[i17];
            long j35 = j28 + k14;
            long j36 = k14 + j(j34) + g(j34, j32, j30);
            int i19 = i12 + 6;
            long k15 = j29 + k(j35) + f(j35, j33, j31) + jArr3[i18] + this.f35266m[i18];
            long j37 = j30 + k15;
            long j38 = k15 + j(j36) + g(j36, j34, j32);
            j24 = j37;
            int i20 = i12 + 7;
            long k16 = j31 + k(j37) + f(j37, j35, j33) + jArr3[i19] + this.f35266m[i19];
            long j39 = j32 + k16;
            j17 = j39;
            j19 = k16 + j(j38) + g(j38, j36, j34);
            i12 += 8;
            long k17 = j33 + k(j39) + f(j39, j24, j35) + jArr3[i20] + this.f35266m[i20];
            long j40 = k17 + j(j19) + g(j19, j38, j36);
            i13++;
            j21 = j34 + k17;
            j20 = j38;
            j22 = j35;
            j18 = j36;
            j23 = j40;
        }
        this.f35258e += j23;
        this.f35259f += j19;
        this.f35260g += j20;
        this.f35261h += j18;
        this.f35262i += j21;
        this.f35263j += j17;
        this.f35264k += j24;
        this.f35265l += j22;
        this.f35267n = 0;
        for (int i21 = 0; i21 < 16; i21++) {
            this.f35266m[i21] = 0;
        }
    }

    protected void o(long j10, long j11) {
        if (this.f35267n > 14) {
            n();
        }
        long[] jArr = this.f35266m;
        jArr[14] = j11;
        jArr[15] = j10;
    }

    protected void p(byte[] bArr, int i10) {
        this.f35266m[this.f35267n] = xd.e.b(bArr, i10);
        int i11 = this.f35267n + 1;
        this.f35267n = i11;
        if (i11 == 16) {
            n();
        }
    }

    public void q() {
        this.f35256c = 0L;
        this.f35257d = 0L;
        int i10 = 0;
        this.f35255b = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f35254a;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = 0;
            i11++;
        }
        this.f35267n = 0;
        while (true) {
            long[] jArr = this.f35266m;
            if (i10 == jArr.length) {
                return;
            }
            jArr[i10] = 0;
            i10++;
        }
    }

    @Override // uc.a
    public void update(byte[] bArr, int i10, int i11) {
        while (this.f35255b != 0 && i11 > 0) {
            b(bArr[i10]);
            i10++;
            i11--;
        }
        while (i11 > this.f35254a.length) {
            p(bArr, i10);
            byte[] bArr2 = this.f35254a;
            i10 += bArr2.length;
            i11 -= bArr2.length;
            this.f35256c += bArr2.length;
        }
        while (i11 > 0) {
            b(bArr[i10]);
            i10++;
            i11--;
        }
    }
}
