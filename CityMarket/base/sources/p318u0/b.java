package p318u0;

import android.graphics.Insets;
import androidx.annotation.NonNull;
import androidx.camera.camera2.pipe.internal.j;

/* JADX INFO: compiled from: Insets.java */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public static final b f36475e = new b(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36479d;

    /* JADX INFO: compiled from: Insets.java */
    public static class a {
        private a() {
        }

        public static Insets a(int i10, int i11, int i12, int i13) {
            return Insets.of(i10, i11, i12, i13);
        }
    }

    private b(int i10, int i11, int i12, int i13) {
        this.f36476a = i10;
        this.f36477b = i11;
        this.f36478c = i12;
        this.f36479d = i13;
    }

    @NonNull
    public static b a(@NonNull b bVar, @NonNull b bVar2) {
        return b(Math.max(bVar.f36476a, bVar2.f36476a), Math.max(bVar.f36477b, bVar2.f36477b), Math.max(bVar.f36478c, bVar2.f36478c), Math.max(bVar.f36479d, bVar2.f36479d));
    }

    @NonNull
    public static b b(int i10, int i11, int i12, int i13) {
        return (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) ? f36475e : new b(i10, i11, i12, i13);
    }

    @NonNull
    public static b c(@NonNull Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    public final Insets d() {
        return a.a(this.f36476a, this.f36477b, this.f36478c, this.f36479d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f36479d == bVar.f36479d && this.f36476a == bVar.f36476a && this.f36478c == bVar.f36478c && this.f36477b == bVar.f36477b;
    }

    public final int hashCode() {
        return (((((this.f36476a * 31) + this.f36477b) * 31) + this.f36478c) * 31) + this.f36479d;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f36476a);
        sb2.append(", top=");
        sb2.append(this.f36477b);
        sb2.append(", right=");
        sb2.append(this.f36478c);
        sb2.append(", bottom=");
        return j.o(sb2, this.f36479d, '}');
    }
}
