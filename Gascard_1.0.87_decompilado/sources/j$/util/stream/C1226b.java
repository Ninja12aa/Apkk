package j$.util.stream;

import java.util.function.IntFunction;

/* renamed from: j$.util.stream.b, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C1226b implements IntFunction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11112a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i6) {
        switch (this.f11112a) {
            case 0:
                return new Object[i6];
            case 1:
                return new Double[i6];
            case 2:
                return new Object[i6];
            case 3:
                return new Integer[i6];
            case 4:
                return Integer.valueOf(i6);
            case 5:
                return new Long[i6];
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                return new Object[i6];
            case u0.j.DOUBLE_FIELD_NUMBER /* 7 */:
                return new Object[i6];
            case 8:
                return new Integer[i6];
            case 9:
                return new Long[i6];
            case 10:
                return new Double[i6];
            case 11:
                return new Integer[i6];
            case 12:
                return new Integer[i6];
            case 13:
                return new Long[i6];
            case 14:
                return new Long[i6];
            case 15:
                return new Double[i6];
            default:
                return new Double[i6];
        }
    }
}
