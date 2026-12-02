package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzr;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class l4 implements zzr {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ n4 f8406a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l4(n4 n4Var) {
        this.f8406a = n4Var;
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int i6, String str, List list, boolean z6, boolean z7) {
        k3 q6;
        int i7 = i6 - 1;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        q6 = this.f8406a.f8546a.b().u();
                    } else if (z6) {
                        q6 = this.f8406a.f8546a.b().y();
                    } else if (!z7) {
                        q6 = this.f8406a.f8546a.b().x();
                    } else {
                        q6 = this.f8406a.f8546a.b().w();
                    }
                } else {
                    q6 = this.f8406a.f8546a.b().v();
                }
            } else if (z6) {
                q6 = this.f8406a.f8546a.b().t();
            } else if (!z7) {
                q6 = this.f8406a.f8546a.b().s();
            } else {
                q6 = this.f8406a.f8546a.b().r();
            }
        } else {
            q6 = this.f8406a.f8546a.b().q();
        }
        int size = list.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    q6.a(str);
                    return;
                } else {
                    q6.d(str, list.get(0), list.get(1), list.get(2));
                    return;
                }
            }
            q6.c(str, list.get(0), list.get(1));
            return;
        }
        q6.b(str, list.get(0));
    }
}
