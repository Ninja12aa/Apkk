package com.google.android.gms.internal.measurement;

import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.util.Collections;

/* renamed from: com.google.android.gms.internal.measurement.r6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0944r6 implements m3.d {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f7534S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Object f7535T;

    public /* synthetic */ C0944r6(int i5, Object obj) {
        this.f7534S = i5;
        this.f7535T = obj;
    }

    @Override // m3.d
    public final Object apply(Object obj) {
        switch (this.f7534S) {
            case 0:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((C0962t6) this.f7535T).f7575c)), (Throwable) obj);
                return null;
            case 1:
                C0799c6 c0799c6 = (C0799c6) obj;
                C0999x7 c0999x7 = AbstractC1007y6.f7679a;
                Z5 u3 = Z5.u();
                String str = (String) this.f7535T;
                Y5 y52 = (Y5) c0799c6.t(str, u3).k();
                if (!Collections.unmodifiableList(((Z5) y52.f7348T).t()).contains(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING)) {
                    y52.e();
                    ((Z5) y52.f7348T).v(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                }
                C0789b6 c0789b6 = (C0789b6) c0799c6.k();
                y52.e();
                ((Z5) y52.f7348T).w(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                Z5 z52 = (Z5) y52.h();
                c0789b6.e();
                ((C0799c6) c0789b6.f7348T).v().put(str, z52);
                return (C0799c6) c0789b6.h();
            default:
                Q6 q6 = (Q6) this.f7535T;
                X5 x52 = (X5) obj;
                q6.getClass();
                G2 g2 = new G2(6);
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskWrites().build());
                try {
                    try {
                        synchronized (Q6.j) {
                            Y6 y6 = (Y6) q6.f7100d.get();
                            Uri uri = q6.f7103g;
                            G2 g22 = new G2(x52.t());
                            g22.f6845U = new G2[]{g2};
                            y6.a(uri, g22);
                            q6.f7104h = x52.t();
                        }
                        synchronized (Q6.f7096k) {
                            Y6 y62 = (Y6) q6.f7100d.get();
                            Uri uri2 = q6.f7105i;
                            G2 g23 = new G2(x52.u());
                            g23.f6845U = new G2[]{g2};
                            y62.a(uri2, g23);
                            x52.u();
                        }
                        return null;
                    } catch (IOException e6) {
                        throw new RuntimeException(e6);
                    }
                } finally {
                    StrictMode.setThreadPolicy(threadPolicy);
                }
        }
    }
}
