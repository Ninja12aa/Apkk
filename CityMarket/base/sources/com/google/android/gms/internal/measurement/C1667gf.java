package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.gf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1667gf extends AbstractC1684hf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1806p2 f18031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final A1 f18032b;

    public C1667gf(InterfaceC1806p2 interfaceC1806p2, A1 a10) {
        this.f18031a = interfaceC1806p2;
        if (a10 == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.f18032b = a10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1684hf
    public final InterfaceC1806p2 a() {
        return this.f18031a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1684hf
    public final A1 b() {
        return this.f18032b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1684hf) {
            AbstractC1684hf abstractC1684hf = (AbstractC1684hf) obj;
            if (this.f18031a.equals(abstractC1684hf.a()) && this.f18032b.equals(abstractC1684hf.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f18031a.hashCode() ^ 1000003) * 1000003) ^ this.f18032b.hashCode();
    }

    public final String toString() {
        String string = this.f18031a.toString();
        int length = string.length();
        String string2 = this.f18032b.toString();
        StringBuilder sb2 = new StringBuilder(length + 53 + string2.length() + 1);
        Dc.a.q(sb2, "ProtoSerializer{defaultValue=", string, ", extensionRegistryLite=", string2);
        sb2.append('}');
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1684hf, com.google.android.gms.internal.measurement.InterfaceC1987ze
    public final /* synthetic */ Object zza() {
        return this.f18031a;
    }
}
