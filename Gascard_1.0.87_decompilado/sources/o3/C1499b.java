package o3;

import e3.g;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1499b {

    /* renamed from: a, reason: collision with root package name */
    public final g f12190a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12191b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12192c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12193d;

    public C1499b(g gVar, int i6, String str, String str2) {
        this.f12190a = gVar;
        this.f12191b = i6;
        this.f12192c = str;
        this.f12193d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1499b)) {
            return false;
        }
        C1499b c1499b = (C1499b) obj;
        if (this.f12190a != c1499b.f12190a || this.f12191b != c1499b.f12191b || !this.f12192c.equals(c1499b.f12192c) || !this.f12193d.equals(c1499b.f12193d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f12190a, Integer.valueOf(this.f12191b), this.f12192c, this.f12193d);
    }

    public final String toString() {
        return "(status=" + this.f12190a + ", keyId=" + this.f12191b + ", keyType='" + this.f12192c + "', keyPrefix='" + this.f12193d + "')";
    }
}
