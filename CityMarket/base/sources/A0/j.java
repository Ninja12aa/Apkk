package A0;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: LocaleListPlatformWrapper.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LocaleList f76a;

    public j(Object obj) {
        this.f76a = (LocaleList) obj;
    }

    @Override // A0.i
    public final String a() {
        return this.f76a.toLanguageTags();
    }

    @Override // A0.i
    public final Object b() {
        return this.f76a;
    }

    public final boolean equals(Object obj) {
        return this.f76a.equals(((i) obj).b());
    }

    @Override // A0.i
    public final Locale get(int i10) {
        return this.f76a.get(i10);
    }

    public final int hashCode() {
        return this.f76a.hashCode();
    }

    @Override // A0.i
    public final boolean isEmpty() {
        return this.f76a.isEmpty();
    }

    @Override // A0.i
    public final int size() {
        return this.f76a.size();
    }

    public final String toString() {
        return this.f76a.toString();
    }
}
