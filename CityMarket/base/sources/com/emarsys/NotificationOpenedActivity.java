package com.emarsys;

import W3.a;
import W3.b;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.emarsys.common.feature.InnerFeature;
import com.google.firebase.crashlytics.internal.common.A;
import com.huawei.hms.support.api.entity.core.CommonCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import p161k2.c;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p192m2.d;
import p193m3.j;
import p290s4.g;

/* JADX INFO: compiled from: NotificationOpenedActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/NotificationOpenedActivity;", "Landroid/app/Activity;", "<init>", "()V", "configLoader", "Lcom/emarsys/config/ConfigLoader;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "processIntent", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NotificationOpenedActivity extends Activity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f16960a = new d();

    /* JADX WARN: Code duplicated, block: B:9:0x0050  */
    public final void a() throws JSONException {
        int i10 = 14;
        if (getIntent() != null) {
            a.f8827b.getClass();
            if (a.C0119a.f8829b != null) {
                G2.a.f2408a.getClass();
                if (G2.a.C0032a.f2410b != null) {
                    Intent intent = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                    Context applicationContext = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    p194m4.d commandFactory = new p194m4.d(applicationContext);
                    g gVar = g.f35766a;
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    Intrinsics.checkNotNullParameter(commandFactory, "commandFactory");
                    ((j) b.a()).f33307f.f3391a.a(new A(i10, commandFactory, intent));
                } else {
                    Application application = getApplication();
                    Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
                    this.f16960a.getClass();
                    c.g(d.a(application).a());
                    I2.a.b(InnerFeature.APP_EVENT_CACHE);
                    Intent intent2 = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
                    Context applicationContext2 = getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    p194m4.d commandFactory2 = new p194m4.d(applicationContext2);
                    g gVar2 = g.f35766a;
                    Intrinsics.checkNotNullParameter(intent2, "intent");
                    Intrinsics.checkNotNullParameter(commandFactory2, "commandFactory");
                    ((j) b.a()).f33307f.f3391a.a(new A(i10, commandFactory2, intent2));
                }
            } else {
                Application application2 = getApplication();
                Intrinsics.checkNotNullExpressionValue(application2, "getApplication(...)");
                this.f16960a.getClass();
                c.g(d.a(application2).a());
                I2.a.b(InnerFeature.APP_EVENT_CACHE);
                Intent intent3 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent3, "getIntent(...)");
                Context applicationContext3 = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                p194m4.d commandFactory3 = new p194m4.d(applicationContext3);
                g gVar3 = g.f35766a;
                Intrinsics.checkNotNullParameter(intent3, "intent");
                Intrinsics.checkNotNullParameter(commandFactory3, "commandFactory");
                ((j) b.a()).f33307f.f3391a.a(new A(i10, commandFactory3, intent3));
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(@Nullable Bundle savedInstanceState) throws JSONException {
        super.onCreate(savedInstanceState);
        a();
    }

    @Override // android.app.Activity
    public final void onNewIntent(@Nullable Intent intent) throws JSONException {
        super.onNewIntent(intent);
        a();
    }
}
