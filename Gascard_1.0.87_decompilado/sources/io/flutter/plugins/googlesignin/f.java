package io.flutter.plugins.googlesignin;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public List f8334a;

    /* renamed from: b, reason: collision with root package name */
    public h f8335b;

    /* renamed from: c, reason: collision with root package name */
    public String f8336c;

    /* renamed from: d, reason: collision with root package name */
    public String f8337d;

    /* renamed from: e, reason: collision with root package name */
    public String f8338e;

    /* renamed from: f, reason: collision with root package name */
    public Boolean f8339f;

    /* renamed from: g, reason: collision with root package name */
    public String f8340g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (this.f8334a.equals(fVar.f8334a) && this.f8335b.equals(fVar.f8335b) && Objects.equals(this.f8336c, fVar.f8336c) && Objects.equals(this.f8337d, fVar.f8337d) && Objects.equals(this.f8338e, fVar.f8338e) && this.f8339f.equals(fVar.f8339f) && Objects.equals(this.f8340g, fVar.f8340g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f8334a, this.f8335b, this.f8336c, this.f8337d, this.f8338e, this.f8339f, this.f8340g);
    }
}
