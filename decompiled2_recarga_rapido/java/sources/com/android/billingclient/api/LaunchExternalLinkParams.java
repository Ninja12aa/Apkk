package com.android.billingclient.api;

import android.net.Uri;
import android.text.TextUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: com.android.billingclient:billing@@9.0.0 */
/* loaded from: classes.dex */
public final class LaunchExternalLinkParams {
    private final Uri zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;

    /* compiled from: com.android.billingclient:billing@@9.0.0 */
    /* loaded from: classes.dex */
    public static final class Builder {
        private Uri zza;
        private int zzb = 0;
        private int zzc = 0;
        private int zzd = 0;

        private Builder() {
        }

        /* synthetic */ Builder(zzdt zzdtVar) {
        }

        public LaunchExternalLinkParams build() {
            int i = this.zzc;
            if (i == 0) {
                throw new IllegalArgumentException("Link type is required.");
            }
            int i2 = this.zzb;
            if (i2 == 0) {
                throw new IllegalArgumentException("Launch mode is required.");
            }
            if (i2 == 1 || i != 2) {
                int i3 = this.zzd;
                if (i3 == 0) {
                    throw new IllegalArgumentException("Billing program is required.");
                }
                zzdt zzdtVar = null;
                if (i3 == 5) {
                    if (!TextUtils.isEmpty(null)) {
                        if (this.zzc != 1) {
                            throw new IllegalArgumentException("Link type must be LINK_TO_DIGITAL_CONTENT_OFFER for side by side billing with an external link.");
                        }
                    } else {
                        throw new IllegalArgumentException("External transaction token is required for side by side billing with an external link.");
                    }
                }
                Uri uri = this.zza;
                if (uri == null) {
                    throw new IllegalArgumentException("URI must be set.");
                }
                if (uri.getScheme() == null) {
                    throw new IllegalArgumentException("URI must have a scheme.");
                }
                return new LaunchExternalLinkParams(this, zzdtVar);
            }
            throw new IllegalArgumentException("App downloads must launch in an external browser or app.");
        }

        public Builder setBillingProgram(int i) {
            this.zzd = i;
            return this;
        }

        public Builder setLaunchMode(int i) {
            this.zzb = i;
            return this;
        }

        public Builder setLinkType(int i) {
            this.zzc = i;
            return this;
        }

        public Builder setLinkUri(Uri uri) {
            this.zza = uri;
            return this;
        }
    }

    /* compiled from: com.android.billingclient:billing@@9.0.0 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LaunchMode {
        public static final int CALLER_WILL_LAUNCH_LINK = 2;
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    /* compiled from: com.android.billingclient:billing@@9.0.0 */
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface LinkType {
        public static final int LINK_TO_APP_DOWNLOAD = 2;
        public static final int LINK_TO_DIGITAL_CONTENT_OFFER = 1;
        public static final int LINK_TYPE_UNSPECIFIED = 0;
    }

    /* synthetic */ LaunchExternalLinkParams(Builder builder, zzdt zzdtVar) {
        this.zza = builder.zza;
        this.zzb = builder.zzb;
        this.zzc = builder.zzc;
        this.zzd = builder.zzd;
    }

    public static Builder newBuilder() {
        return new Builder(null);
    }

    public int getBillingProgram() {
        return this.zzd;
    }

    public int getLaunchMode() {
        return this.zzb;
    }

    public int getLinkType() {
        return this.zzc;
    }

    public Uri getLinkUri() {
        return this.zza;
    }
}
