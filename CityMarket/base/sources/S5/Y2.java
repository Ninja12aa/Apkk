package S5;

import android.content.SharedPreferences;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f7156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C1042a3 f7157e;

    public /* synthetic */ Y2(C1042a3 c1042a3, String str, long j10, byte[] bArr) {
        Objects.requireNonNull(c1042a3);
        this.f7157e = c1042a3;
        C3247p.e("health_monitor");
        C3247p.b(j10 > 0);
        this.f7153a = "health_monitor:start";
        this.f7154b = "health_monitor:count";
        this.f7155c = "health_monitor:value";
        this.f7156d = j10;
    }

    public final void a() {
        C1042a3 c1042a3 = this.f7157e;
        c1042a3.g();
        c1042a3.f7124a.f7585k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = c1042a3.l().edit();
        editorEdit.remove(this.f7154b);
        editorEdit.remove(this.f7155c);
        editorEdit.putLong(this.f7153a, jCurrentTimeMillis);
        editorEdit.apply();
    }
}
