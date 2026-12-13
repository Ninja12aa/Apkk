package W0;

import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: g, reason: collision with root package name */
    public static final F0.a f7234g = new F0.a(17);

    /* renamed from: h, reason: collision with root package name */
    public static final F0.a f7235h = new F0.a(18);

    /* renamed from: d, reason: collision with root package name */
    public int f7239d;

    /* renamed from: e, reason: collision with root package name */
    public int f7240e;

    /* renamed from: f, reason: collision with root package name */
    public int f7241f;

    /* renamed from: b, reason: collision with root package name */
    public final r[] f7237b = new r[5];

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7236a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public int f7238c = -1;

    public final void a(float f9, int i9) {
        r rVar;
        int i10 = this.f7238c;
        ArrayList arrayList = this.f7236a;
        if (i10 != 1) {
            Collections.sort(arrayList, f7234g);
            this.f7238c = 1;
        }
        int i11 = this.f7241f;
        r[] rVarArr = this.f7237b;
        if (i11 > 0) {
            int i12 = i11 - 1;
            this.f7241f = i12;
            rVar = rVarArr[i12];
        } else {
            rVar = new r();
        }
        int i13 = this.f7239d;
        this.f7239d = i13 + 1;
        rVar.f7231a = i13;
        rVar.f7232b = i9;
        rVar.f7233c = f9;
        arrayList.add(rVar);
        this.f7240e += i9;
        while (true) {
            int i14 = this.f7240e;
            if (i14 <= 2000) {
                return;
            }
            int i15 = i14 - 2000;
            r rVar2 = (r) arrayList.get(0);
            int i16 = rVar2.f7232b;
            if (i16 <= i15) {
                this.f7240e -= i16;
                arrayList.remove(0);
                int i17 = this.f7241f;
                if (i17 < 5) {
                    this.f7241f = i17 + 1;
                    rVarArr[i17] = rVar2;
                }
            } else {
                rVar2.f7232b = i16 - i15;
                this.f7240e -= i15;
            }
        }
    }

    public final float b() {
        int i9 = this.f7238c;
        ArrayList arrayList = this.f7236a;
        if (i9 != 0) {
            Collections.sort(arrayList, f7235h);
            this.f7238c = 0;
        }
        float f9 = 0.5f * this.f7240e;
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            r rVar = (r) arrayList.get(i11);
            i10 += rVar.f7232b;
            if (i10 >= f9) {
                return rVar.f7233c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((r) arrayList.get(arrayList.size() - 1)).f7233c;
    }
}
