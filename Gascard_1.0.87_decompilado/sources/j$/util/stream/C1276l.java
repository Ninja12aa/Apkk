package j$.util.stream;

import j$.util.C1203a;
import j$.util.C1204b;
import j$.util.C1205c;
import java.util.LinkedHashSet;
import java.util.function.Supplier;

/* renamed from: j$.util.stream.l, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1276l implements Supplier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11212a;

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f11212a) {
            case 0:
                return new C1203a();
            case 1:
                return new C1204b();
            case 2:
                return new C1205c();
            case 3:
                return new LinkedHashSet();
            case 4:
                return new double[4];
            case 5:
                return new double[3];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new Object();
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new Object();
            case 8:
                return new Object();
            case 9:
                return new Object();
            case 10:
                return new long[2];
            default:
                return new long[2];
        }
    }
}
