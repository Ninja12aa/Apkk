package p259q5;

import F5.h;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import p227o5.C3125b;
import p243p5.b;
import p275r5.AbstractC3234c;
import p275r5.C3237f;
import p275r5.C3245n;
import p275r5.C3248q;
import p275r5.f0;
import p275r5.r;

/* JADX INFO: renamed from: q5.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C3212p0 implements OnCompleteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3191f f35162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3183b f35164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35166e;

    public C3212p0(C3191f c3191f, int i10, C3183b c3183b, long j10, long j11, String str, String str2) {
        this.f35162a = c3191f;
        this.f35163b = i10;
        this.f35164c = c3183b;
        this.f35165d = j10;
        this.f35166e = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0032 A[RETURN] */
    public static C3237f a(C3190e0 c3190e0, AbstractC3234c abstractC3234c, int i10) {
        f0 f0Var = abstractC3234c.f35518B;
        C3237f c3237f = f0Var == null ? null : f0Var.f35576d;
        if (c3237f != null && c3237f.f35568b) {
            int[] iArr = c3237f.f35570d;
            int i11 = 0;
            if (iArr == null) {
                int[] iArr2 = c3237f.f35572f;
                if (iArr2 != null) {
                    while (i11 < iArr2.length) {
                        if (iArr2[i11] != i10) {
                            i11++;
                        }
                    }
                }
                if (c3190e0.f35094p < c3237f.f35571e) {
                    return c3237f;
                }
                return null;
            }
            while (i11 < iArr.length) {
                if (iArr[i11] == i10) {
                    if (c3190e0.f35094p < c3237f.f35571e) {
                        return c3237f;
                    }
                    return null;
                }
                i11++;
            }
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iElapsedRealtime;
        long j10;
        long j11;
        C3191f c3191f = this.f35162a;
        if (c3191f.f()) {
            r rVar = C3248q.a().f35639a;
            if (rVar == null || rVar.f35641b) {
                C3190e0 c3190e0 = (C3190e0) c3191f.f35109j.get(this.f35164c);
                if (c3190e0 != null) {
                    Object obj = c3190e0.f35084f;
                    if (obj instanceof AbstractC3234c) {
                        AbstractC3234c abstractC3234c = (AbstractC3234c) obj;
                        long j12 = this.f35165d;
                        int i14 = 0;
                        boolean z10 = j12 > 0;
                        int i15 = abstractC3234c.f35541v;
                        if (rVar != null) {
                            z10 &= rVar.f35642c;
                            boolean z11 = abstractC3234c.f35518B != null;
                            i10 = rVar.f35643d;
                            i11 = rVar.f35640a;
                            if (!z11 || abstractC3234c.isConnecting()) {
                                i12 = rVar.f35644e;
                            } else {
                                C3237f c3237fA = a(c3190e0, abstractC3234c, this.f35163b);
                                if (c3237fA == null) {
                                    return;
                                }
                                boolean z12 = c3237fA.f35569c && j12 > 0;
                                i12 = c3237fA.f35571e;
                                z10 = z12;
                            }
                        } else {
                            i10 = 5000;
                            i11 = 0;
                            i12 = 100;
                        }
                        if (task.isSuccessful()) {
                            i13 = 0;
                        } else if (task.j()) {
                            i13 = -1;
                            i14 = 100;
                        } else {
                            Exception exception = task.getException();
                            if (exception instanceof b) {
                                Status status = ((b) exception).f34408a;
                                i14 = status.f17122a;
                                C3125b c3125b = status.f17125d;
                                if (c3125b != null) {
                                    i13 = c3125b.f33888b;
                                }
                            } else {
                                i14 = 101;
                            }
                            i13 = -1;
                        }
                        if (z10) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - this.f35166e);
                            j10 = j12;
                            j11 = jCurrentTimeMillis;
                        } else {
                            iElapsedRealtime = -1;
                            j10 = 0;
                            j11 = 0;
                        }
                        C3214q0 c3214q0 = new C3214q0(new C3245n(this.f35163b, i14, i13, j10, j11, null, null, i15, iElapsedRealtime), i11, i10, i12);
                        h hVar = c3191f.f35113n;
                        hVar.sendMessage(hVar.obtainMessage(18, c3214q0));
                    }
                }
            }
        }
    }
}
