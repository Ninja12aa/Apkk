package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: StructuralMessageInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ProtoSyntax f14763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14764b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f14765c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C1458u[] f14766d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f14767e;

    public j0(ProtoSyntax protoSyntax, boolean z10, int[] iArr, C1458u[] c1458uArr, Object obj) {
        this.f14763a = protoSyntax;
        this.f14764b = z10;
        this.f14765c = iArr;
        this.f14766d = c1458uArr;
        C1463z.a(obj, "defaultInstance");
        this.f14767e = (Q) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final boolean a() {
        return this.f14764b;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final Q b() {
        return this.f14767e;
    }

    @Override // androidx.datastore.preferences.protobuf.O
    public final ProtoSyntax c() {
        return this.f14763a;
    }
}
