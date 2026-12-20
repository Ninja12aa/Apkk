package p308t6;

import E0.L;
import E0.V;
import E0.a0;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class u implements v.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f36172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f36173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f36174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v.b f36175d;

    public u(boolean z10, boolean z11, boolean z12, v.b bVar) {
        this.f36172a = z10;
        this.f36173b = z11;
        this.f36174c = z12;
        this.f36175d = bVar;
    }

    @Override // t6.v.b
    @NonNull
    public final a0 e(View view, @NonNull a0 a0Var, @NonNull v.c cVar) {
        if (this.f36172a) {
            cVar.f36181d = a0Var.a() + cVar.f36181d;
        }
        boolean zC = v.c(view);
        if (this.f36173b) {
            if (zC) {
                cVar.f36180c = a0Var.b() + cVar.f36180c;
            } else {
                cVar.f36178a = a0Var.b() + cVar.f36178a;
            }
        }
        if (this.f36174c) {
            if (zC) {
                cVar.f36178a = a0Var.c() + cVar.f36178a;
            } else {
                cVar.f36180c = a0Var.c() + cVar.f36180c;
            }
        }
        int i10 = cVar.f36178a;
        int i11 = cVar.f36180c;
        int i12 = cVar.f36181d;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        view.setPaddingRelative(i10, cVar.f36179b, i11, i12);
        v.b bVar = this.f36175d;
        return bVar != null ? bVar.e(view, a0Var, cVar) : a0Var;
    }
}
