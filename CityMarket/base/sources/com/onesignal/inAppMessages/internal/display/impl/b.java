package com.onesignal.inAppMessages.internal.display.impl;

import E0.L;
import E0.V;
import android.view.View;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DraggableRelativeLayout.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/onesignal/inAppMessages/internal/display/impl/b;", "LN0/c$c;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b extends N0.c.AbstractC0069c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f25860b;

    public b(a aVar) {
        this.f25860b = aVar;
    }

    @Override // N0.c.AbstractC0069c
    public final int a(int i10, @NotNull View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        a.c cVar = this.f25860b.f25848d;
        Intrinsics.c(cVar);
        return cVar.f25852d;
    }

    @Override // N0.c.AbstractC0069c
    public final int b(int i10, @NotNull View child) {
        a.b bVar;
        a.b bVar2;
        Intrinsics.checkNotNullParameter(child, "child");
        a aVar = this.f25860b;
        a.c cVar = aVar.f25848d;
        Intrinsics.c(cVar);
        if (cVar.f25855g) {
            a.c cVar2 = aVar.f25848d;
            Intrinsics.c(cVar2);
            return cVar2.f25850b;
        }
        this.f25859a = i10;
        a.c cVar3 = aVar.f25848d;
        Intrinsics.c(cVar3);
        if (cVar3.f25854f == 1) {
            a.c cVar4 = aVar.f25848d;
            Intrinsics.c(cVar4);
            if (i10 >= cVar4.f25851c && (bVar2 = aVar.f25845a) != null) {
                bVar2.a();
            }
            a.c cVar5 = aVar.f25848d;
            Intrinsics.c(cVar5);
            if (i10 >= cVar5.f25850b) {
                return i10;
            }
            a.c cVar6 = aVar.f25848d;
            Intrinsics.c(cVar6);
            return cVar6.f25850b;
        }
        a.c cVar7 = aVar.f25848d;
        Intrinsics.c(cVar7);
        if (i10 <= cVar7.f25851c && (bVar = aVar.f25845a) != null) {
            bVar.a();
        }
        a.c cVar8 = aVar.f25848d;
        Intrinsics.c(cVar8);
        if (i10 <= cVar8.f25850b) {
            return i10;
        }
        a.c cVar9 = aVar.f25848d;
        Intrinsics.c(cVar9);
        return cVar9.f25850b;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    @Override // N0.c.AbstractC0069c
    public final void h(@NotNull View releasedChild, float f10, float f11) {
        a.b bVar;
        a.b bVar2;
        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
        a aVar = this.f25860b;
        a.c cVar = aVar.f25848d;
        Intrinsics.c(cVar);
        int i10 = cVar.f25850b;
        if (!aVar.f25847c) {
            a.c cVar2 = aVar.f25848d;
            Intrinsics.c(cVar2);
            if (cVar2.f25854f == 1) {
                int i11 = this.f25859a;
                a.c cVar3 = aVar.f25848d;
                Intrinsics.c(cVar3);
                if (i11 <= cVar3.f25858j) {
                    a.c cVar4 = aVar.f25848d;
                    Intrinsics.c(cVar4);
                    if (f11 > cVar4.f25856h) {
                        a.c cVar5 = aVar.f25848d;
                        Intrinsics.c(cVar5);
                        i10 = cVar5.f25857i;
                        aVar.f25847c = true;
                        bVar2 = aVar.f25845a;
                        if (bVar2 != null) {
                            bVar2.onDismiss();
                        }
                    }
                } else {
                    a.c cVar6 = aVar.f25848d;
                    Intrinsics.c(cVar6);
                    i10 = cVar6.f25857i;
                    aVar.f25847c = true;
                    bVar2 = aVar.f25845a;
                    if (bVar2 != null) {
                        bVar2.onDismiss();
                    }
                }
            } else {
                int i12 = this.f25859a;
                a.c cVar7 = aVar.f25848d;
                Intrinsics.c(cVar7);
                if (i12 >= cVar7.f25858j) {
                    a.c cVar8 = aVar.f25848d;
                    Intrinsics.c(cVar8);
                    if (f11 < cVar8.f25856h) {
                        a.c cVar9 = aVar.f25848d;
                        Intrinsics.c(cVar9);
                        i10 = cVar9.f25857i;
                        aVar.f25847c = true;
                        bVar = aVar.f25845a;
                        if (bVar != null) {
                            bVar.onDismiss();
                        }
                    }
                } else {
                    a.c cVar10 = aVar.f25848d;
                    Intrinsics.c(cVar10);
                    i10 = cVar10.f25857i;
                    aVar.f25847c = true;
                    bVar = aVar.f25845a;
                    if (bVar != null) {
                        bVar.onDismiss();
                    }
                }
            }
        }
        N0.c cVar11 = aVar.f25846b;
        Intrinsics.c(cVar11);
        a.c cVar12 = aVar.f25848d;
        Intrinsics.c(cVar12);
        if (cVar11.q(cVar12.f25852d, i10)) {
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            aVar.postInvalidateOnAnimation();
        }
    }

    @Override // N0.c.AbstractC0069c
    public final boolean i(int i10, @NotNull View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        return true;
    }
}
