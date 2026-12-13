package com.google.android.gms.common.internal;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.InterfaceC0553l;

/* loaded from: classes.dex */
public final class x implements DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10205a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f10206b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10207c;

    public /* synthetic */ x(Intent intent, Object obj, int i9) {
        this.f10205a = i9;
        this.f10206b = intent;
        this.f10207c = obj;
    }

    public final void a() {
        switch (this.f10205a) {
            case 0:
                Intent intent = this.f10206b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f10207c).startActivityForResult(intent, 2);
                    break;
                }
                break;
            default:
                Intent intent2 = this.f10206b;
                if (intent2 != null) {
                    ((InterfaceC0553l) this.f10207c).startActivityForResult(intent2, 2);
                    break;
                }
                break;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i9) {
        try {
            try {
                a();
            } catch (ActivityNotFoundException e9) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e9);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }
}
