package v0;

import android.media.AudioAttributes;
import android.os.Build;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.InterfaceC0559s;
import com.google.android.gms.internal.base.zac;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.List;
import w3.C1415a;
import w3.C1417c;
import y0.AbstractC1506a;

/* renamed from: v0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1360c implements InterfaceC0559s, x1.d {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16873a;

    public /* synthetic */ C1360c(Object obj) {
        this.f16873a = obj;
    }

    @Override // x1.d
    public int a(long j9) {
        return j9 < 0 ? 0 : -1;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0559s
    public void accept(Object obj, Object obj2) {
        C1415a c1415a = (C1415a) ((C1417c) obj).getService();
        Parcel zaa = c1415a.zaa();
        zac.zab(zaa, (com.google.android.gms.common.internal.u) this.f16873a);
        c1415a.zad(1, zaa);
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // x1.d
    public long b(int i9) {
        AbstractC1506a.c(i9 == 0);
        return 0L;
    }

    @Override // x1.d
    public List c(long j9) {
        return j9 >= 0 ? (List) this.f16873a : Collections.EMPTY_LIST;
    }

    @Override // x1.d
    public int d() {
        return 1;
    }

    public C1360c(C1361d c1361d) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c1361d.f16875a).setFlags(c1361d.f16876b).setUsage(c1361d.f16877c);
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 29) {
            usage.setAllowedCapturePolicy(1);
        }
        if (i9 >= 32) {
            usage.setSpatializationBehavior(0);
            usage.setIsContentSpatialized(false);
        }
        this.f16873a = usage.build();
    }
}
