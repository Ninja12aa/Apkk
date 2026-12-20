package J6;

import android.graphics.Rect;
import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
/* JADX INFO: loaded from: classes.dex */
public class b implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f3801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3805e;

    /* JADX INFO: compiled from: com.google.android.odml:image@@1.0.0-beta1 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f3806a;
    }

    public b(i iVar, int i10, Rect rect, long j10, int i11, int i12) {
        this.f3801a = iVar;
        this.f3802b = i10;
        new Rect().set(rect);
        this.f3803c = i11;
        this.f3804d = i12;
        this.f3805e = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        int i10 = this.f3805e - 1;
        this.f3805e = i10;
        if (i10 == 0) {
            this.f3801a.zzc();
        }
    }
}
