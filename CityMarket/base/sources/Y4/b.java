package Y4;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: AutoValue_CreationContext.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p100g5.a f9887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p100g5.a f9888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9889d;

    public b(Context context, p100g5.a aVar, p100g5.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f9886a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f9887b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f9888c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f9889d = str;
    }

    @Override // Y4.f
    public final Context a() {
        return this.f9886a;
    }

    @Override // Y4.f
    @NonNull
    public final String b() {
        return this.f9889d;
    }

    @Override // Y4.f
    public final p100g5.a c() {
        return this.f9888c;
    }

    @Override // Y4.f
    public final p100g5.a d() {
        return this.f9887b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f9886a.equals(fVar.a()) && this.f9887b.equals(fVar.d()) && this.f9888c.equals(fVar.c()) && this.f9889d.equals(fVar.b());
    }

    public final int hashCode() {
        return ((((((this.f9886a.hashCode() ^ 1000003) * 1000003) ^ this.f9887b.hashCode()) * 1000003) ^ this.f9888c.hashCode()) * 1000003) ^ this.f9889d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f9886a);
        sb2.append(", wallClock=");
        sb2.append(this.f9887b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f9888c);
        sb2.append(", backendName=");
        return p246p8.a.h(this.f9889d, "}", sb2);
    }
}
