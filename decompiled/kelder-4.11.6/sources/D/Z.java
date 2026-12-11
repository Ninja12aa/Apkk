package D;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
public final class Z implements H.c {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f1036S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.k f1037T;

    public /* synthetic */ Z(int i5, androidx.concurrent.futures.k kVar) {
        this.f1036S = i5;
        this.f1037T = kVar;
    }

    @Override // H.c
    public final void onSuccess(Object obj) {
        switch (this.f1036S) {
            case 0:
                List list = (List) obj;
                list.getClass();
                this.f1037T.b(new ArrayList(list));
                break;
            default:
                androidx.concurrent.futures.k kVar = this.f1037T;
                try {
                    kVar.b(obj);
                    break;
                } catch (Throwable th) {
                    kVar.d(th);
                }
        }
    }

    @Override // H.c
    public final void q(Throwable th) {
        switch (this.f1036S) {
            case 0:
                boolean z2 = th instanceof TimeoutException;
                androidx.concurrent.futures.k kVar = this.f1037T;
                if (!z2) {
                    kVar.b(Collections.EMPTY_LIST);
                    break;
                } else {
                    kVar.d(th);
                    break;
                }
            default:
                this.f1037T.d(th);
                break;
        }
    }
}
