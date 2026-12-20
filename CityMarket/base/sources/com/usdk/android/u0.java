package com.usdk.android;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f26327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<String> f26328b;

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<Attribute> f26329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f26330b;

        public a(List<Attribute> list, c cVar) {
            this.f26329a = list;
            this.f26330b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            G g10 = ((F) this.f26330b).f26050a;
            g10.f26055e.f26116d = new X(g10.f26052b, this.f26329a);
            g10.f26055e.f26117e = UsdkThreeDS2ServiceImpl.InitializationState.INITIALIZED;
            Charset charset = UsdkThreeDS2ServiceImpl.f26111h;
            Log.d("UsdkThreeDS2ServiceImpl", "3DS SDK initialized successfully");
            E e10 = (E) g10.f26054d;
            e10.getClass();
            UsdkThreeDS2ServiceImpl usdkThreeDS2ServiceImpl = e10.f26049a;
            usdkThreeDS2ServiceImpl.getClass();
            Intent intent = new Intent("com.usdk.android.threeds.THREEDS2_SERVICE_INITIALIZED");
            intent.putExtra("success", true);
            p112h1.a.a(usdkThreeDS2ServiceImpl.f26118f).c(intent);
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Exception f26331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f26332b;

        public b(Exception exc, c cVar) {
            this.f26331a = exc;
            this.f26332b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            F f10 = (F) this.f26332b;
            f10.getClass();
            Charset charset = UsdkThreeDS2ServiceImpl.f26111h;
            Log.e("UsdkThreeDS2ServiceImpl", "3DS SDK initialization failed:", this.f26331a);
            E e10 = (E) f10.f26050a.f26054d;
            e10.getClass();
            UsdkThreeDS2ServiceImpl usdkThreeDS2ServiceImpl = e10.f26049a;
            usdkThreeDS2ServiceImpl.getClass();
            Intent intent = new Intent("com.usdk.android.threeds.THREEDS2_SERVICE_INITIALIZED");
            intent.putExtra("success", false);
            Error error = Error.GENERIC_SDK_ERROR;
            intent.putExtra("error_code", error.getCode());
            intent.putExtra("error_type", error.getDescription());
            p112h1.a.a(usdkThreeDS2ServiceImpl.f26118f).c(intent);
        }
    }

    public interface c {
    }

    public u0(Context context, List<String> list) {
        this.f26327a = context;
        this.f26328b = list;
    }
}
