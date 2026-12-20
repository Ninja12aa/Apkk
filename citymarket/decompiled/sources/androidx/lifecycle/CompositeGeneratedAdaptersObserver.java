package androidx.lifecycle;

import androidx.lifecycle.i;
import com.google.firebase.messaging.Constants;

/* loaded from: classes.dex */
public final class CompositeGeneratedAdaptersObserver implements m {

    /* renamed from: a, reason: collision with root package name */
    private final f[] f3816a;

    public CompositeGeneratedAdaptersObserver(f[] fVarArr) {
        aa.k.f(fVarArr, "generatedAdapters");
        this.f3816a = fVarArr;
    }

    @Override // androidx.lifecycle.m
    public void c(o oVar, i.a aVar) {
        aa.k.f(oVar, "source");
        aa.k.f(aVar, Constants.FirelogAnalytics.PARAM_EVENT);
        new s();
        f[] fVarArr = this.f3816a;
        if (fVarArr.length > 0) {
            f fVar = fVarArr[0];
            throw null;
        }
        if (fVarArr.length <= 0) {
            return;
        }
        f fVar2 = fVarArr[0];
        throw null;
    }
}
