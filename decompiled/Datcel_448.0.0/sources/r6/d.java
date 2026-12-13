package r6;

import java.io.Serializable;
import java.util.Comparator;

/* loaded from: classes.dex */
public final class d implements Serializable, Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15746a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15747b;

    public /* synthetic */ d(float f9, int i9) {
        this.f15746a = i9;
        this.f15747b = f9;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f15746a) {
            case 0:
                c cVar = (c) obj;
                c cVar2 = (c) obj2;
                int compare = Integer.compare(cVar2.f15745d, cVar.f15745d);
                if (compare != 0) {
                    return compare;
                }
                float f9 = cVar.f15744c;
                float f10 = this.f15747b;
                return Float.compare(Math.abs(f9 - f10), Math.abs(cVar2.f15744c - f10));
            default:
                float f11 = ((c) obj2).f15744c;
                float f12 = this.f15747b;
                return Float.compare(Math.abs(f11 - f12), Math.abs(((c) obj).f15744c - f12));
        }
    }
}
