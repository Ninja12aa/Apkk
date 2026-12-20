package S5;

import android.content.SharedPreferences;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class X2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f7147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1042a3 f7148e;

    public X2(C1042a3 c1042a3, String str, long j10) {
        Objects.requireNonNull(c1042a3);
        this.f7148e = c1042a3;
        C3247p.e(str);
        this.f7144a = str;
        this.f7145b = j10;
    }

    public final long a() {
        if (!this.f7146c) {
            this.f7146c = true;
            this.f7147d = this.f7148e.l().getLong(this.f7144a, this.f7145b);
        }
        return this.f7147d;
    }

    public final void b(long j10) {
        SharedPreferences.Editor editorEdit = this.f7148e.l().edit();
        editorEdit.putLong(this.f7144a, j10);
        editorEdit.apply();
        this.f7147d = j10;
    }
}
