package androidx.media;

import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: compiled from: MediaSessionManagerImplBase.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15363c;

    public c(String str, int i10, int i11) {
        this.f15361a = str;
        this.f15362b = i10;
        this.f15363c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        int i10 = this.f15363c;
        String str = this.f15361a;
        int i11 = this.f15362b;
        if (i11 == -1 || cVar.f15362b == -1) {
            return TextUtils.equals(str, cVar.f15361a) && i10 == cVar.f15363c;
        }
        return TextUtils.equals(str, cVar.f15361a) && i11 == cVar.f15362b && i10 == cVar.f15363c;
    }

    public final int hashCode() {
        return Objects.hash(this.f15361a, Integer.valueOf(this.f15363c));
    }
}
