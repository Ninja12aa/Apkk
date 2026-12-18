package company.codeman.efectivale;

import android.app.Activity;
import android.app.Application;
import android.security.KeyPairGeneratorSpec;
import b5.e;
import b5.g;
import b5.h;
import com.onesignal.OneSignal;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.injectors.ApplicationComponent;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;
import v4.a;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class EfectivaleApplication extends Application {

    /* renamed from: i, reason: collision with root package name */
    private static EfectivaleApplication f11156i;

    /* renamed from: j, reason: collision with root package name */
    private static ApplicationComponent f11157j;

    /* renamed from: b, reason: collision with root package name */
    protected KeyStore f11158b;

    /* renamed from: e, reason: collision with root package name */
    private DataUser f11159e;

    /* renamed from: f, reason: collision with root package name */
    private h f11160f;

    /* renamed from: g, reason: collision with root package name */
    private e f11161g;

    /* renamed from: h, reason: collision with root package name */
    private Activity f11162h;

    private void a() {
        try {
            if (!this.f11158b.containsAlias("Efectivale")) {
                Calendar calendar = Calendar.getInstance();
                Calendar calendar2 = Calendar.getInstance();
                calendar2.add(1, 10);
                KeyPairGeneratorSpec build = new KeyPairGeneratorSpec.Builder(this).setAlias("Efectivale").setSubject(new X500Principal("CN=com.armit.Efectivale, O=Efectivale")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                keyPairGenerator.initialize(build);
                keyPairGenerator.generateKeyPair();
            }
        } catch (Exception unused) {
        }
    }

    public static ApplicationComponent b() {
        return f11157j;
    }

    public static EfectivaleApplication d() {
        return f11156i;
    }

    private static void f(EfectivaleApplication efectivaleApplication) {
        f11157j = a.a().a(new company.codeman.efectivale.injectors.components.a(efectivaleApplication)).b();
    }

    public DataUser c() {
        if (this.f11160f.c("KEY_DATA_USER")) {
            return (DataUser) d().e().e("KEY_DATA_USER", DataUser.CREATOR);
        }
        return null;
    }

    public h e() {
        return this.f11160f;
    }

    public void g(Activity activity) {
        this.f11162h = activity;
    }

    public void h(DataUser dataUser) {
        this.f11159e = dataUser;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f11156i = this;
        OneSignal.initWithContext(this);
        g.c(this);
        this.f11161g = new e(this);
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f11158b = keyStore;
            keyStore.load(null);
            a();
        } catch (Exception unused) {
        }
        this.f11160f = new h(this);
        f(this);
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        this.f11162h = null;
    }
}
