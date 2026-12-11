package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0641y f5697a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5698b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f5699c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5700d;

    public X(AbstractC0641y abstractC0641y, String str, Object[] objArr) {
        this.f5697a = abstractC0641y;
        this.f5698b = str;
        this.f5699c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f5700d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 1;
        int i7 = 13;
        while (true) {
            int i8 = i6 + 1;
            char charAt2 = str.charAt(i6);
            if (charAt2 < 55296) {
                this.f5700d = i5 | (charAt2 << i7);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i6 = i8;
            }
        }
    }

    public final int a() {
        int i5 = this.f5700d;
        if ((i5 & 1) != 0) {
            return 1;
        }
        return (i5 & 4) == 4 ? 3 : 2;
    }
}
