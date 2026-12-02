package io.flutter.plugins.googlesignin;

import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public String f8342a;

    /* renamed from: b, reason: collision with root package name */
    public String f8343b;

    /* renamed from: c, reason: collision with root package name */
    public String f8344c;

    /* renamed from: d, reason: collision with root package name */
    public String f8345d;

    /* renamed from: e, reason: collision with root package name */
    public String f8346e;

    /* renamed from: f, reason: collision with root package name */
    public String f8347f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (Objects.equals(this.f8342a, iVar.f8342a) && this.f8343b.equals(iVar.f8343b) && this.f8344c.equals(iVar.f8344c) && Objects.equals(this.f8345d, iVar.f8345d) && Objects.equals(this.f8346e, iVar.f8346e) && Objects.equals(this.f8347f, iVar.f8347f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8342a, this.f8343b, this.f8344c, this.f8345d, this.f8346e, this.f8347f);
    }
}
