package i2;

import com.google.android.gms.internal.firebase_messaging.zzs;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class m implements zzs {

    /* renamed from: a, reason: collision with root package name */
    private final int f11996a;

    /* renamed from: b, reason: collision with root package name */
    private final p f11997b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(int i6, p pVar) {
        this.f11996a = i6;
        this.f11997b = pVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return zzs.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        if (this.f11996a == zzsVar.zza() && this.f11997b.equals(zzsVar.zzb())) {
            return true;
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f11996a ^ 14552422) + (this.f11997b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f11996a + "intEncoding=" + this.f11997b + ')';
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzs
    public final int zza() {
        return this.f11996a;
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzs
    public final p zzb() {
        return this.f11997b;
    }
}
