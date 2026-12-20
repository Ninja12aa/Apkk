package com.usdk.android;

import W5.C1246k;
import W5.InterfaceC1241f;
import W5.InterfaceC1242g;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p227o5.C3127d;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;

/* JADX INFO: loaded from: classes3.dex */
public class K extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f26069a;

    public class a implements InterfaceC1242g<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f26070a;

        public a(Context context) {
            this.f26070a = context;
        }

        @Override // W5.InterfaceC1242g
        public final void onSuccess(Void r10) {
            Log.d("3DSv2SDK", "Successfully started retriever");
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.google.android.gms.auth.api.phone.SMS_RETRIEVED");
            int i10 = Build.VERSION.SDK_INT;
            K k10 = K.this;
            Context context = this.f26070a;
            if (i10 >= 33) {
                context.registerReceiver(k10, intentFilter, 2);
            } else {
                context.registerReceiver(k10, intentFilter);
            }
        }
    }

    public class b implements InterfaceC1241f {
        public b(K k10) {
        }

        @Override // W5.InterfaceC1241f
        public final void onFailure(@NonNull Exception exc) {
            Log.e("3DSv2SDK", "Failed to start retriever", exc);
        }
    }

    public interface c {
        void a();

        void a(String str);
    }

    public K(c cVar) {
        this.f26069a = cVar;
    }

    public final void a(Context context) {
        final E5.b bVar = new E5.b(context);
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q(bVar) { // from class: E5.k

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final b f1668a;

            {
                this.f1668a = bVar;
            }

            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar2, C1246k c1246k) {
                ((g) ((j) bVar2).y()).q0(new c(this.f1668a, c1246k));
            }
        };
        aVarA.f35177c = new C3127d[]{E5.d.f1663a};
        W5.K kH = bVar.h(1, aVarA.a());
        kH.e(new a(context));
        kH.c(new b(this));
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        c cVar;
        String strGroup;
        if (!"com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) || (cVar = this.f26069a) == null) {
            return;
        }
        Bundle extras = intent.getExtras();
        int i10 = ((Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")).f17122a;
        if (i10 != 0) {
            if (i10 != 15) {
                return;
            }
            cVar.a();
            return;
        }
        String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
        Pattern[] patternArr = {Pattern.compile("Please enter (\\w+)"), Pattern.compile("G-(\\w+)"), Pattern.compile("^(\\w+) is"), Pattern.compile(": *(\\w+)"), Pattern.compile("is *(\\w+)")};
        for (int i11 = 0; i11 < 5; i11++) {
            Matcher matcher = patternArr[i11].matcher(str);
            if (matcher.find()) {
                strGroup = matcher.group(1);
                cVar.a(strGroup);
            }
        }
        strGroup = null;
        cVar.a(strGroup);
    }
}
