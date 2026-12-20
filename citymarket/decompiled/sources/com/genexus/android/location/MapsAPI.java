package com.genexus.android.location;

import com.genexus.android.core.externalapi.h;
import com.genexus.android.location.MapsAPI;
import g3.q;
import h4.d;
import i2.b0;
import java.util.ArrayList;
import java.util.List;
import r3.b;
import r3.l;
import u3.g0;
import x2.m;
import x3.s;

/* loaded from: classes.dex */
public class MapsAPI extends LocationApiBase {
    private static final String METHOD_CALCULATE_DIRECTIONS = "CalculateDirections";
    private static final String METHOD_REQUEST_TEMPORARY_FULL = "RequestTemporaryFullAccuracy";
    public static final String OBJECT_NAME = "GeneXus.Common.Maps";
    private static final String PROPERTY_AUTHORIZED_ACCURACY = "AuthorizedAccuracy";
    private m mCurrentAction;
    private final h.d mMethodCalculateDirectionHandler;
    private final h.d mMethodRequestTemporaryFullAccuracyHandler;
    private final h.d mPropertyAuthorizedAccuracyHandler;

    public MapsAPI(m mVar) {
        super(d.MAPS, mVar);
        this.mCurrentAction = null;
        h.d dVar = new h.d() { // from class: q5.c0
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$0;
                lambda$new$0 = MapsAPI.this.lambda$new$0(list);
                return lambda$new$0;
            }
        };
        this.mMethodCalculateDirectionHandler = dVar;
        h.d dVar2 = new h.d() { // from class: q5.d0
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$3;
                lambda$new$3 = MapsAPI.this.lambda$new$3(list);
                return lambda$new$3;
            }
        };
        this.mMethodRequestTemporaryFullAccuracyHandler = dVar2;
        h.d dVar3 = new h.d() { // from class: q5.e0
            @Override // com.genexus.android.core.externalapi.h.d
            public final com.genexus.android.core.externalapi.m invoke(List list) {
                com.genexus.android.core.externalapi.m lambda$new$4;
                lambda$new$4 = MapsAPI.lambda$new$4(list);
                return lambda$new$4;
            }
        };
        this.mPropertyAuthorizedAccuracyHandler = dVar3;
        addMethodHandler(METHOD_CALCULATE_DIRECTIONS, 1, dVar);
        addMethodHandler(METHOD_CALCULATE_DIRECTIONS, 2, dVar);
        addMethodHandler(METHOD_CALCULATE_DIRECTIONS, 4, dVar);
        addMethodHandler(METHOD_REQUEST_TEMPORARY_FULL, 1, dVar2);
        addReadonlyPropertyHandler(PROPERTY_AUTHORIZED_ACCURACY, dVar3);
    }

    private Void continueBackgroundLocationAction(boolean z10) {
        m mVar = this.mCurrentAction;
        if (mVar == null) {
            return null;
        }
        mVar.Y(q.b.t(z10));
        x2.d.o(getActivity(), true, this.mCurrentAction);
        this.mCurrentAction = null;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$0(List list) {
        String str;
        String str2;
        String str3;
        String str4;
        b b10;
        ArrayList arrayList = new ArrayList();
        boolean z10 = false;
        if (list.size() == 1) {
            b bVar = (b) list.get(0);
            str2 = bVar.k("sourceLocation");
            str3 = bVar.k("destinationLocation");
            String k10 = bVar.k("transportType");
            z10 = bVar.e0("requestAlternateRoutes", false);
            l lVar = (l) bVar.o0(l.class, "waypoints");
            if (lVar != null) {
                arrayList.addAll(lVar);
            }
            str = k10;
        } else {
            str = "";
            if (list.size() >= 2) {
                str2 = (String) list.get(0);
                str3 = (String) list.get(1);
            } else {
                str2 = "";
                str3 = str2;
            }
            if (list.size() == 4) {
                str = (String) list.get(2);
                str4 = str3;
                z10 = Boolean.parseBoolean((String) list.get(3));
                b10 = g0.f34466k.b(getActivity(), str2, str4, arrayList, str, Boolean.valueOf(z10));
                if (b10 == null) {
                    b10 = r3.d.e();
                }
                return com.genexus.android.core.externalapi.m.i(b10);
            }
        }
        str4 = str3;
        b10 = g0.f34466k.b(getActivity(), str2, str4, arrayList, str, Boolean.valueOf(z10));
        if (b10 == null) {
        }
        return com.genexus.android.core.externalapi.m.i(b10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$new$1() {
        return continueBackgroundLocationAction(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void lambda$new$2() {
        return continueBackgroundLocationAction(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$3(List list) {
        String obj = list.get(0).toString();
        this.mCurrentAction = getAction();
        b0 b0Var = new b0(getActivity(), null, g0.f34464i.B());
        b0Var.e(true);
        b0Var.i(obj);
        b0Var.j(new s() { // from class: q5.f0
            @Override // x3.s
            public final Object run() {
                Void lambda$new$1;
                lambda$new$1 = MapsAPI.this.lambda$new$1();
                return lambda$new$1;
            }
        });
        b0Var.g(new s() { // from class: q5.g0
            @Override // x3.s
            public final Object run() {
                Void lambda$new$2;
                lambda$new$2 = MapsAPI.this.lambda$new$2();
                return lambda$new$2;
            }
        });
        b0Var.b();
        return com.genexus.android.core.externalapi.m.f7137g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.genexus.android.core.externalapi.m lambda$new$4(List list) {
        return com.genexus.android.core.externalapi.m.i(Integer.valueOf(i2.m.a()));
    }
}
