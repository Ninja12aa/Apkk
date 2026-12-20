package androidx.work;

import android.net.Uri;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final Set f5023a = new HashSet();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f5024a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f5025b;

        a(Uri uri, boolean z10) {
            this.f5024a = uri;
            this.f5025b = z10;
        }

        public Uri a() {
            return this.f5024a;
        }

        public boolean b() {
            return this.f5025b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f5025b == aVar.f5025b && this.f5024a.equals(aVar.f5024a);
        }

        public int hashCode() {
            return (this.f5024a.hashCode() * 31) + (this.f5025b ? 1 : 0);
        }
    }

    public void a(Uri uri, boolean z10) {
        this.f5023a.add(new a(uri, z10));
    }

    public Set b() {
        return this.f5023a;
    }

    public int c() {
        return this.f5023a.size();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f5023a.equals(((d) obj).f5023a);
    }

    public int hashCode() {
        return this.f5023a.hashCode();
    }
}
