package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class j implements LocaleListInterface {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f2799a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Object obj) {
        this.f2799a = i.a(obj);
    }

    @Override // androidx.core.os.LocaleListInterface
    public String a() {
        return this.f2799a.toLanguageTags();
    }

    @Override // androidx.core.os.LocaleListInterface
    public Object b() {
        return this.f2799a;
    }

    public boolean equals(Object obj) {
        return this.f2799a.equals(((LocaleListInterface) obj).b());
    }

    @Override // androidx.core.os.LocaleListInterface
    public Locale get(int i6) {
        return this.f2799a.get(i6);
    }

    public int hashCode() {
        return this.f2799a.hashCode();
    }

    @Override // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
        return this.f2799a.isEmpty();
    }

    @Override // androidx.core.os.LocaleListInterface
    public int size() {
        return this.f2799a.size();
    }

    public String toString() {
        return this.f2799a.toString();
    }
}
