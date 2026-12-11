package l4;

import android.app.Application;
import android.content.Context;
import com.facebook.appevents.AppEventsConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigInteger;
import java.util.ArrayList;

/* renamed from: l4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1560b {

    /* renamed from: a, reason: collision with root package name */
    public final Application f10712a;

    /* renamed from: b, reason: collision with root package name */
    public String f10713b = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    /* renamed from: c, reason: collision with root package name */
    public String f10714c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;

    /* renamed from: d, reason: collision with root package name */
    public String[] f10715d = {FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING};

    /* renamed from: e, reason: collision with root package name */
    public BigInteger f10716e = new BigInteger(AppEventsConstants.EVENT_PARAM_VALUE_NO);

    /* renamed from: f, reason: collision with root package name */
    public final int f10717f = 15;

    /* renamed from: g, reason: collision with root package name */
    public final int f10718g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f10719h = true;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10720i = true;
    public final boolean j = true;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f10721k;

    public C1560b(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.f10712a = (Application) context.getApplicationContext();
        this.f10721k = new ArrayList();
    }
}
