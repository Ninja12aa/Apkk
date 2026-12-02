package androidx.work;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Set f4969a = new HashSet();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f4970a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4971b;

        a(Uri uri, boolean z6) {
            this.f4970a = uri;
            this.f4971b = z6;
        }

        public Uri a() {
            return this.f4970a;
        }

        public boolean b() {
            return this.f4971b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f4971b == aVar.f4971b && this.f4970a.equals(aVar.f4970a)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (this.f4970a.hashCode() * 31) + (this.f4971b ? 1 : 0);
        }
    }

    public void a(Uri uri, boolean z6) {
        this.f4969a.add(new a(uri, z6));
    }

    public Set b() {
        return this.f4969a;
    }

    public int c() {
        return this.f4969a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return this.f4969a.equals(((c) obj).f4969a);
        }
        return false;
    }

    public int hashCode() {
        return this.f4969a.hashCode();
    }
}
