package be;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes3.dex */
class k1 {

    /* renamed from: a, reason: collision with root package name */
    private final List f5537a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5538b;

    public k1(i1 i1Var) {
        this(Arrays.asList(i1Var));
    }

    public List a() {
        return this.f5537a;
    }

    public i1 b() {
        if (this.f5538b > 0) {
            return (i1) this.f5537a.get(0);
        }
        return null;
    }

    public k1(List list) {
        this.f5538b = list.size();
        this.f5537a = list;
    }
}
