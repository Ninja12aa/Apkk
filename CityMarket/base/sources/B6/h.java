package B6;

import androidx.annotation.NonNull;

/* JADX INFO: compiled from: MaterialShapeDrawable.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f412a;

    public h(g gVar, float f10) {
        this.f412a = f10;
    }

    @NonNull
    public final c a(@NonNull c cVar) {
        return cVar instanceof j ? cVar : new b(this.f412a, cVar);
    }
}
