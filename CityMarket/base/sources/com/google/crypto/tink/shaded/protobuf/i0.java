package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: compiled from: StructuralMessageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtoSyntax f21313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f21314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2427u[] f21316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f21317e;

    public i0(ProtoSyntax protoSyntax, boolean z10, int[] iArr, C2427u[] c2427uArr, Object obj) {
        this.f21313a = protoSyntax;
        this.f21314b = z10;
        this.f21315c = iArr;
        this.f21316d = c2427uArr;
        C2432z.a(obj, "defaultInstance");
        this.f21317e = (Q) obj;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final boolean a() {
        return this.f21314b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final Q b() {
        return this.f21317e;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public final ProtoSyntax c() {
        return this.f21313a;
    }
}
