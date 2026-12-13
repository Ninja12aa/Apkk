package R0;

import java.util.ArrayList;
import v0.C1372o;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f5662a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5663b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5664c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5665d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5666e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5667f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5668g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5669h;

    /* renamed from: i, reason: collision with root package name */
    public final String f5670i;

    /* renamed from: j, reason: collision with root package name */
    public final C1372o[] f5671j;

    /* renamed from: k, reason: collision with root package name */
    public final int f5672k;
    public final String l;
    public final String m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f5673n;

    /* renamed from: o, reason: collision with root package name */
    public final long[] f5674o;

    /* renamed from: p, reason: collision with root package name */
    public final long f5675p;

    public b(String str, String str2, int i9, String str3, long j9, String str4, int i10, int i11, int i12, int i13, String str5, C1372o[] c1372oArr, ArrayList arrayList, long[] jArr, long j10) {
        this.l = str;
        this.m = str2;
        this.f5662a = i9;
        this.f5663b = str3;
        this.f5664c = j9;
        this.f5665d = str4;
        this.f5666e = i10;
        this.f5667f = i11;
        this.f5668g = i12;
        this.f5669h = i13;
        this.f5670i = str5;
        this.f5671j = c1372oArr;
        this.f5673n = arrayList;
        this.f5674o = jArr;
        this.f5675p = j10;
        this.f5672k = arrayList.size();
    }

    public final b a(C1372o[] c1372oArr) {
        long[] jArr = this.f5674o;
        return new b(this.l, this.m, this.f5662a, this.f5663b, this.f5664c, this.f5665d, this.f5666e, this.f5667f, this.f5668g, this.f5669h, this.f5670i, c1372oArr, this.f5673n, jArr, this.f5675p);
    }

    public final long b(int i9) {
        if (i9 == this.f5672k - 1) {
            return this.f5675p;
        }
        long[] jArr = this.f5674o;
        return jArr[i9 + 1] - jArr[i9];
    }
}
