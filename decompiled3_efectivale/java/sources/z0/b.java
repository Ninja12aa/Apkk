package z0;

import a1.j;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class b implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Object f15540b;

    public b(Object obj) {
        this.f15540b = j.e(obj);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f15540b.toString().getBytes(Key.f5986a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f15540b.equals(((b) obj).f15540b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f15540b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f15540b + '}';
    }
}
