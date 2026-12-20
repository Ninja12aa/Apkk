package com.medallia.digital.mobilesdk;

import android.util.Pair;
import com.medallia.digital.mobilesdk.c7;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
class v0 {

    /* renamed from: a, reason: collision with root package name */
    private static final Long f24478a = 604800000L;

    static class a extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f24479a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24480b;

        a(boolean z10, String str) {
            this.f24479a = z10;
            this.f24480b = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.e("Saving local configuration storage, timestamp, clear uuid = " + this.f24479a);
            long currentTimeMillis = System.currentTimeMillis();
            String format = String.format(Locale.US, "%s/%d", "configuration", Long.valueOf(currentTimeMillis));
            c7.b().b(c7.a.LOCAL_CONFIGURATION_TIMESTAMP, currentTimeMillis);
            z3.b("Local configuration timestamp was updated to " + currentTimeMillis);
            e2.a(format, this.f24480b);
        }
    }

    static class b extends t4 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f24481a;

        b(String str) {
            this.f24481a = str;
        }

        @Override // com.medallia.digital.mobilesdk.t4
        public void a() {
            z3.e("Saving local *Property* configuration storage");
            long currentTimeMillis = System.currentTimeMillis();
            String format = String.format(Locale.US, "%s/%d", "configurationPropertyForLocale", Long.valueOf(currentTimeMillis));
            z3.b("Local *Property* configuration timestamp was updated to " + currentTimeMillis);
            e2.a(format, this.f24481a);
        }
    }

    v0() {
    }

    protected static ConfigurationContract a(File file) {
        if (file == null) {
            return null;
        }
        ConfigurationContract createConfiguration = ModelFactory.getInstance().createConfiguration(e2.e(file));
        File d10 = d();
        if (d10 != null && a(d10.getName(), file.getName())) {
            PropertyConfigurationContract createPropertyConfiguration = ModelFactory.getInstance().createPropertyConfiguration(e2.e(d10));
            if (createPropertyConfiguration != null) {
                createConfiguration.propertyConfiguration = createPropertyConfiguration;
            }
        }
        return createConfiguration;
    }

    protected static Pair<String, Boolean> b() {
        z3.e("Deleting local *Property* configuration storage");
        return e2.a("configurationPropertyForLocale");
    }

    protected static File c() {
        File d10 = e2.d("configuration");
        if (d10 == null || !d10.isDirectory() || d10.listFiles() == null || d10.listFiles().length <= 0) {
            return null;
        }
        return d10.listFiles()[0];
    }

    protected static File d() {
        File d10 = e2.d("configurationPropertyForLocale");
        if (d10 == null || !d10.isDirectory() || d10.listFiles() == null || d10.listFiles().length <= 0) {
            return null;
        }
        return d10.listFiles()[0];
    }

    protected static List<Pair<String, Boolean>> a() {
        return a(true);
    }

    protected static Pair<String, Boolean> b(String str) {
        Pair<String, Boolean> b10 = b();
        new Thread(new b(str)).start();
        return b10;
    }

    protected static List<Pair<String, Boolean>> a(String str) {
        return a(str, true);
    }

    protected static List<Pair<String, Boolean>> a(String str, boolean z10) {
        List<Pair<String, Boolean>> a10 = a(z10);
        new Thread(new a(z10, str)).start();
        return a10;
    }

    protected static List<Pair<String, Boolean>> a(boolean z10) {
        z3.e("Deleting local configuration storage, timestamp, delete uuid = " + z10);
        if (z10) {
            c7.b().b(c7.a.UUID, (String) null);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(b());
        c7.b().b(c7.a.LOCAL_CONFIGURATION_TIMESTAMP, 0L);
        arrayList.add(e2.a("configuration"));
        return arrayList;
    }

    protected static boolean a(ConfigurationContract configurationContract) {
        Long offlineConfigurationExpirationTime = configurationContract.getSdkConfiguration().getMedalliaDigitalBrain().getOfflineConfigurationExpirationTime();
        if (offlineConfigurationExpirationTime == null) {
            offlineConfigurationExpirationTime = f24478a;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return offlineConfigurationExpirationTime.longValue() < currentTimeMillis - c7.b().a(c7.a.LOCAL_CONFIGURATION_TIMESTAMP, currentTimeMillis);
    }

    protected static boolean a(File file, ConfigurationContract configurationContract) {
        return (configurationContract == null || file == null || configurationContract.getSdkConfiguration() == null || configurationContract.getSdkConfiguration().getMedalliaDigitalBrain() == null) ? false : true;
    }

    private static boolean a(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        return Long.parseLong(str) > Long.parseLong(str2);
    }
}
