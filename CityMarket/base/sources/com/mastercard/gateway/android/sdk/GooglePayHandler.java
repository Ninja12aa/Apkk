package com.mastercard.gateway.android.sdk;

import W5.C1246k;
import W5.K;
import X5.C1262b;
import X5.C1269i;
import X5.C1270j;
import X5.C1273m;
import X5.F;
import X5.G;
import X5.J;
import android.accounts.Account;
import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.C2986p;
import p174kotlin.jvm.internal.Intrinsics;
import p227o5.C3127d;
import p259q5.AbstractC3218t;
import p259q5.InterfaceC3213q;
import p275r5.C3247p;

/* JADX INFO: compiled from: GooglePay.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J]\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\n0\u00172\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\n0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\n0\u001c¢\u0006\u0004\b\u0015\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\r8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/mastercard/gateway/android/sdk/GooglePayHandler;", "", "<init>", "()V", "Landroid/app/Activity;", "activity", "LX5/m;", "paymentsClient", "LX5/j;", "request", "", "requestData", "(Landroid/app/Activity;LX5/m;LX5/j;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "Lcom/mastercard/gateway/android/sdk/GooglePayCallback;", "callback", "", "handleActivityResult", "(IILandroid/content/Intent;Lcom/mastercard/gateway/android/sdk/GooglePayCallback;)Z", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "success", "Lcom/google/android/gms/common/api/Status;", "error", "Lkotlin/Function0;", "cancelled", "(IILandroid/content/Intent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Z", "REQUEST_GOOGLE_PAY_LOAD_PAYMENT_DATA", "I", "gateway-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GooglePayHandler {

    @NotNull
    public static final GooglePayHandler INSTANCE = new GooglePayHandler();
    public static final int REQUEST_GOOGLE_PAY_LOAD_PAYMENT_DATA = 10001;

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GooglePayHandler$handleActivityResult$1, reason: invalid class name */
    /* JADX INFO: compiled from: GooglePay.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends C2986p implements Function1<JSONObject, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, GooglePayCallback.class, "onSuccess", "onSuccess(Lorg/json/JSONObject;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
            invoke2(jSONObject);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull JSONObject p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GooglePayCallback) this.receiver).onSuccess(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GooglePayHandler$handleActivityResult$2, reason: invalid class name */
    /* JADX INFO: compiled from: GooglePay.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends C2986p implements Function1<Status, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, GooglePayCallback.class, "onError", "onError(Lcom/google/android/gms/common/api/Status;)V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Status status) {
            invoke2(status);
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull Status p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            ((GooglePayCallback) this.receiver).onError(p10);
        }
    }

    /* JADX INFO: renamed from: com.mastercard.gateway.android.sdk.GooglePayHandler$handleActivityResult$3, reason: invalid class name */
    /* JADX INFO: compiled from: GooglePay.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass3 extends C2986p implements Function0<Unit> {
        public AnonymousClass3(Object obj) {
            super(0, obj, GooglePayCallback.class, "onCancelled", "onCancelled()V", 0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31176a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((GooglePayCallback) this.receiver).onCancelled();
        }
    }

    private GooglePayHandler() {
    }

    public static final boolean handleActivityResult(int requestCode, int resultCode, @Nullable Intent data, @NotNull GooglePayCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return INSTANCE.handleActivityResult(requestCode, resultCode, data, new AnonymousClass1(callback), new AnonymousClass2(callback), new AnonymousClass3(callback));
    }

    public static final void requestData(@NotNull Activity activity, @NotNull C1273m paymentsClient, @NotNull final C1270j request) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paymentsClient, "paymentsClient");
        Intrinsics.checkNotNullParameter(request, "request");
        paymentsClient.getClass();
        AbstractC3218t.a aVarA = AbstractC3218t.a();
        aVarA.f35175a = new InterfaceC3213q() { // from class: X5.v
            /* JADX WARN: Multi-variable type inference failed */
            @Override // p259q5.InterfaceC3213q
            public final void b(p5.a.b bVar, C1246k c1246k) {
                M5.v vVar = (M5.v) bVar;
                String packageName = vVar.f4667G.getPackageName();
                Bundle bundle = new Bundle();
                bundle.putInt("com.google.android.gms.wallet.EXTRA_ENVIRONMENT", vVar.f4668H);
                bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_ANDROID_PAY_BRAND", vVar.f4671K);
                bundle.putString("androidPackageName", packageName);
                String str = vVar.f4669I;
                if (!TextUtils.isEmpty(str)) {
                    bundle.putParcelable("com.google.android.gms.wallet.EXTRA_BUYER_ACCOUNT", new Account(str, "com.google"));
                }
                bundle.putInt("com.google.android.gms.wallet.EXTRA_THEME", vVar.f4670J);
                bundle.putBoolean("com.google.android.gms.wallet.EXTRA_USING_AUTO_RESOLVABLE_RESULT", true);
                M5.u uVar = new M5.u(c1246k);
                try {
                    M5.p pVar = (M5.p) vVar.y();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken(pVar.f4656f);
                    int i10 = M5.d.f4657a;
                    C1270j c1270j = request;
                    if (c1270j == null) {
                        parcelObtain.writeInt(0);
                    } else {
                        parcelObtain.writeInt(1);
                        c1270j.writeToParcel(parcelObtain, 0);
                    }
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(uVar);
                    try {
                        pVar.f4655e.transact(19, parcelObtain, null, 1);
                    } finally {
                        parcelObtain.recycle();
                    }
                } catch (RemoteException e10) {
                    Log.e("WalletClientImpl", "RemoteException getting payment data", e10);
                    Status status = Status.f17119f;
                    Bundle bundle2 = Bundle.EMPTY;
                    uVar.e0(status, null);
                }
            }
        };
        aVarA.f35177c = new C3127d[]{J.f9441a};
        aVarA.f35176b = true;
        aVarA.f35178d = 23707;
        K kH = paymentsClient.h(1, aVarA.a());
        int i10 = C1262b.f9445c;
        F f10 = new F();
        int iIncrementAndGet = F.f9433f.incrementAndGet();
        f10.f9434a = iIncrementAndGet;
        F.f9432e.put(iIncrementAndGet, f10);
        F.f9431d.postDelayed(f10, C1262b.f9443a);
        kH.addOnCompleteListener(f10);
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getFragmentManager().beginTransaction();
        int i11 = f10.f9434a;
        Bundle bundle = new Bundle();
        bundle.putInt("resolveCallId", i11);
        bundle.putInt("requestCode", REQUEST_GOOGLE_PAY_LOAD_PAYMENT_DATA);
        bundle.putLong("initializationElapsedRealtime", C1262b.f9444b);
        G g10 = new G();
        g10.setArguments(bundle);
        fragmentTransactionBeginTransaction.add(g10, "com.google.android.gms.wallet.AutoResolveHelper" + f10.f9434a).commit();
    }

    public final boolean handleActivityResult(int requestCode, int resultCode, @Nullable Intent data, @NotNull Function1<? super JSONObject, Unit> success, @NotNull Function1<? super Status, Unit> error, @NotNull Function0<Unit> cancelled) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(cancelled, "cancelled");
        if (requestCode != 10001) {
            return false;
        }
        p291s5.a aVarCreateFromParcel = null;
        if (resultCode == -1) {
            try {
                Intrinsics.c(data);
                Parcelable.Creator<C1269i> creator = C1269i.CREATOR;
                byte[] byteArrayExtra = data.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                if (byteArrayExtra != null) {
                    C3247p.h(creator);
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.unmarshall(byteArrayExtra, 0, byteArrayExtra.length);
                    parcelObtain.setDataPosition(0);
                    aVarCreateFromParcel = creator.createFromParcel(parcelObtain);
                    parcelObtain.recycle();
                }
                C1269i c1269i = (C1269i) aVarCreateFromParcel;
                Intrinsics.c(c1269i);
                success.invoke(new JSONObject(c1269i.f9490g));
            } catch (Exception unused) {
                Status RESULT_INTERNAL_ERROR = Status.f17119f;
                Intrinsics.checkNotNullExpressionValue(RESULT_INTERNAL_ERROR, "RESULT_INTERNAL_ERROR");
                error.invoke(RESULT_INTERNAL_ERROR);
            }
        } else if (resultCode == 0) {
            cancelled.invoke();
        } else if (resultCode == 1) {
            int i10 = C1262b.f9445c;
            aVarCreateFromParcel = data != null ? (Status) data.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
            Intrinsics.c(aVarCreateFromParcel);
            error.invoke(aVarCreateFromParcel);
        }
        return true;
    }
}
