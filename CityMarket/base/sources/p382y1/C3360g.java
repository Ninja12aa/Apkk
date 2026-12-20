package p382y1;

import androidx.annotation.NonNull;
import java.util.ArrayList;

/* JADX INFO: renamed from: y1.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes.dex */
public class C3360g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f37718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f37720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3359f f37724g;

    public C3360g(C3359f c3359f, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f37724g = c3359f;
        this.f37718a = obj;
        this.f37719b = arrayList;
        this.f37720c = obj2;
        this.f37721d = arrayList2;
        this.f37722e = obj3;
        this.f37723f = arrayList3;
    }

    @Override // p382y1.q, y1.n.d
    public final void c(@NonNull n nVar) {
        nVar.w(this);
    }

    @Override // p382y1.q, y1.n.d
    public final void e(@NonNull n nVar) {
        C3359f c3359f = this.f37724g;
        Object obj = this.f37718a;
        if (obj != null) {
            c3359f.t(obj, this.f37719b, null);
        }
        Object obj2 = this.f37720c;
        if (obj2 != null) {
            c3359f.t(obj2, this.f37721d, null);
        }
        Object obj3 = this.f37722e;
        if (obj3 != null) {
            c3359f.t(obj3, this.f37723f, null);
        }
    }
}
