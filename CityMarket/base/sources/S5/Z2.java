package S5;

import android.content.SharedPreferences;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Z2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f7171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1042a3 f7172d;

    public Z2(C1042a3 c1042a3, String str, String str2) {
        Objects.requireNonNull(c1042a3);
        this.f7172d = c1042a3;
        C3247p.e(str);
        this.f7169a = str;
    }

    public final String a() {
        if (!this.f7170b) {
            this.f7170b = true;
            this.f7171c = this.f7172d.l().getString(this.f7169a, null);
        }
        return this.f7171c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f7172d.l().edit();
        editorEdit.putString(this.f7169a, str);
        editorEdit.apply();
        this.f7171c = str;
    }
}
