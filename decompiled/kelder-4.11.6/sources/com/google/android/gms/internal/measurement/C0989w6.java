package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Parcel;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import k3.C1498k;
import n3.C1645B;

/* renamed from: com.google.android.gms.internal.measurement.w6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0989w6 implements E2.i {

    /* renamed from: U, reason: collision with root package name */
    public static final Object f7647U = new Object();

    /* renamed from: V, reason: collision with root package name */
    public static volatile C1645B f7648V;

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7649S;

    /* renamed from: T, reason: collision with root package name */
    public final String f7650T;

    public /* synthetic */ C0989w6(String str, int i5) {
        this.f7649S = i5;
        this.f7650T = str;
    }

    @Override // E2.i
    public void v(Object obj, Object obj2) {
        String str = this.f7650T;
        C1498k c1498k = (C1498k) obj2;
        C0838g5 c0838g5 = (C0838g5) obj;
        switch (this.f7649S) {
            case 1:
                int i5 = C0818e5.f7311k;
                BinderC0798c5 binderC0798c5 = new BinderC0798c5(c1498k);
                C0828f5 c0828f5 = (C0828f5) c0838g5.n();
                Parcel K5 = c0828f5.K();
                L2.c(K5, binderC0798c5);
                K5.writeString(str);
                K5.writeString(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                K5.writeString(null);
                c0828f5.M(K5, 11);
                break;
            default:
                int i6 = C0818e5.f7311k;
                BinderC0798c5 binderC0798c52 = new BinderC0798c5(c1498k);
                C0828f5 c0828f52 = (C0828f5) c0838g5.n();
                Parcel K6 = c0828f52.K();
                L2.c(K6, binderC0798c52);
                K6.writeString(str);
                c0828f52.M(K6, 5);
                break;
        }
    }

    public C0989w6(Context context, C0998x6 c0998x6) {
        this.f7649S = 0;
        this.f7650T = c0998x6.u() ? AbstractC0935q5.b(context, c0998x6.t()) : c0998x6.t();
    }
}
