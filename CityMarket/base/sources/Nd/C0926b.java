package Nd;

import java.util.Map;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Nd.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0926b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f5174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0932h[] f5175b;

    public C0926b(n0 n0Var, C0932h[] c0932hArr) {
        this.f5174a = n0Var;
        this.f5175b = c0932hArr;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map<Integer, C0932h> map;
        C0932h c0932h;
        int iIntValue = ((Number) obj).intValue();
        n0 n0Var = this.f5174a;
        if (n0Var != null && (map = n0Var.f5231a) != null && (c0932h = map.get(Integer.valueOf(iIntValue))) != null) {
            return c0932h;
        }
        if (iIntValue >= 0) {
            C0932h[] c0932hArr = this.f5175b;
            if (iIntValue < c0932hArr.length) {
                return c0932hArr[iIntValue];
            }
        }
        C0932h.f5201e.getClass();
        return C0932h.f5202f;
    }
}
