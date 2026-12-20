package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.mlkit.common.model.RemoteModel;
import java.io.File;

@KeepForSdk
/* loaded from: classes2.dex */
public interface ModelValidator {

    @KeepForSdk
    public static class ValidationResult {

        @RecentlyNonNull
        @KeepForSdk
        public static final ValidationResult VALID = new ValidationResult(ErrorCode.OK, null);
        private final ErrorCode zza;
        private final String zzb;

        @KeepForSdk
        public enum ErrorCode {
            OK,
            TFLITE_VERSION_INCOMPATIBLE,
            MODEL_FORMAT_INVALID
        }

        @KeepForSdk
        public ValidationResult(@RecentlyNonNull ErrorCode errorCode, String str) {
            this.zza = errorCode;
            this.zzb = str;
        }

        @RecentlyNonNull
        @KeepForSdk
        public ErrorCode getErrorCode() {
            return this.zza;
        }

        @RecentlyNullable
        @KeepForSdk
        public String getErrorMessage() {
            return this.zzb;
        }

        @KeepForSdk
        public boolean isValid() {
            return this.zza == ErrorCode.OK;
        }
    }

    @RecentlyNonNull
    @KeepForSdk
    ValidationResult validateModel(@RecentlyNonNull File file, @RecentlyNonNull RemoteModel remoteModel);
}
