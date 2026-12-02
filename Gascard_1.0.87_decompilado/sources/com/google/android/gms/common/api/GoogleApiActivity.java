package com.google.android.gms.common.api;

import B.AbstractC0025m0;
import I2.e;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import s2.b;
import u2.C1807f;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class GoogleApiActivity extends Activity implements DialogInterface.OnCancelListener {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f6527L = 0;

    /* renamed from: H, reason: collision with root package name */
    public int f6528H = 0;

    @Override // android.app.Activity
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        if (i6 == 1) {
            boolean booleanExtra = getIntent().getBooleanExtra("notify_manager", true);
            this.f6528H = 0;
            setResult(i7, intent);
            if (booleanExtra) {
                C1807f g6 = C1807f.g(this);
                if (i7 != -1) {
                    if (i7 == 0) {
                        g6.h(new b(13, null, null), getIntent().getIntExtra("failing_client_id", -1));
                    }
                } else {
                    e eVar = g6.f13532n;
                    eVar.sendMessage(eVar.obtainMessage(3));
                }
            }
        } else if (i6 == 2) {
            this.f6528H = 0;
            setResult(i7, intent);
        }
        finish();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f6528H = 0;
        setResult(0);
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        GoogleApiActivity googleApiActivity;
        super.onCreate(bundle);
        if (bundle != null) {
            this.f6528H = bundle.getInt("resolution");
        }
        if (this.f6528H != 1) {
            Bundle extras = getIntent().getExtras();
            if (extras == null) {
                Log.e("GoogleApiActivity", "Activity started without extras");
                finish();
                return;
            }
            PendingIntent pendingIntent = (PendingIntent) extras.get("pending_intent");
            Integer num = (Integer) extras.get("error_code");
            if (pendingIntent == null && num == null) {
                Log.e("GoogleApiActivity", "Activity started without resolution");
                finish();
                return;
            }
            if (pendingIntent != null) {
                try {
                    googleApiActivity = this;
                    try {
                        googleApiActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), 1, null, 0, 0, 0);
                        googleApiActivity.f6528H = 1;
                    } catch (ActivityNotFoundException e5) {
                        e = e5;
                        if (extras.getBoolean("notify_manager", true)) {
                            C1807f.g(this).h(new b(22, null, null), getIntent().getIntExtra("failing_client_id", -1));
                        } else {
                            String D4 = AbstractC0025m0.D("Activity not found while launching ", pendingIntent.toString(), ".");
                            if (Build.FINGERPRINT.contains("generic")) {
                                D4 = D4.concat(" This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.");
                            }
                            Log.e("GoogleApiActivity", D4, e);
                        }
                        googleApiActivity.f6528H = 1;
                        finish();
                    } catch (IntentSender.SendIntentException e6) {
                        e = e6;
                        Log.e("GoogleApiActivity", "Failed to launch pendingIntent", e);
                        finish();
                    }
                } catch (ActivityNotFoundException e7) {
                    e = e7;
                    googleApiActivity = this;
                } catch (IntentSender.SendIntentException e8) {
                    e = e8;
                }
            } else {
                v.g(num);
                s2.e.f12777d.d(this, num.intValue(), this);
                this.f6528H = 1;
            }
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("resolution", this.f6528H);
        super.onSaveInstanceState(bundle);
    }
}
