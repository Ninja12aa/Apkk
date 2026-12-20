package p259q5;

import androidx.annotation.NonNull;
import java.util.Arrays;
import p243p5.a;
import p275r5.C3246o;
import p5.a.d;

/* JADX INFO: renamed from: q5.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3183b<O extends a.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f35063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.d f35064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35065d;

    private C3183b(a aVar, a.d dVar, String str) {
        this.f35063b = aVar;
        this.f35064c = dVar;
        this.f35065d = str;
        this.f35062a = Arrays.hashCode(new Object[]{aVar, dVar, str});
    }

    @NonNull
    public static <O extends a.d> C3183b<O> a(@NonNull a<O> aVar, O o10, String str) {
        return new C3183b<>(aVar, o10, str);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3183b)) {
            return false;
        }
        C3183b c3183b = (C3183b) obj;
        return C3246o.a(this.f35063b, c3183b.f35063b) && C3246o.a(this.f35064c, c3183b.f35064c) && C3246o.a(this.f35065d, c3183b.f35065d);
    }

    public final int hashCode() {
        return this.f35062a;
    }
}
