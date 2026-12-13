package p1;

import java.util.ArrayList;
import v0.InterfaceC1339B;
import y0.AbstractC1506a;

/* renamed from: p1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1057c implements InterfaceC1339B {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f14905a;

    public C1057c(ArrayList arrayList) {
        this.f14905a = arrayList;
        boolean z8 = false;
        if (!arrayList.isEmpty()) {
            long j9 = ((C1056b) arrayList.get(0)).f14903b;
            int i9 = 1;
            while (true) {
                if (i9 >= arrayList.size()) {
                    break;
                }
                if (((C1056b) arrayList.get(i9)).f14902a < j9) {
                    z8 = true;
                    break;
                } else {
                    j9 = ((C1056b) arrayList.get(i9)).f14903b;
                    i9++;
                }
            }
        }
        AbstractC1506a.c(!z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1057c.class != obj.getClass()) {
            return false;
        }
        return this.f14905a.equals(((C1057c) obj).f14905a);
    }

    public final int hashCode() {
        return this.f14905a.hashCode();
    }

    public final String toString() {
        return "SlowMotion: segments=" + this.f14905a;
    }
}
