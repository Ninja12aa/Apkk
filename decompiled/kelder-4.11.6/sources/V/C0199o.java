package V;

import android.util.Size;
import java.util.Comparator;

/* renamed from: V.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0199o implements Comparator {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f3389S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ int f3390T;

    public /* synthetic */ C0199o(int i5, int i6) {
        this.f3389S = i6;
        this.f3390T = i5;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3389S) {
            case 0:
                int a3 = L.b.a((Size) obj);
                int i5 = this.f3390T;
                return Math.abs(a3 - i5) - Math.abs(L.b.a((Size) obj2) - i5);
            default:
                int intValue = ((Integer) obj).intValue();
                int i6 = this.f3390T;
                int abs = Math.abs(intValue - i6) - Math.abs(((Integer) obj2).intValue() - i6);
                return (int) (abs == 0 ? Math.signum(r4.intValue() - r5.intValue()) : Math.signum(abs));
        }
    }
}
