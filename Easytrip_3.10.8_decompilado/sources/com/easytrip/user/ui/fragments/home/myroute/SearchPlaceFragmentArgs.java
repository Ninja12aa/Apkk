package com.easytrip.user.ui.fragments.home.myroute;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchPlaceFragmentArgs.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0015"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myroute/SearchPlaceFragmentArgs;", "Landroidx/navigation/NavArgs;", "searchType", "", "(Ljava/lang/String;)V", "getSearchType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toBundle", "Landroid/os/Bundle;", "toSavedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "toString", "Companion", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SearchPlaceFragmentArgs implements NavArgs {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String searchType;

    public static /* synthetic */ SearchPlaceFragmentArgs copy$default(SearchPlaceFragmentArgs searchPlaceFragmentArgs, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchPlaceFragmentArgs.searchType;
        }
        return searchPlaceFragmentArgs.copy(str);
    }

    @JvmStatic
    public static final SearchPlaceFragmentArgs fromBundle(Bundle bundle) {
        return INSTANCE.fromBundle(bundle);
    }

    @JvmStatic
    public static final SearchPlaceFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
        return INSTANCE.fromSavedStateHandle(savedStateHandle);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSearchType() {
        return this.searchType;
    }

    public final SearchPlaceFragmentArgs copy(String searchType) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        return new SearchPlaceFragmentArgs(searchType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SearchPlaceFragmentArgs) && Intrinsics.areEqual(this.searchType, ((SearchPlaceFragmentArgs) other).searchType);
    }

    public int hashCode() {
        return this.searchType.hashCode();
    }

    public String toString() {
        return "SearchPlaceFragmentArgs(searchType=" + this.searchType + ")";
    }

    public SearchPlaceFragmentArgs(String searchType) {
        Intrinsics.checkNotNullParameter(searchType, "searchType");
        this.searchType = searchType;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putString("searchType", this.searchType);
        return bundle;
    }

    public final SavedStateHandle toSavedStateHandle() {
        SavedStateHandle savedStateHandle = new SavedStateHandle();
        savedStateHandle.set("searchType", this.searchType);
        return savedStateHandle;
    }

    /* compiled from: SearchPlaceFragmentArgs.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/easytrip/user/ui/fragments/home/myroute/SearchPlaceFragmentArgs$Companion;", "", "()V", "fromBundle", "Lcom/easytrip/user/ui/fragments/home/myroute/SearchPlaceFragmentArgs;", "bundle", "Landroid/os/Bundle;", "fromSavedStateHandle", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "app_googleRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SearchPlaceFragmentArgs fromBundle(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            bundle.setClassLoader(SearchPlaceFragmentArgs.class.getClassLoader());
            if (bundle.containsKey("searchType")) {
                String string = bundle.getString("searchType");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"searchType\" is marked as non-null but was passed a null value.");
                }
                return new SearchPlaceFragmentArgs(string);
            }
            throw new IllegalArgumentException("Required argument \"searchType\" is missing and does not have an android:defaultValue");
        }

        @JvmStatic
        public final SearchPlaceFragmentArgs fromSavedStateHandle(SavedStateHandle savedStateHandle) {
            Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
            if (savedStateHandle.contains("searchType")) {
                String str = (String) savedStateHandle.get("searchType");
                if (str == null) {
                    throw new IllegalArgumentException("Argument \"searchType\" is marked as non-null but was passed a null value");
                }
                return new SearchPlaceFragmentArgs(str);
            }
            throw new IllegalArgumentException("Required argument \"searchType\" is missing and does not have an android:defaultValue");
        }
    }
}
