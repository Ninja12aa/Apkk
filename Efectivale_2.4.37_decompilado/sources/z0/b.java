package z0;

import a1.j;
import com.bumptech.glide.load.Key;
import java.security.MessageDigest;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b implements Key {

    /* renamed from: b, reason: collision with root package name */
    private final Object f15554b;

    public b(Object obj) {
        this.f15554b = j.e(obj);
    }

    @Override // com.bumptech.glide.load.Key
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f15554b.toString().getBytes(Key.f5986a));
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f15554b.equals(((b) obj).f15554b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.f15554b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f15554b + '}';
    }
}
