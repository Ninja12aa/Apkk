package Nd;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: predefinedEnhancementInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final n0 f5188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<n0> f5189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public final String f5190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final e0 f5191d;

    public e0() {
        this(null, null, null, 7, null);
    }

    public e0(@Nullable n0 n0Var, @NotNull List<n0> parametersInfo, @Nullable String str) {
        Intrinsics.checkNotNullParameter(parametersInfo, "parametersInfo");
        this.f5188a = n0Var;
        this.f5189b = parametersInfo;
        this.f5190c = str;
        e0 e0Var = null;
        if (str != null) {
            n0 n0VarA = n0Var != null ? n0Var.a() : null;
            List<n0> list = parametersInfo;
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
            for (n0 n0Var2 : list) {
                arrayList.add(n0Var2 != null ? n0Var2.a() : null);
            }
            e0Var = new e0(n0VarA, arrayList, null);
        }
        this.f5191d = e0Var;
    }

    public e0(n0 n0Var, List list, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : n0Var, (i10 & 2) != 0 ? EmptyList.f31207a : list, (i10 & 4) != 0 ? null : str);
    }
}
