package f3;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.SystemClock;
import android.util.Base64;
import android.view.SurfaceControl;
import androidx.core.app.FrameMetricsAggregator;
import com.google.android.libraries.barhopper.RecognitionOptions;
import com.google.crypto.tink.shaded.protobuf.AbstractC0880h;
import com.google.crypto.tink.shaded.protobuf.C0888p;
import e3.AbstractC0924c;
import io.sentry.B1;
import io.sentry.C1174q;
import io.sentry.ITransaction;
import io.sentry.L;
import io.sentry.Scope;
import io.sentry.Sentry;
import io.sentry.SentryDateProvider;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.transport.ICurrentDateProvider;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import l2.AbstractC1382a;
import q2.C1567k;
import q3.C1568A;
import q3.C1576c0;
import q3.J;
import q3.P;
import q3.X0;
import q3.c1;
import s3.C1668a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p implements l3.b, i2.f, L, io.sentry.util.f, Sentry.OptionsConfiguration, Scope.IWithSession, ICurrentDateProvider, B1 {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f7468H;

    public /* synthetic */ p(int i6) {
        this.f7468H = i6;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo e(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* bridge */ /* synthetic */ SurfaceControl.Transaction h(Object obj) {
        return (SurfaceControl.Transaction) obj;
    }

    @Override // io.sentry.B1
    public void a(ITransaction iTransaction) {
        int i6 = ActivityLifecycleIntegration.f8825p0;
        io.sentry.android.core.performance.g.c().f9390o0 = iTransaction.r();
    }

    @Override // i2.f, K.a
    public Object apply(Object obj) {
        byte[] decode;
        boolean z3;
        switch (this.f7468H) {
            case u0.j.STRING_SET_FIELD_NUMBER /* 6 */:
                Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rawQuery.moveToNext()) {
                        C1567k a6 = b2.i.a();
                        a6.G(rawQuery.getString(1));
                        a6.f12440Q = AbstractC1382a.b(rawQuery.getInt(2));
                        String string = rawQuery.getString(3);
                        if (string == null) {
                            decode = null;
                        } else {
                            decode = Base64.decode(string, 0);
                        }
                        a6.f12439M = decode;
                        arrayList.add(a6.g());
                    }
                    return arrayList;
                } finally {
                    rawQuery.close();
                }
            default:
                if (((Cursor) obj).getCount() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
        }
    }

    @Override // io.sentry.transport.ICurrentDateProvider
    public long b() {
        return SystemClock.uptimeMillis();
    }

    @Override // l3.b
    public AbstractC0924c c(l3.q qVar) {
        switch (this.f7468H) {
            case 0:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    try {
                        C1568A D4 = C1568A.D((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (D4.B() == 0) {
                            int size = D4.z().size();
                            if (size != 16 && size != 24 && size != 32) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size)));
                            }
                            int y2 = D4.A().y();
                            if (y2 != 12 && y2 != 16) {
                                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(y2)));
                            }
                            o oVar = new o(size, y2, 16, r.a((X0) qVar.f11528X));
                            e3.m mVar = new e3.m(2);
                            mVar.f7338Q = null;
                            mVar.f7336L = null;
                            mVar.f7337M = oVar;
                            mVar.f7338Q = new C1174q(C1668a.a(D4.z().h()));
                            mVar.f7336L = (Integer) qVar.f11529Y;
                            return mVar.v();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused) {
                        throw new GeneralSecurityException("Parsing AesEaxcKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
            case 1:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    try {
                        J B6 = J.B((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (B6.z() == 0) {
                            int size2 = B6.y().size();
                            if (size2 != 16 && size2 != 24 && size2 != 32) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(size2)));
                            }
                            t tVar = new t(size2, 12, 16, v.a((X0) qVar.f11528X));
                            e3.m mVar2 = new e3.m(3);
                            mVar2.f7338Q = null;
                            mVar2.f7336L = null;
                            mVar2.f7337M = tVar;
                            mVar2.f7338Q = new C1174q(C1668a.a(B6.y().h()));
                            mVar2.f7336L = (Integer) qVar.f11529Y;
                            return mVar2.w();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused2) {
                        throw new GeneralSecurityException("Parsing AesGcmKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmParameters.parseParameters");
            case 2:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    try {
                        P B7 = P.B((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (B7.z() == 0) {
                            int size3 = B7.y().size();
                            if (size3 != 16 && size3 != 32) {
                                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(size3)));
                            }
                            x xVar = new x(size3, z.a((X0) qVar.f11528X));
                            e3.m mVar3 = new e3.m(4);
                            mVar3.f7338Q = null;
                            mVar3.f7336L = null;
                            mVar3.f7337M = xVar;
                            mVar3.f7338Q = new C1174q(C1668a.a(B7.y().h()));
                            mVar3.f7336L = (Integer) qVar.f11529Y;
                            return mVar3.x();
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused3) {
                        throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
            case 3:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    try {
                        C1576c0 B8 = C1576c0.B((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (B8.z() == 0) {
                            return C0940A.b(AbstractC0943D.a((X0) qVar.f11528X), new C1174q(C1668a.a(B8.y().h())), (Integer) qVar.f11529Y);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused4) {
                        throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
            default:
                if (((String) qVar.f11524H).equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    try {
                        c1 B9 = c1.B((AbstractC0880h) qVar.f11526M, C0888p.a());
                        if (B9.z() == 0) {
                            return C0945F.b(AbstractC0948I.a((X0) qVar.f11528X), new C1174q(C1668a.a(B9.y().h())), (Integer) qVar.f11529Y);
                        }
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    } catch (com.google.crypto.tink.shaded.protobuf.G unused5) {
                        throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
                    }
                }
                throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
        }
    }

    @Override // io.sentry.Sentry.OptionsConfiguration
    public void configure(SentryOptions sentryOptions) {
        Sentry.e(sentryOptions);
    }

    public Object d(Context context) {
        String string;
        switch (this.f7468H) {
            case 22:
                return io.sentry.android.core.P.b(context);
            case 23:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                } catch (Throwable unused) {
                    return null;
                }
            case 24:
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i6 = applicationInfo.labelRes;
                    if (i6 == 0) {
                        CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                        if (charSequence != null) {
                            string = charSequence.toString();
                        } else {
                            string = context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                        }
                    } else {
                        string = context.getString(i6);
                    }
                    return string;
                } catch (Throwable unused2) {
                    return null;
                }
            case 25:
                return io.sentry.android.core.P.a(context);
            default:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF);
                } catch (Throwable unused3) {
                    return null;
                }
        }
    }

    @Override // io.sentry.util.f
    public Object f() {
        SentryDateProvider lambda$new$3;
        switch (this.f7468H) {
            case 13:
                return SentryOptions.empty();
            case 14:
                return SentryOptions.empty();
            case 15:
            case RecognitionOptions.DATA_MATRIX /* 16 */:
            case 18:
            default:
                try {
                    return Build.MODEL.split(" ", -1)[0];
                } catch (Throwable unused) {
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    return null;
                }
            case 17:
                lambda$new$3 = SentryOptions.lambda$new$3();
                return lambda$new$3;
            case 19:
                return new FrameMetricsAggregator();
        }
    }

    @Override // io.sentry.L
    public Object g() {
        return null;
    }

    @Override // io.sentry.Scope.IWithSession
    public void accept(Session session) {
    }
}
