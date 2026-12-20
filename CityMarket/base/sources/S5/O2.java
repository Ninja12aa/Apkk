package S5;

import android.os.Bundle;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class O2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final String f7013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final String f7014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final Bundle f7017e;

    public O2(@NonNull String str, @NonNull String str2, Bundle bundle, long j10, long j11) {
        this.f7013a = str;
        this.f7014b = str2;
        this.f7017e = bundle;
        this.f7015c = j10;
        this.f7016d = j11;
    }

    public static O2 a(C c10) {
        return new O2(c10.f6771a, c10.f6773c, c10.f6772b.y(), c10.f6774d, c10.f6775e);
    }

    public final C b() {
        C1223z c1223z = new C1223z(new Bundle(this.f7017e));
        return new C(this.f7013a, c1223z, this.f7014b, this.f7015c, this.f7016d);
    }

    public final String toString() {
        String string = this.f7017e.toString();
        String str = this.f7014b;
        int length = String.valueOf(str).length();
        String str2 = this.f7013a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + string.length());
        Dc.a.q(sb2, "origin=", str, ",name=", str2);
        return p246p8.a.h(",params=", string, sb2);
    }
}
