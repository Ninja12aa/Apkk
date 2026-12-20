package p261q7;

import androidx.annotation.NonNull;
import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: Qualified.java */
/* JADX INFO: loaded from: classes.dex */
public final class s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<? extends Annotation> f35257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class<T> f35258b;

    /* JADX INFO: compiled from: Qualified.java */
    public @interface a {
    }

    public s(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f35257a = cls;
        this.f35258b = cls2;
    }

    @NonNull
    public static <T> s<T> a(Class<T> cls) {
        return new s<>(a.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s.class != obj.getClass()) {
            return false;
        }
        s sVar = (s) obj;
        if (this.f35258b.equals(sVar.f35258b)) {
            return this.f35257a.equals(sVar.f35257a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f35257a.hashCode() + (this.f35258b.hashCode() * 31);
    }

    public final String toString() {
        Class<T> cls = this.f35258b;
        Class<? extends Annotation> cls2 = this.f35257a;
        if (cls2 == a.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
