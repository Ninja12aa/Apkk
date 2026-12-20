package S5;

import android.content.SharedPreferences;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class V2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f7120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1042a3 f7123e;

    public V2(C1042a3 c1042a3, String str, boolean z10) {
        Objects.requireNonNull(c1042a3);
        this.f7123e = c1042a3;
        C3247p.e(str);
        this.f7119a = str;
        this.f7120b = z10;
    }

    public final void a(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f7123e.l().edit();
        editorEdit.putBoolean(this.f7119a, z10);
        editorEdit.apply();
        this.f7122d = z10;
    }
}
