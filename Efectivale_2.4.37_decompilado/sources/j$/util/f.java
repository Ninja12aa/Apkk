package j$.util;

import java.io.Serializable;
import java.util.function.Function;

/* loaded from: classes2.dex */
public final /* synthetic */ class f implements java.util.Comparator, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12457a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.Comparator f12458b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12459c;

    public /* synthetic */ f(java.util.Comparator comparator, Object obj, int i6) {
        this.f12457a = i6;
        this.f12458b = comparator;
        this.f12459c = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12457a) {
            case 0:
                java.util.Comparator comparator = this.f12458b;
                java.util.Comparator comparator2 = (java.util.Comparator) this.f12459c;
                int compare = comparator.compare(obj, obj2);
                return compare != 0 ? compare : comparator2.compare(obj, obj2);
            default:
                java.util.Comparator comparator3 = this.f12458b;
                Function function = (Function) this.f12459c;
                return comparator3.compare(function.apply(obj), function.apply(obj2));
        }
    }
}
