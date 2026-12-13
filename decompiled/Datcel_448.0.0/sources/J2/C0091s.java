package J2;

import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.util.HashMap;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;

/* renamed from: J2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0091s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0091s f3615a = new C0091s();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f3616b = new HashMap();

    public static final void a(InterfaceC0089p interfaceC0089p, EnumC0090q feature) {
        kotlin.jvm.internal.k.f(feature, "feature");
        AbstractC0093u.c(new r(interfaceC0089p, feature));
    }

    public static final boolean b(EnumC0090q feature) {
        boolean z8;
        kotlin.jvm.internal.k.f(feature, "feature");
        boolean z9 = false;
        if (EnumC0090q.Unknown != feature) {
            if (EnumC0090q.Core != feature) {
                String string = q2.s.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString("FBSDKFeature" + feature, null);
                if (string == null || !string.equals("18.1.3")) {
                    int i9 = feature.f3612a;
                    EnumC0090q a2 = (i9 & 255) > 0 ? AbstractC0082i.a(i9 & (-256)) : (65280 & i9) > 0 ? AbstractC0082i.a(i9 & (-65536)) : (16711680 & i9) > 0 ? AbstractC0082i.a(i9 & (-16777216)) : AbstractC0082i.a(0);
                    if (a2 == feature) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            case 10:
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            case 18:
                            case 19:
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 37:
                            case 38:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                                break;
                            case 34:
                            case 35:
                            case 36:
                            case 40:
                            default:
                                z9 = true;
                                break;
                        }
                        return AbstractC0093u.b("FBSDKFeature" + feature, q2.s.b(), z9);
                    }
                    if (b(a2)) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                            case 10:
                            case ModuleDescriptor.MODULE_VERSION /* 11 */:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                            case 18:
                            case 19:
                            case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 37:
                            case 38:
                            case 39:
                            case 41:
                            case 42:
                            case 43:
                                z8 = false;
                                break;
                            case 34:
                            case 35:
                            case 36:
                            case 40:
                            default:
                                z8 = true;
                                break;
                        }
                        if (AbstractC0093u.b("FBSDKFeature" + feature, q2.s.b(), z8)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
