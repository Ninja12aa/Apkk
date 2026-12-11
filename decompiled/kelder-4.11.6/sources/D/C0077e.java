package D;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: D.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0077e implements InterfaceC0072b0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f1079a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1080b;

    /* renamed from: c, reason: collision with root package name */
    public final List f1081c;

    /* renamed from: d, reason: collision with root package name */
    public final List f1082d;

    public C0077e(int i5, int i6, List list, List list2) {
        this.f1079a = i5;
        this.f1080b = i6;
        if (list == null) {
            throw new NullPointerException("Null audioProfiles");
        }
        this.f1081c = list;
        if (list2 == null) {
            throw new NullPointerException("Null videoProfiles");
        }
        this.f1082d = list2;
    }

    public static C0077e e(int i5, int i6, List list, List list2) {
        return new C0077e(i5, i6, Collections.unmodifiableList(new ArrayList(list)), Collections.unmodifiableList(new ArrayList(list2)));
    }

    @Override // D.InterfaceC0072b0
    public final int a() {
        return this.f1080b;
    }

    @Override // D.InterfaceC0072b0
    public final List b() {
        return this.f1081c;
    }

    @Override // D.InterfaceC0072b0
    public final List c() {
        return this.f1082d;
    }

    @Override // D.InterfaceC0072b0
    public final int d() {
        return this.f1079a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0077e) {
            C0077e c0077e = (C0077e) obj;
            if (this.f1079a == c0077e.f1079a && this.f1080b == c0077e.f1080b && this.f1081c.equals(c0077e.f1081c) && this.f1082d.equals(c0077e.f1082d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((this.f1079a ^ 1000003) * 1000003) ^ this.f1080b) * 1000003) ^ this.f1081c.hashCode()) * 1000003) ^ this.f1082d.hashCode();
    }

    public final String toString() {
        return "ImmutableEncoderProfilesProxy{defaultDurationSeconds=" + this.f1079a + ", recommendedFileFormat=" + this.f1080b + ", audioProfiles=" + this.f1081c + ", videoProfiles=" + this.f1082d + "}";
    }
}
