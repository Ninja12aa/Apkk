package m4;

import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: S, reason: collision with root package name */
    public final ArrayList f10982S = new ArrayList();

    public final void a(int i5, String str) {
        if (i5 < 2) {
            this.f10982S.add(new j(str, i5));
        }
    }
}
