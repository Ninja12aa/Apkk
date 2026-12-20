package q1;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class c extends n {
    public c(List list) {
        super(e(list));
    }

    private static x1.a d(x1.a aVar) {
        r1.d dVar = (r1.d) aVar.f35842b;
        r1.d dVar2 = (r1.d) aVar.f35843c;
        if (dVar == null || dVar2 == null || dVar.d().length == dVar2.d().length) {
            return aVar;
        }
        float[] f10 = f(dVar.d(), dVar2.d());
        return aVar.b(dVar.a(f10), dVar2.a(f10));
    }

    private static List e(List list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            list.set(i10, d((x1.a) list.get(i10)));
        }
        return list;
    }

    static float[] f(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f10 = Float.NaN;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            float f11 = fArr3[i11];
            if (f11 != f10) {
                fArr3[i10] = f11;
                i10++;
                f10 = fArr3[i11];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i10);
    }

    @Override // q1.m
    public n1.a a() {
        return new n1.e(this.f32862a);
    }

    @Override // q1.n, q1.m
    public /* bridge */ /* synthetic */ List b() {
        return super.b();
    }

    @Override // q1.n, q1.m
    public /* bridge */ /* synthetic */ boolean c() {
        return super.c();
    }

    @Override // q1.n
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
