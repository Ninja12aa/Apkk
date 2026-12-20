package com.google.android.gms.internal.measurement;

import S5.C1158p3;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.Objects;
import p275r5.C3247p;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class N5 extends AbstractRunnableC1692i6 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f17582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f17583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C1860s6 f17584g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N5(C1860s6 c1860s6, Context context, Bundle bundle) {
        super(c1860s6, true);
        this.f17582e = context;
        this.f17583f = bundle;
        Objects.requireNonNull(c1860s6);
        this.f17584g = c1860s6;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1692i6
    public final void a() {
        Boolean bool;
        Boolean boolValueOf;
        try {
            Context context = this.f17582e;
            C3247p.h(context);
            p197m7.e.f33390a.getClass();
            String strA = C1158p3.a(context);
            Resources resources = context.getResources();
            if (TextUtils.isEmpty(strA)) {
                strA = C1158p3.a(context);
            }
            int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", strA);
            InterfaceC1758m5 interfaceC1758m5AsInterface = null;
            if (identifier == 0) {
                boolValueOf = null;
            } else {
                try {
                    boolValueOf = Boolean.valueOf(resources.getBoolean(identifier));
                } catch (Resources.NotFoundException unused) {
                    bool = null;
                }
            }
            bool = boolValueOf;
            C1860s6 c1860s6 = this.f17584g;
            boolean z10 = bool == null || !bool.booleanValue();
            c1860s6.getClass();
            try {
                interfaceC1758m5AsInterface = AbstractBinderC1741l5.asInterface(DynamiteModule.c(context, z10 ? DynamiteModule.f17140d : DynamiteModule.f17139c, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule.a e10) {
                e = e10;
                c1860s6.b(e, true, false);
            } catch (ExceptionInInitializerError e11) {
                e = e11;
                c1860s6.b(e, true, false);
            } catch (NoClassDefFoundError e12) {
                e = e12;
                c1860s6.b(e, true, false);
            }
            c1860s6.f18342g = interfaceC1758m5AsInterface;
            if (c1860s6.f18342g == null) {
                Log.w("FA", "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(context, ModuleDescriptor.MODULE_ID);
            int iD = DynamiteModule.d(context, ModuleDescriptor.MODULE_ID, false);
            int iMax = Math.max(iA, iD);
            boolean z11 = Boolean.TRUE.equals(bool) || iD < iA;
            long j10 = iMax;
            c1860s6.f18343h = j10;
            C1978z5 c1978z5 = new C1978z5(192000L, j10, z11, this.f17583f, C1158p3.a(context));
            if (c1860s6.f18343h >= 169) {
                InterfaceC1758m5 interfaceC1758m5 = c1860s6.f18342g;
                C3247p.h(interfaceC1758m5);
                interfaceC1758m5.initializeWithElapsedTime(A5.c.U3(context), c1978z5, this.f18062a, this.f18063b);
            } else {
                InterfaceC1758m5 interfaceC1758m6 = c1860s6.f18342g;
                C3247p.h(interfaceC1758m6);
                interfaceC1758m6.initialize(A5.c.U3(context), c1978z5, this.f18062a);
            }
        } catch (Exception e13) {
            this.f17584g.b(e13, true, false);
        }
    }
}
