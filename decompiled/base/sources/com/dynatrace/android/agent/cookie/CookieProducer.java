package com.dynatrace.android.agent.cookie;

import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.data.Session;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class CookieProducer {
    /* JADX INFO: Access modifiers changed from: package-private */
    public String createAdkCookie(Session session, String str) {
        return session.visitorId + "_" + session.sessionId + "-" + session.sequenceNumber + "_" + str + "_m";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String createAdkSettingsCookie(Session session) {
        StringBuilder sb = new StringBuilder("v_4_ol_");
        if (!session.isConfigurationApplied()) {
            sb.append("2");
        } else if (!session.isActive()) {
            sb.append("1");
        } else {
            sb.append("0_mul_");
            sb.append(session.multiplicity);
        }
        sb.append("_prv_");
        int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[session.getPrivacyRules().getPrivacySettings().getDataCollectionLevel().ordinal()];
        if (i == 1) {
            sb.append("3");
        } else if (i == 2) {
            sb.append("4");
        } else {
            sb.append("2");
        }
        return sb.toString();
    }

    /* renamed from: com.dynatrace.android.agent.cookie.CookieProducer$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel;

        static {
            int[] iArr = new int[DataCollectionLevel.values().length];
            $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel = iArr;
            try {
                iArr[DataCollectionLevel.PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[DataCollectionLevel.USER_BEHAVIOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$conf$DataCollectionLevel[DataCollectionLevel.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String createDtCookie(long j, int i) {
        return j + "_" + i;
    }
}
