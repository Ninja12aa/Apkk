package K4;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ByteQuadsCanonicalizer.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4174d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4175e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4176f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String[] f4177g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4178h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4179i;

    /* JADX INFO: renamed from: K4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ByteQuadsCanonicalizer.java */
    public static final class C0052a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f4181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4182c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f4183d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String[] f4184e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4185f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f4186g;

        public C0052a(int i10, int i11, int i12, int[] iArr, String[] strArr, int i13, int i14) {
            this.f4180a = i10;
            this.f4181b = i11;
            this.f4182c = i12;
            this.f4183d = iArr;
            this.f4184e = strArr;
            this.f4185f = i13;
            this.f4186g = i14;
        }

        public C0052a(a aVar) {
            this.f4180a = aVar.f4172b;
            this.f4181b = aVar.f4176f;
            this.f4182c = aVar.f4175e;
            this.f4183d = aVar.f4171a;
            this.f4184e = aVar.f4177g;
            this.f4185f = aVar.f4178h;
            this.f4186g = aVar.f4179i;
        }
    }

    private a(int i10, boolean z10, int i11, boolean z11) {
        int i12;
        int i13 = 16;
        if (i10 < 16) {
            i12 = i13;
        } else if (((i10 - 1) & i10) != 0) {
            while (i13 < i10) {
                i13 += i13;
            }
            i12 = i13;
        } else {
            i12 = i10;
        }
        int i14 = i12 << 3;
        int i15 = i12 >> 2;
        new AtomicReference(new C0052a(i12, 0, i15 < 64 ? 4 : i15 <= 256 ? 5 : i15 <= 1024 ? 6 : 7, new int[i14], new String[i12 << 1], i14 - i12, i14));
    }

    private a(a aVar, boolean z10, int i10, boolean z11, C0052a c0052a) {
        this.f4176f = c0052a.f4181b;
        int i11 = c0052a.f4180a;
        this.f4172b = i11;
        int i12 = i11 << 2;
        this.f4173c = i12;
        this.f4174d = i12 + (i12 >> 1);
        this.f4175e = c0052a.f4182c;
        this.f4171a = c0052a.f4183d;
        this.f4177g = c0052a.f4184e;
        this.f4178h = c0052a.f4185f;
        this.f4179i = c0052a.f4186g;
    }

    public static void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        new a(64, true, (((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1, true);
    }

    public final String toString() {
        int[] iArr;
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 3;
        while (true) {
            iArr = this.f4171a;
            i10 = this.f4173c;
            if (i14 >= i10) {
                break;
            }
            if (iArr[i14] != 0) {
                i13++;
            }
            i14 += 4;
        }
        int i15 = i10 + 3;
        int i16 = 0;
        while (true) {
            i11 = this.f4174d;
            if (i15 >= i11) {
                break;
            }
            if (iArr[i15] != 0) {
                i16++;
            }
            i15 += 4;
        }
        int i17 = i11 + 3;
        int i18 = this.f4172b;
        int i19 = i17 + i18;
        int i20 = 0;
        while (i17 < i19) {
            if (iArr[i17] != 0) {
                i20++;
            }
            i17 += 4;
        }
        int i21 = (this.f4178h - ((i18 << 3) - i18)) >> 2;
        int i22 = i18 << 3;
        for (int i23 = 3; i23 < i22; i23 += 4) {
            if (iArr[i23] != 0) {
                i12++;
            }
        }
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", a.class.getName(), Integer.valueOf(this.f4176f), Integer.valueOf(i18), Integer.valueOf(i13), Integer.valueOf(i16), Integer.valueOf(i20), Integer.valueOf(i21), Integer.valueOf(i13 + i16 + i20 + i21), Integer.valueOf(i12));
    }
}
