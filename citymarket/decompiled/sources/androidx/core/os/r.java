package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes.dex */
final class r implements k {

    /* renamed from: a, reason: collision with root package name */
    private final LocaleList f2904a;

    r(Object obj) {
        this.f2904a = o.a(obj);
    }

    @Override // androidx.core.os.k
    public String a() {
        String languageTags;
        languageTags = this.f2904a.toLanguageTags();
        return languageTags;
    }

    @Override // androidx.core.os.k
    public Object b() {
        return this.f2904a;
    }

    public boolean equals(Object obj) {
        boolean equals;
        equals = this.f2904a.equals(((k) obj).b());
        return equals;
    }

    @Override // androidx.core.os.k
    public Locale get(int i10) {
        Locale locale;
        locale = this.f2904a.get(i10);
        return locale;
    }

    public int hashCode() {
        int hashCode;
        hashCode = this.f2904a.hashCode();
        return hashCode;
    }

    @Override // androidx.core.os.k
    public boolean isEmpty() {
        boolean isEmpty;
        isEmpty = this.f2904a.isEmpty();
        return isEmpty;
    }

    @Override // androidx.core.os.k
    public int size() {
        int size;
        size = this.f2904a.size();
        return size;
    }

    public String toString() {
        String localeList;
        localeList = this.f2904a.toString();
        return localeList;
    }
}
