package com.google.android.gms.measurement.api;

import S5.InterfaceC1051b4;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.measurement.BinderC1707j5;
import com.google.android.gms.internal.measurement.BinderC1708j6;
import com.google.android.gms.internal.measurement.C1658g6;
import com.google.android.gms.internal.measurement.C1675h6;
import com.google.android.gms.internal.measurement.C1860s6;
import com.google.android.gms.internal.measurement.O5;
import com.google.android.gms.internal.measurement.P5;
import com.google.android.gms.internal.measurement.S5;
import com.google.android.gms.internal.measurement.T5;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1860s6 f19461a;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
    public interface a extends InterfaceC1051b4 {
    }

    public AppMeasurementSdk(C1860s6 c1860s6) {
        this.f19461a = c1860s6;
    }

    @NonNull
    @Keep
    public static AppMeasurementSdk getInstance(@NonNull Context context) {
        return C1860s6.c(context, null).f18338c;
    }

    public final void a(@NonNull a aVar) {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        ArrayList arrayList = c1860s6.f18339d;
        synchronized (arrayList) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                try {
                    if (aVar.equals(((Pair) arrayList.get(i10)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            BinderC1708j6 binderC1708j6 = new BinderC1708j6(aVar);
            arrayList.add(new Pair(aVar, binderC1708j6));
            if (c1860s6.f18342g != null) {
                try {
                    c1860s6.f18342g.registerOnMeasurementEventListener(binderC1708j6);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            c1860s6.a(new C1658g6(c1860s6, binderC1708j6));
        }
    }

    @Keep
    public void beginAdUnitExposure(@NonNull String str) {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        c1860s6.a(new O5(c1860s6, str));
    }

    @Keep
    public void endAdUnitExposure(@NonNull String str) {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        c1860s6.a(new P5(c1860s6, str));
    }

    @Keep
    public long generateEventId() {
        return this.f19461a.d();
    }

    @Keep
    public String getAppInstanceId() {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new T5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(50L);
    }

    @Keep
    public String getGmpAppId() {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        c1860s6.a(new S5(c1860s6, binderC1707j5));
        return binderC1707j5.M3(500L);
    }

    @Keep
    public void logEvent(@NonNull String str, @NonNull String str2, Bundle bundle) {
        C1860s6 c1860s6 = this.f19461a;
        c1860s6.getClass();
        c1860s6.a(new C1675h6(c1860s6, null, null, str, str2, bundle, true, true));
    }
}
