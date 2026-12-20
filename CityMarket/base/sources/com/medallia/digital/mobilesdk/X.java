package com.medallia.digital.mobilesdk;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Long f24427a = 604800000L;

    public class a extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24428a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24429b;

        public a(boolean z10, String str) {
            this.f24428a = z10;
            this.f24429b = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.e("Saving local configuration storage, timestamp, clear uuid = " + this.f24428a);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Locale locale = Locale.US;
            String strJ = E.z.j(jCurrentTimeMillis, "configuration/");
            C2638z3.b().b(C2638z3.a.LOCAL_CONFIGURATION_TIMESTAMP, jCurrentTimeMillis);
            J1.b(E.z.j(jCurrentTimeMillis, "Local configuration timestamp was updated to "));
            L0.a(strJ, this.f24429b);
        }
    }

    public class b extends RunnableC2573n2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24430a;

        public b(String str) {
            this.f24430a = str;
        }

        @Override // com.medallia.digital.mobilesdk.RunnableC2573n2
        public void a() {
            J1.e("Saving local *Property* configuration storage");
            long jCurrentTimeMillis = System.currentTimeMillis();
            Locale locale = Locale.US;
            String strJ = E.z.j(jCurrentTimeMillis, "configurationPropertyForLocale/");
            J1.b(E.z.j(jCurrentTimeMillis, "Local *Property* configuration timestamp was updated to "));
            L0.a(strJ, this.f24430a);
        }
    }

    public static ConfigurationContract a(File file) {
        if (file == null) {
            return null;
        }
        ConfigurationContract configurationContractCreateConfiguration = ModelFactory.getInstance().createConfiguration(L0.e(file));
        File fileD = d();
        if (fileD != null && a(fileD.getName(), file.getName())) {
            PropertyConfigurationContract propertyConfigurationContractCreatePropertyConfiguration = ModelFactory.getInstance().createPropertyConfiguration(L0.e(fileD));
            if (propertyConfigurationContractCreatePropertyConfiguration != null) {
                configurationContractCreateConfiguration.propertyConfiguration = propertyConfigurationContractCreatePropertyConfiguration;
            }
        }
        return configurationContractCreateConfiguration;
    }

    public static List<Pair<String, Boolean>> a() {
        return a(true);
    }

    public static List<Pair<String, Boolean>> a(String str) {
        return a(str, true);
    }

    public static List<Pair<String, Boolean>> a(String str, boolean z10) {
        List<Pair<String, Boolean>> listA = a(z10);
        new Thread(new a(z10, str)).start();
        return listA;
    }

    public static List<Pair<String, Boolean>> a(boolean z10) {
        J1.e("Deleting local configuration storage, timestamp, delete uuid = " + z10);
        if (z10) {
            C2638z3.b().b(C2638z3.a.UUID, (String) null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(b());
        C2638z3.b().b(C2638z3.a.LOCAL_CONFIGURATION_TIMESTAMP, 0L);
        arrayList.add(L0.a("configuration"));
        return arrayList;
    }

    public static boolean a(ConfigurationContract configurationContract) {
        Long offlineConfigurationExpirationTime = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getOfflineConfigurationExpirationTime();
        if (offlineConfigurationExpirationTime == null) {
            offlineConfigurationExpirationTime = f24427a;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return offlineConfigurationExpirationTime.longValue() < jCurrentTimeMillis - C2638z3.b().a(C2638z3.a.LOCAL_CONFIGURATION_TIMESTAMP, jCurrentTimeMillis);
    }

    public static boolean a(File file, ConfigurationContract configurationContract) {
        return (configurationContract == null || file == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) ? false : true;
    }

    private static boolean a(String str, String str2) {
        if (str != null && str2 != null) {
            if (Long.parseLong(str) > Long.parseLong(str2)) {
                return true;
            }
        }
        return false;
    }

    public static Pair<String, Boolean> b() {
        J1.e("Deleting local *Property* configuration storage");
        return L0.a("configurationPropertyForLocale");
    }

    public static Pair<String, Boolean> b(String str) {
        Pair<String, Boolean> pairB = b();
        new Thread(new b(str)).start();
        return pairB;
    }

    public static File c() {
        File fileD = L0.d("configuration");
        if (fileD == null || !fileD.isDirectory() || fileD.listFiles() == null || fileD.listFiles().length <= 0) {
            return null;
        }
        return fileD.listFiles()[0];
    }

    public static File d() {
        File fileD = L0.d("configurationPropertyForLocale");
        if (fileD == null || !fileD.isDirectory() || fileD.listFiles() == null || fileD.listFiles().length <= 0) {
            return null;
        }
        return fileD.listFiles()[0];
    }
}
