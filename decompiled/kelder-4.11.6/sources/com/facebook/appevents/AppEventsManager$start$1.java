package com.facebook.appevents;

import H1.u;
import N1.C0176q;
import N1.C0178t;
import N1.EnumC0174o;
import N1.InterfaceC0180v;
import com.facebook.appevents.aam.MetadataIndexer;
import com.facebook.appevents.cloudbridge.AppEventsCAPIManager;
import com.facebook.appevents.eventdeactivation.EventDeactivationManager;
import com.facebook.appevents.gps.ara.GpsAraTriggersManager;
import com.facebook.appevents.gps.pa.PACustomAudienceClient;
import com.facebook.appevents.gps.topics.GpsTopicsManager;
import com.facebook.appevents.iap.InAppPurchaseManager;
import com.facebook.appevents.integrity.BannedParamManager;
import com.facebook.appevents.integrity.BlocklistEventsManager;
import com.facebook.appevents.integrity.MACARuleMatchingManager;
import com.facebook.appevents.integrity.ProtectedModeManager;
import com.facebook.appevents.integrity.RedactedEventsManager;
import com.facebook.appevents.integrity.SensitiveParamsManager;
import com.facebook.appevents.integrity.StdParamsEnforcementManager;
import com.facebook.appevents.integrity.VVPManager;
import com.facebook.appevents.ml.ModelManager;
import com.facebook.appevents.restrictivedatafilter.RestrictiveDataManager;

/* loaded from: classes.dex */
public final class AppEventsManager$start$1 implements InterfaceC0180v {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$0(boolean z2) {
        if (z2) {
            MetadataIndexer.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$1(boolean z2) {
        if (z2) {
            RestrictiveDataManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$10(boolean z2) {
        if (z2) {
            RedactedEventsManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$11(boolean z2) {
        if (z2) {
            SensitiveParamsManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$12(boolean z2) {
        if (z2) {
            AppEventsCAPIManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$13(boolean z2) {
        if (z2) {
            GpsAraTriggersManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$14(boolean z2) {
        if (z2) {
            PACustomAudienceClient.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$15(boolean z2) {
        if (z2) {
            GpsTopicsManager.enableTopicsObservation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$16(boolean z2) {
        if (z2) {
            VVPManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$2(boolean z2) {
        if (z2) {
            ModelManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$3(boolean z2) {
        if (z2) {
            EventDeactivationManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$4(boolean z2) {
        if (z2) {
            BannedParamManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$5(boolean z2) {
        if (z2) {
            InAppPurchaseManager.enableAutoLogging();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$6(boolean z2) {
        if (z2) {
            StdParamsEnforcementManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$7(boolean z2) {
        if (z2) {
            ProtectedModeManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$8(boolean z2) {
        if (z2) {
            MACARuleMatchingManager.enable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onSuccess$lambda$9(boolean z2) {
        if (z2) {
            BlocklistEventsManager.enable();
        }
    }

    @Override // N1.InterfaceC0180v
    public void onError() {
    }

    @Override // N1.InterfaceC0180v
    public void onSuccess(C0178t c0178t) {
        C0176q.a(new u(12), EnumC0174o.AAM);
        C0176q.a(new u(27), EnumC0174o.RestrictiveDataFiltering);
        C0176q.a(new u(28), EnumC0174o.PrivacyProtection);
        C0176q.a(new u(13), EnumC0174o.EventDeactivation);
        C0176q.a(new u(14), EnumC0174o.BannedParamFiltering);
        C0176q.a(new u(15), EnumC0174o.IapLogging);
        C0176q.a(new u(16), EnumC0174o.StdParamEnforcement);
        C0176q.a(new u(17), EnumC0174o.ProtectedMode);
        C0176q.a(new u(18), EnumC0174o.MACARuleMatching);
        C0176q.a(new u(19), EnumC0174o.BlocklistEvents);
        C0176q.a(new u(20), EnumC0174o.FilterRedactedEvents);
        C0176q.a(new u(21), EnumC0174o.FilterSensitiveParams);
        C0176q.a(new u(22), EnumC0174o.CloudBridge);
        C0176q.a(new u(23), EnumC0174o.GPSARATriggers);
        C0176q.a(new u(24), EnumC0174o.GPSPACAProcessing);
        C0176q.a(new u(25), EnumC0174o.GPSTopicsObservation);
        C0176q.a(new u(26), EnumC0174o.VVP);
    }
}
