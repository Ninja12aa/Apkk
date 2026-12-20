package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: RawMessageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Q f21267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f21269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21270d;

    public d0(Q q10, String str, Object[] objArr) {
        this.f21267a = q10;
        this.f21268b = str;
        this.f21269c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f21270d = cCharAt;
            return;
        }
        int i10 = cCharAt & 8191;
        int i11 = 13;
        int i12 = 1;
        while (true) {
            int i13 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f21270d = i10 | (cCharAt2 << i11);
                return;
            } else {
                i10 |= (cCharAt2 & 8191) << i11;
                i11 += 13;
                i12 = i13;
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final boolean a() {
        return (this.f21270d & 2) == 2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final Q b() {
        return this.f21267a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final ProtoSyntax c() {
        int i10 = this.f21270d;
        if ((i10 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i10 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }

    public final Object[] d() {
        return this.f21269c;
    }

    public final String e() {
        return this.f21268b;
    }
}
