package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f14705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f14707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f14708d;

    public e0(Q q10, String str, Object[] objArr) {
        this.f14705a = q10;
        this.f14706b = str;
        this.f14707c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f14708d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f14708d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean a() {
        return (this.f14708d & 2) == 2;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Q b() {
        return this.f14705a;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final ProtoSyntax c() {
        int i10 = this.f14708d;
        if ((i10 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i10 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    public final Object[] d() {
        return this.f14707c;
    }

    public final String e() {
        return this.f14706b;
    }
}
