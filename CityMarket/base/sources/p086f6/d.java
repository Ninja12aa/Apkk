package p086f6;

import E0.Z;
import E0.a0;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.List;
import p022b6.b;

/* JADX INFO: compiled from: InsetsAnimationCallback.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends Z.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f27274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f27277f;

    public d(View view) {
        super(0);
        this.f27277f = new int[2];
        this.f27274c = view;
    }

    @Override // E0.Z.b
    public final void a() {
        this.f27274c.setTranslationY(0.0f);
    }

    @Override // E0.Z.b
    public final void b() {
        View view = this.f27274c;
        int[] iArr = this.f27277f;
        view.getLocationOnScreen(iArr);
        this.f27275d = iArr[1];
    }

    @Override // E0.Z.b
    @NonNull
    public final a0 c(@NonNull a0 a0Var, @NonNull List<Z> list) {
        for (Z z10 : list) {
            if ((z10.f1493a.c() & 8) != 0) {
                this.f27274c.setTranslationY(b.c(this.f27276e, 0, z10.f1493a.b()));
                break;
            }
        }
        return a0Var;
    }

    @Override // E0.Z.b
    @NonNull
    public final Z.a d(@NonNull Z.a aVar) {
        View view = this.f27274c;
        int[] iArr = this.f27277f;
        view.getLocationOnScreen(iArr);
        int i10 = this.f27275d - iArr[1];
        this.f27276e = i10;
        view.setTranslationY(i10);
        return aVar;
    }
}
