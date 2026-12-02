package com.easytrip.user.ui.fragments.home.paymentMethods;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WebviewPayPalFragmentArgs.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/WebviewPayPalFragmentArgs;", "Landroidx/navigation/NavArgs;", "linkPayPal", "", "(Ljava/lang/String;)V", "getLinkPayPal", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class WebviewPayPalFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String linkPayPal;

    public static /* synthetic */ WebviewPayPalFragmentArgs copy$default(WebviewPayPalFragmentArgs webviewPayPalFragmentArgs, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = webviewPayPalFragmentArgs.linkPayPal;
        }
        return webviewPayPalFragmentArgs.copy(str);
    }

    @JvmStatic
    public static final WebviewPayPalFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final WebviewPayPalFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLinkPayPal() {
        return this.linkPayPal;
    }

    public final WebviewPayPalFragmentArgs copy(String linkPayPal) {
        Intrinsics.checkNotNullParameter(linkPayPal, "linkPayPal");
        return new WebviewPayPalFragmentArgs(linkPayPal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof WebviewPayPalFragmentArgs) && Intrinsics.areEqual(this.linkPayPal, ((WebviewPayPalFragmentArgs) other).linkPayPal);
    }

    public int hashCode() {
        return this.linkPayPal.hashCode();
    }

    public String toString() {
        return "WebviewPayPalFragmentArgs(linkPayPal=" + this.linkPayPal + ")";
    }

    public WebviewPayPalFragmentArgs(String linkPayPal) {
        Intrinsics.checkNotNullParameter(linkPayPal, "linkPayPal");
        this.linkPayPal = linkPayPal;
    }

    public final String getLinkPayPal() {
        return this.linkPayPal;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("linkPayPal", this.linkPayPal);
        return bundle;
    }

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        savedStateHandle.set("linkPayPal", this.linkPayPal);
        return savedStateHandle;
    }

    /* compiled from: WebviewPayPalFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/paymentMethods/WebviewPayPalFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/paymentMethods/WebviewPayPalFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final WebviewPayPalFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(WebviewPayPalFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("linkPayPal")) {
                String string = bundle.getString("linkPayPal");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"linkPayPal\" is marked as non-null but was passed a null value.");
                }
                return new WebviewPayPalFragmentArgs(string);
            }
            throw new IllegalArgumentException("Required argument \"linkPayPal\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final WebviewPayPalFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("linkPayPal")) {
                String str = (String) savedStateHandle.get("linkPayPal");
                if (str == null) {
                    throw new IllegalArgumentException("Argument \"linkPayPal\" is marked as non-null but was passed a null value");
                }
                return new WebviewPayPalFragmentArgs(str);
            }
            throw new IllegalArgumentException("Required argument \"linkPayPal\" is missing and does not have an android:defaultValue");
        }
    }
}
