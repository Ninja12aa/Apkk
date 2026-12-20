package io.flutter.plugins.localauth;

import B.l;
import android.util.Log;
import androidx.annotation.NonNull;
import io.flutter.plugin.common.BasicMessageChannel;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.MessageCodec;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public class Messages {

    public enum AuthClassification {
        WEAK(0),
        STRONG(1);

        final int index;

        AuthClassification(int i10) {
            this.index = i10;
        }
    }

    public static final class AuthOptions {

        @NonNull
        private Boolean biometricOnly;

        @NonNull
        private Boolean sensitiveTransaction;

        @NonNull
        private Boolean sticky;

        @NonNull
        private Boolean useErrorDialgs;

        public static final class Builder {
            private Boolean biometricOnly;
            private Boolean sensitiveTransaction;
            private Boolean sticky;
            private Boolean useErrorDialgs;

            @NonNull
            public AuthOptions build() {
                AuthOptions authOptions = new AuthOptions();
                authOptions.setBiometricOnly(this.biometricOnly);
                authOptions.setSensitiveTransaction(this.sensitiveTransaction);
                authOptions.setSticky(this.sticky);
                authOptions.setUseErrorDialgs(this.useErrorDialgs);
                return authOptions;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setBiometricOnly(@NonNull Boolean bool) {
                this.biometricOnly = bool;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setSensitiveTransaction(@NonNull Boolean bool) {
                this.sensitiveTransaction = bool;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setSticky(@NonNull Boolean bool) {
                this.sticky = bool;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setUseErrorDialgs(@NonNull Boolean bool) {
                this.useErrorDialgs = bool;
                return this;
            }
        }

        @NonNull
        public static AuthOptions fromList(@NonNull ArrayList<Object> arrayList) {
            AuthOptions authOptions = new AuthOptions();
            authOptions.setBiometricOnly((Boolean) arrayList.get(0));
            authOptions.setSensitiveTransaction((Boolean) arrayList.get(1));
            authOptions.setSticky((Boolean) arrayList.get(2));
            authOptions.setUseErrorDialgs((Boolean) arrayList.get(3));
            return authOptions;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AuthOptions.class != obj.getClass()) {
                return false;
            }
            AuthOptions authOptions = (AuthOptions) obj;
            return this.biometricOnly.equals(authOptions.biometricOnly) && this.sensitiveTransaction.equals(authOptions.sensitiveTransaction) && this.sticky.equals(authOptions.sticky) && this.useErrorDialgs.equals(authOptions.useErrorDialgs);
        }

        @NonNull
        public Boolean getBiometricOnly() {
            return this.biometricOnly;
        }

        @NonNull
        public Boolean getSensitiveTransaction() {
            return this.sensitiveTransaction;
        }

        @NonNull
        public Boolean getSticky() {
            return this.sticky;
        }

        @NonNull
        public Boolean getUseErrorDialgs() {
            return this.useErrorDialgs;
        }

        public int hashCode() {
            return Objects.hash(this.biometricOnly, this.sensitiveTransaction, this.sticky, this.useErrorDialgs);
        }

        public void setBiometricOnly(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"biometricOnly\" is null.");
            }
            this.biometricOnly = bool;
        }

        public void setSensitiveTransaction(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"sensitiveTransaction\" is null.");
            }
            this.sensitiveTransaction = bool;
        }

        public void setSticky(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"sticky\" is null.");
            }
            this.sticky = bool;
        }

        public void setUseErrorDialgs(@NonNull Boolean bool) {
            if (bool == null) {
                throw new IllegalStateException("Nonnull field \"useErrorDialgs\" is null.");
            }
            this.useErrorDialgs = bool;
        }

        @NonNull
        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(4);
            arrayList.add(this.biometricOnly);
            arrayList.add(this.sensitiveTransaction);
            arrayList.add(this.sticky);
            arrayList.add(this.useErrorDialgs);
            return arrayList;
        }
    }

    public enum AuthResult {
        SUCCESS(0),
        FAILURE(1),
        ERROR_ALREADY_IN_PROGRESS(2),
        ERROR_NO_ACTIVITY(3),
        ERROR_NOT_FRAGMENT_ACTIVITY(4),
        ERROR_NOT_AVAILABLE(5),
        ERROR_NOT_ENROLLED(6),
        ERROR_LOCKED_OUT_TEMPORARILY(7),
        ERROR_LOCKED_OUT_PERMANENTLY(8);

        final int index;

        AuthResult(int i10) {
            this.index = i10;
        }
    }

    public static final class AuthStrings {

        @NonNull
        private String biometricHint;

        @NonNull
        private String biometricNotRecognized;

        @NonNull
        private String biometricRequiredTitle;

        @NonNull
        private String cancelButton;

        @NonNull
        private String deviceCredentialsRequiredTitle;

        @NonNull
        private String deviceCredentialsSetupDescription;

        @NonNull
        private String goToSettingsButton;

        @NonNull
        private String goToSettingsDescription;

        @NonNull
        private String reason;

        @NonNull
        private String signInTitle;

        public static final class Builder {
            private String biometricHint;
            private String biometricNotRecognized;
            private String biometricRequiredTitle;
            private String cancelButton;
            private String deviceCredentialsRequiredTitle;
            private String deviceCredentialsSetupDescription;
            private String goToSettingsButton;
            private String goToSettingsDescription;
            private String reason;
            private String signInTitle;

            @NonNull
            public AuthStrings build() {
                AuthStrings authStrings = new AuthStrings();
                authStrings.setReason(this.reason);
                authStrings.setBiometricHint(this.biometricHint);
                authStrings.setBiometricNotRecognized(this.biometricNotRecognized);
                authStrings.setBiometricRequiredTitle(this.biometricRequiredTitle);
                authStrings.setCancelButton(this.cancelButton);
                authStrings.setDeviceCredentialsRequiredTitle(this.deviceCredentialsRequiredTitle);
                authStrings.setDeviceCredentialsSetupDescription(this.deviceCredentialsSetupDescription);
                authStrings.setGoToSettingsButton(this.goToSettingsButton);
                authStrings.setGoToSettingsDescription(this.goToSettingsDescription);
                authStrings.setSignInTitle(this.signInTitle);
                return authStrings;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setBiometricHint(@NonNull String str) {
                this.biometricHint = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setBiometricNotRecognized(@NonNull String str) {
                this.biometricNotRecognized = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setBiometricRequiredTitle(@NonNull String str) {
                this.biometricRequiredTitle = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setCancelButton(@NonNull String str) {
                this.cancelButton = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setDeviceCredentialsRequiredTitle(@NonNull String str) {
                this.deviceCredentialsRequiredTitle = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setDeviceCredentialsSetupDescription(@NonNull String str) {
                this.deviceCredentialsSetupDescription = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setGoToSettingsButton(@NonNull String str) {
                this.goToSettingsButton = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setGoToSettingsDescription(@NonNull String str) {
                this.goToSettingsDescription = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setReason(@NonNull String str) {
                this.reason = str;
                return this;
            }

            @NonNull
            @CanIgnoreReturnValue
            public Builder setSignInTitle(@NonNull String str) {
                this.signInTitle = str;
                return this;
            }
        }

        @NonNull
        public static AuthStrings fromList(@NonNull ArrayList<Object> arrayList) {
            AuthStrings authStrings = new AuthStrings();
            authStrings.setReason((String) arrayList.get(0));
            authStrings.setBiometricHint((String) arrayList.get(1));
            authStrings.setBiometricNotRecognized((String) arrayList.get(2));
            authStrings.setBiometricRequiredTitle((String) arrayList.get(3));
            authStrings.setCancelButton((String) arrayList.get(4));
            authStrings.setDeviceCredentialsRequiredTitle((String) arrayList.get(5));
            authStrings.setDeviceCredentialsSetupDescription((String) arrayList.get(6));
            authStrings.setGoToSettingsButton((String) arrayList.get(7));
            authStrings.setGoToSettingsDescription((String) arrayList.get(8));
            authStrings.setSignInTitle((String) arrayList.get(9));
            return authStrings;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AuthStrings.class != obj.getClass()) {
                return false;
            }
            AuthStrings authStrings = (AuthStrings) obj;
            return this.reason.equals(authStrings.reason) && this.biometricHint.equals(authStrings.biometricHint) && this.biometricNotRecognized.equals(authStrings.biometricNotRecognized) && this.biometricRequiredTitle.equals(authStrings.biometricRequiredTitle) && this.cancelButton.equals(authStrings.cancelButton) && this.deviceCredentialsRequiredTitle.equals(authStrings.deviceCredentialsRequiredTitle) && this.deviceCredentialsSetupDescription.equals(authStrings.deviceCredentialsSetupDescription) && this.goToSettingsButton.equals(authStrings.goToSettingsButton) && this.goToSettingsDescription.equals(authStrings.goToSettingsDescription) && this.signInTitle.equals(authStrings.signInTitle);
        }

        @NonNull
        public String getBiometricHint() {
            return this.biometricHint;
        }

        @NonNull
        public String getBiometricNotRecognized() {
            return this.biometricNotRecognized;
        }

        @NonNull
        public String getBiometricRequiredTitle() {
            return this.biometricRequiredTitle;
        }

        @NonNull
        public String getCancelButton() {
            return this.cancelButton;
        }

        @NonNull
        public String getDeviceCredentialsRequiredTitle() {
            return this.deviceCredentialsRequiredTitle;
        }

        @NonNull
        public String getDeviceCredentialsSetupDescription() {
            return this.deviceCredentialsSetupDescription;
        }

        @NonNull
        public String getGoToSettingsButton() {
            return this.goToSettingsButton;
        }

        @NonNull
        public String getGoToSettingsDescription() {
            return this.goToSettingsDescription;
        }

        @NonNull
        public String getReason() {
            return this.reason;
        }

        @NonNull
        public String getSignInTitle() {
            return this.signInTitle;
        }

        public int hashCode() {
            return Objects.hash(this.reason, this.biometricHint, this.biometricNotRecognized, this.biometricRequiredTitle, this.cancelButton, this.deviceCredentialsRequiredTitle, this.deviceCredentialsSetupDescription, this.goToSettingsButton, this.goToSettingsDescription, this.signInTitle);
        }

        public void setBiometricHint(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricHint\" is null.");
            }
            this.biometricHint = str;
        }

        public void setBiometricNotRecognized(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricNotRecognized\" is null.");
            }
            this.biometricNotRecognized = str;
        }

        public void setBiometricRequiredTitle(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"biometricRequiredTitle\" is null.");
            }
            this.biometricRequiredTitle = str;
        }

        public void setCancelButton(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"cancelButton\" is null.");
            }
            this.cancelButton = str;
        }

        public void setDeviceCredentialsRequiredTitle(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"deviceCredentialsRequiredTitle\" is null.");
            }
            this.deviceCredentialsRequiredTitle = str;
        }

        public void setDeviceCredentialsSetupDescription(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"deviceCredentialsSetupDescription\" is null.");
            }
            this.deviceCredentialsSetupDescription = str;
        }

        public void setGoToSettingsButton(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"goToSettingsButton\" is null.");
            }
            this.goToSettingsButton = str;
        }

        public void setGoToSettingsDescription(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"goToSettingsDescription\" is null.");
            }
            this.goToSettingsDescription = str;
        }

        public void setReason(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"reason\" is null.");
            }
            this.reason = str;
        }

        public void setSignInTitle(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"signInTitle\" is null.");
            }
            this.signInTitle = str;
        }

        @NonNull
        public ArrayList<Object> toList() {
            ArrayList<Object> arrayList = new ArrayList<>(10);
            arrayList.add(this.reason);
            arrayList.add(this.biometricHint);
            arrayList.add(this.biometricNotRecognized);
            arrayList.add(this.biometricRequiredTitle);
            arrayList.add(this.cancelButton);
            arrayList.add(this.deviceCredentialsRequiredTitle);
            arrayList.add(this.deviceCredentialsSetupDescription);
            arrayList.add(this.goToSettingsButton);
            arrayList.add(this.goToSettingsDescription);
            arrayList.add(this.signInTitle);
            return arrayList;
        }
    }

    @Target({ElementType.METHOD})
    @Retention(RetentionPolicy.CLASS)
    public @interface CanIgnoreReturnValue {
    }

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(@NonNull String str, String str2, Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    public interface LocalAuthApi {
        @NonNull
        static MessageCodec<Object> getCodec() {
            return PigeonCodec.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$0(LocalAuthApi localAuthApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, localAuthApi.isDeviceSupported());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$1(LocalAuthApi localAuthApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, localAuthApi.deviceCanSupportBiometrics());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$2(LocalAuthApi localAuthApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, localAuthApi.stopAuthentication());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$3(LocalAuthApi localAuthApi, Object obj, BasicMessageChannel.Reply reply) {
            ArrayList<Object> arrayList = new ArrayList<>();
            try {
                arrayList.add(0, localAuthApi.getEnrolledBiometrics());
            } catch (Throwable th) {
                arrayList = Messages.wrapError(th);
            }
            reply.reply(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$setUp$4(LocalAuthApi localAuthApi, Object obj, final BasicMessageChannel.Reply reply) {
            final ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) obj;
            localAuthApi.authenticate((AuthOptions) arrayList2.get(0), (AuthStrings) arrayList2.get(1), new Result<AuthResult>() { // from class: io.flutter.plugins.localauth.Messages.LocalAuthApi.1
                @Override // io.flutter.plugins.localauth.Messages.Result
                public void error(Throwable th) {
                    reply.reply(Messages.wrapError(th));
                }

                @Override // io.flutter.plugins.localauth.Messages.Result
                public void success(AuthResult authResult) {
                    arrayList.add(0, authResult);
                    reply.reply(arrayList);
                }
            });
        }

        static void setUp(@NonNull BinaryMessenger binaryMessenger, LocalAuthApi localAuthApi) {
            setUp(binaryMessenger, "", localAuthApi);
        }

        static void setUp(@NonNull BinaryMessenger binaryMessenger, @NonNull String str, final LocalAuthApi localAuthApi) {
            String strConcat = str.isEmpty() ? "" : ".".concat(str);
            BasicMessageChannel basicMessageChannel = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.local_auth_android.LocalAuthApi.isDeviceSupported", strConcat), getCodec());
            if (localAuthApi != null) {
                final int i10 = 0;
                basicMessageChannel.setMessageHandler(new BasicMessageChannel.MessageHandler(localAuthApi) { // from class: io.flutter.plugins.localauth.e

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.LocalAuthApi f29053b;

                    {
                        this.f29053b = localAuthApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i10) {
                            case 0:
                                Messages.LocalAuthApi.lambda$setUp$0(this.f29053b, obj, reply);
                                break;
                            default:
                                Messages.LocalAuthApi.lambda$setUp$3(this.f29053b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel2 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.local_auth_android.LocalAuthApi.deviceCanSupportBiometrics", strConcat), getCodec());
            if (localAuthApi != null) {
                final int i11 = 0;
                basicMessageChannel2.setMessageHandler(new BasicMessageChannel.MessageHandler(localAuthApi) { // from class: io.flutter.plugins.localauth.f

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.LocalAuthApi f29055b;

                    {
                        this.f29055b = localAuthApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i11) {
                            case 0:
                                Messages.LocalAuthApi.lambda$setUp$1(this.f29055b, obj, reply);
                                break;
                            default:
                                Messages.LocalAuthApi.lambda$setUp$4(this.f29055b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel2.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel3 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.local_auth_android.LocalAuthApi.stopAuthentication", strConcat), getCodec());
            if (localAuthApi != null) {
                basicMessageChannel3.setMessageHandler(new BasicMessageChannel.MessageHandler() { // from class: io.flutter.plugins.localauth.g
                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        Messages.LocalAuthApi.lambda$setUp$2(this.f29056a, obj, reply);
                    }
                });
            } else {
                basicMessageChannel3.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel4 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.local_auth_android.LocalAuthApi.getEnrolledBiometrics", strConcat), getCodec());
            if (localAuthApi != null) {
                final int i12 = 1;
                basicMessageChannel4.setMessageHandler(new BasicMessageChannel.MessageHandler(localAuthApi) { // from class: io.flutter.plugins.localauth.e

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.LocalAuthApi f29053b;

                    {
                        this.f29053b = localAuthApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i12) {
                            case 0:
                                Messages.LocalAuthApi.lambda$setUp$0(this.f29053b, obj, reply);
                                break;
                            default:
                                Messages.LocalAuthApi.lambda$setUp$3(this.f29053b, obj, reply);
                                break;
                        }
                    }
                });
            } else {
                basicMessageChannel4.setMessageHandler(null);
            }
            BasicMessageChannel basicMessageChannel5 = new BasicMessageChannel(binaryMessenger, l.k("dev.flutter.pigeon.local_auth_android.LocalAuthApi.authenticate", strConcat), getCodec());
            if (localAuthApi == null) {
                basicMessageChannel5.setMessageHandler(null);
            } else {
                final int i13 = 1;
                basicMessageChannel5.setMessageHandler(new BasicMessageChannel.MessageHandler(localAuthApi) { // from class: io.flutter.plugins.localauth.f

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ Messages.LocalAuthApi f29055b;

                    {
                        this.f29055b = localAuthApi;
                    }

                    @Override // io.flutter.plugin.common.BasicMessageChannel.MessageHandler
                    public final void onMessage(Object obj, BasicMessageChannel.Reply reply) {
                        switch (i13) {
                            case 0:
                                Messages.LocalAuthApi.lambda$setUp$1(this.f29055b, obj, reply);
                                break;
                            default:
                                Messages.LocalAuthApi.lambda$setUp$4(this.f29055b, obj, reply);
                                break;
                        }
                    }
                });
            }
        }

        void authenticate(@NonNull AuthOptions authOptions, @NonNull AuthStrings authStrings, @NonNull Result<AuthResult> result);

        @NonNull
        Boolean deviceCanSupportBiometrics();

        @NonNull
        List<AuthClassification> getEnrolledBiometrics();

        @NonNull
        Boolean isDeviceSupported();

        @NonNull
        Boolean stopAuthentication();
    }

    public interface NullableResult<T> {
        void error(@NonNull Throwable th);

        void success(T t10);
    }

    public static class PigeonCodec extends StandardMessageCodec {
        public static final PigeonCodec INSTANCE = new PigeonCodec();

        private PigeonCodec() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public Object readValueOfType(byte b10, @NonNull ByteBuffer byteBuffer) {
            switch (b10) {
                case -127:
                    Object value = readValue(byteBuffer);
                    if (value == null) {
                        return null;
                    }
                    return AuthResult.values()[((Long) value).intValue()];
                case -126:
                    Object value2 = readValue(byteBuffer);
                    if (value2 == null) {
                        return null;
                    }
                    return AuthClassification.values()[((Long) value2).intValue()];
                case -125:
                    return AuthStrings.fromList((ArrayList) readValue(byteBuffer));
                case -124:
                    return AuthOptions.fromList((ArrayList) readValue(byteBuffer));
                default:
                    return super.readValueOfType(b10, byteBuffer);
            }
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        public void writeValue(@NonNull ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof AuthResult) {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((AuthResult) obj).index) : null);
                return;
            }
            if (obj instanceof AuthClassification) {
                byteArrayOutputStream.write(130);
                writeValue(byteArrayOutputStream, obj != null ? Integer.valueOf(((AuthClassification) obj).index) : null);
            } else if (obj instanceof AuthStrings) {
                byteArrayOutputStream.write(131);
                writeValue(byteArrayOutputStream, ((AuthStrings) obj).toList());
            } else if (!(obj instanceof AuthOptions)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(132);
                writeValue(byteArrayOutputStream, ((AuthOptions) obj).toList());
            }
        }
    }

    public interface Result<T> {
        void error(@NonNull Throwable th);

        void success(@NonNull T t10);
    }

    public interface VoidResult {
        void error(@NonNull Throwable th);

        void success();
    }

    @NonNull
    public static ArrayList<Object> wrapError(@NonNull Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }
}
