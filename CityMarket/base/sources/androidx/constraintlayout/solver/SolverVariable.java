package androidx.constraintlayout.solver;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f14017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f14018b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f14022f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14023g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f14024h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f14025i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Type f14026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b[] f14027k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14028l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14029m;

    public enum Type {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(Type type, String str) {
        this.f14019c = -1;
        this.f14020d = -1;
        this.f14021e = 0;
        this.f14023g = false;
        this.f14024h = new float[9];
        this.f14025i = new float[9];
        this.f14027k = new b[16];
        this.f14028l = 0;
        this.f14029m = 0;
        this.f14026j = type;
    }

    public SolverVariable(String str, Type type) {
        this.f14019c = -1;
        this.f14020d = -1;
        this.f14021e = 0;
        this.f14023g = false;
        this.f14024h = new float[9];
        this.f14025i = new float[9];
        this.f14027k = new b[16];
        this.f14028l = 0;
        this.f14029m = 0;
        this.f14018b = str;
        this.f14026j = type;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.f14028l;
            if (i10 >= i11) {
                b[] bVarArr = this.f14027k;
                if (i11 >= bVarArr.length) {
                    this.f14027k = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f14027k;
                int i12 = this.f14028l;
                bVarArr2[i12] = bVar;
                this.f14028l = i12 + 1;
                return;
            }
            if (this.f14027k[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final void b(b bVar) {
        int i10 = this.f14028l;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f14027k[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f14027k;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.f14028l--;
                return;
            }
            i11++;
        }
    }

    public final void c() {
        this.f14018b = null;
        this.f14026j = Type.UNKNOWN;
        this.f14021e = 0;
        this.f14019c = -1;
        this.f14020d = -1;
        this.f14022f = 0.0f;
        this.f14023g = false;
        int i10 = this.f14028l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f14027k[i11] = null;
        }
        this.f14028l = 0;
        this.f14029m = 0;
        this.f14017a = false;
        Arrays.fill(this.f14025i, 0.0f);
    }

    public final void d(b bVar) {
        int i10 = this.f14028l;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f14027k[i11].h(bVar, false);
        }
        this.f14028l = 0;
    }

    public final String toString() {
        if (this.f14018b != null) {
            return "" + this.f14018b;
        }
        return "" + this.f14019c;
    }
}
