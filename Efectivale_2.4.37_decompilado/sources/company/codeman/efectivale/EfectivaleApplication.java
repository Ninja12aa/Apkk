package company.codeman.efectivale;

import android.app.Activity;
import android.app.Application;
import android.security.KeyPairGeneratorSpec;
import b5.e;
import b5.f;
import com.onesignal.OneSignal;
import company.codeman.efectivale.base.DataUser;
import company.codeman.efectivale.injectors.ApplicationComponent;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;
import v4.a;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class EfectivaleApplication extends Application {

    /* renamed from: i, reason: collision with root package name */
    private static EfectivaleApplication f11155i;

    /* renamed from: j, reason: collision with root package name */
    private static ApplicationComponent f11156j;

    /* renamed from: b, reason: collision with root package name */
    protected KeyStore f11157b;

    /* renamed from: e, reason: collision with root package name */
    private DataUser f11158e;

    /* renamed from: f, reason: collision with root package name */
    private f f11159f;

    /* renamed from: g, reason: collision with root package name */
    private e f11160g;

    /* renamed from: h, reason: collision with root package name */
    private Activity f11161h;

    private void a() {
        try {
            if (!this.f11157b.containsAlias("Efectivale")) {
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
        return f11156j;
    }

    public static EfectivaleApplication d() {
        return f11155i;
    }

    private static void f(EfectivaleApplication efectivaleApplication) {
        f11156j = a.a().a(new company.codeman.efectivale.injectors.components.a(efectivaleApplication)).b();
    }

    public DataUser c() {
        if (this.f11159f.c("KEY_DATA_USER")) {
            return (DataUser) d().e().e("KEY_DATA_USER", DataUser.CREATOR);
        }
        return null;
    }

    public f e() {
        return this.f11159f;
    }

    public void g(Activity activity) {
        this.f11161h = activity;
    }

    public void h(DataUser dataUser) {
        this.f11158e = dataUser;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        f11155i = this;
        OneSignal.initWithContext(this);
        this.f11160g = new e(this);
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f11157b = keyStore;
            keyStore.load(null);
            a();
        } catch (Exception unused) {
        }
        this.f11159f = new f(this);
        f(this);
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        this.f11161h = null;
    }
}
