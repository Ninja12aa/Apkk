package Me;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import mx.openpay.android.OpCountry;

/* JADX INFO: compiled from: Openpay.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4711a;

    public c(String str, String str2, Boolean bool) {
        this(str, str2, bool, OpCountry.MX);
    }

    public c(String str, String str2, Boolean bool, OpCountry opCountry) {
        String urlProduction = bool.booleanValue() ? opCountry.getUrlProduction() : opCountry.getUrlSandbox();
        Oe.b bVarA = Oe.b.a(urlProduction, str, str2);
        bVarA.getClass();
        Oe.a aVar = null;
        try {
            Constructor declaredConstructor = Oe.c.class.getDeclaredConstructor(String.class, String.class, String.class);
            declaredConstructor.setAccessible(true);
            aVar = (Oe.a) declaredConstructor.newInstance(bVarA.f5561a, bVarA.f5562b, bVarA.f5563c);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
        }
        this.f4711a = new b(urlProduction, str);
    }
}
