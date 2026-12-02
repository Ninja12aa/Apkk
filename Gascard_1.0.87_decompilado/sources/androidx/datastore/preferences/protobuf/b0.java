package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0678a f5880a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5881b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f5882c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5883d;

    public b0(B b6, String str, Object[] objArr) {
        this.f5880a = b6;
        this.f5881b = str;
        this.f5882c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f5883d = charAt;
            return;
        }
        int i6 = charAt & 8191;
        int i7 = 13;
        int i8 = 1;
        while (true) {
            int i9 = i8 + 1;
            char charAt2 = str.charAt(i8);
            if (charAt2 >= 55296) {
                i6 |= (charAt2 & 8191) << i7;
                i7 += 13;
                i8 = i9;
            } else {
                this.f5883d = i6 | (charAt2 << i7);
                return;
            }
        }
    }

    public final Y a() {
        int i6 = this.f5883d;
        if ((i6 & 1) != 0) {
            return Y.PROTO2;
        }
        if ((i6 & 4) == 4) {
            return Y.EDITIONS;
        }
        return Y.PROTO3;
    }
}
