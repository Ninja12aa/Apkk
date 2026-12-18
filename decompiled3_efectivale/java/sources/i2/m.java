package i2;

import com.google.android.gms.internal.firebase_messaging.zzs;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
final class m implements zzs {

    /* renamed from: a, reason: collision with root package name */
    private final int f11993a;

    /* renamed from: b, reason: collision with root package name */
    private final p f11994b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(int i6, p pVar) {
        this.f11993a = i6;
        this.f11994b = pVar;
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
        if (this.f11993a == zzsVar.zza() && this.f11994b.equals(zzsVar.zzb())) {
            return true;
        }
        return false;
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f11993a ^ 14552422) + (this.f11994b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f11993a + "intEncoding=" + this.f11994b + ')';
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzs
    public final int zza() {
        return this.f11993a;
    }

    @Override // com.google.android.gms.internal.firebase_messaging.zzs
    public final p zzb() {
        return this.f11994b;
    }
}
