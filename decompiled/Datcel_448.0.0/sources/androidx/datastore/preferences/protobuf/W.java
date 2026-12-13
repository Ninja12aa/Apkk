package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public final class W {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0387x f8915a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8916b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f8917c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8918d;

    public W(AbstractC0387x abstractC0387x, String str, Object[] objArr) {
        this.f8915a = abstractC0387x;
        this.f8916b = str;
        this.f8917c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f8918d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 1;
        int i11 = 13;
        while (true) {
            int i12 = i10 + 1;
            char charAt2 = str.charAt(i10);
            if (charAt2 < 55296) {
                this.f8918d = i9 | (charAt2 << i11);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i11;
                i11 += 13;
                i10 = i12;
            }
        }
    }

    public final int a() {
        int i9 = this.f8918d;
        if ((i9 & 1) != 0) {
            return 1;
        }
        return (i9 & 4) == 4 ? 3 : 2;
    }
}
