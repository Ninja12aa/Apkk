package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1008y7 {

    /* renamed from: a, reason: collision with root package name */
    public final C0799c6 f7682a;

    /* renamed from: b, reason: collision with root package name */
    public final C0783b0 f7683b;

    public C1008y7(C0799c6 c0799c6, C0783b0 c0783b0) {
        this.f7682a = c0799c6;
        if (c0783b0 == null) {
            throw new NullPointerException("Null extensionRegistryLite");
        }
        this.f7683b = c0783b0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1008y7)) {
            return false;
        }
        C1008y7 c1008y7 = (C1008y7) obj;
        return this.f7682a.equals(c1008y7.f7682a) && this.f7683b.equals(c1008y7.f7683b);
    }

    public final int hashCode() {
        return ((this.f7682a.hashCode() ^ 1000003) * 1000003) ^ this.f7683b.hashCode();
    }

    public final String toString() {
        String abstractC0863j0 = this.f7682a.toString();
        int length = abstractC0863j0.length();
        String obj = this.f7683b.toString();
        StringBuilder sb = new StringBuilder(length + 53 + obj.length() + 1);
        sb.append("ProtoSerializer{defaultValue=");
        sb.append(abstractC0863j0);
        sb.append(", extensionRegistryLite=");
        sb.append(obj);
        sb.append("}");
        return sb.toString();
    }
}
