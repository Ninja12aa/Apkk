package com.medallia.mobile.sdk.internal.eventbus.events.model;

import android.support.v4.media.session.c;
import androidx.camera.camera2.pipe.internal.j;
import com.medallia.digital.mobilesdk.S0;
import io.flutter.plugins.firebase.analytics.Constants;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FormField.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\r\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001cB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u0004\u0018\u00018\u0000X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\r\u001d\u001e\u001f !\"#$%&'()¨\u0006*"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "T", "", "<init>", "()V", Constants.NAME, "", "getName", "()Ljava/lang/String;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "value", "getValue", "()Ljava/lang/Object;", "Text", "Image", "TextArea", "TextInput", "Email", "RadioButtons", "Checkboxes", "Rating1to7", "Rating1to10", "Rating0to10", "Rating", "NPS", "Dropdown", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Checkboxes;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Dropdown;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Email;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Image;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$NPS;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$RadioButtons;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating0to10;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to10;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to7;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Text;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$TextArea;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$TextInput;", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class FormField<T> {

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J%\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Checkboxes;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/util/List;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Checkboxes extends FormField<List<? extends String>> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final List<String> value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Checkboxes(@NotNull String name, @Nullable List<String> list) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = list;
            this.type = FormFieldType.CHECKBOXES;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Checkboxes copy$default(Checkboxes checkboxes, String str, List list, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = checkboxes.name;
            }
            if ((i10 & 2) != 0) {
                list = checkboxes.value;
            }
            return checkboxes.copy(str, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        public final List<String> component2() {
            return this.value;
        }

        @NotNull
        public final Checkboxes copy(@NotNull String name, @Nullable List<String> value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Checkboxes(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Checkboxes)) {
                return false;
            }
            Checkboxes checkboxes = (Checkboxes) other;
            return Intrinsics.a(this.name, checkboxes.name) && Intrinsics.a(this.value, checkboxes.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public List<? extends String> getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            List<String> list = this.value;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Checkboxes(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Dropdown;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Dropdown extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Dropdown(@NotNull String name, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = str;
            this.type = FormFieldType.DROPDOWN;
        }

        public static /* synthetic */ Dropdown copy$default(Dropdown dropdown, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = dropdown.name;
            }
            if ((i10 & 2) != 0) {
                str2 = dropdown.value;
            }
            return dropdown.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Dropdown copy(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Dropdown(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Dropdown)) {
                return false;
            }
            Dropdown dropdown = (Dropdown) other;
            return Intrinsics.a(this.name, dropdown.name) && Intrinsics.a(this.value, dropdown.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return j.n("Dropdown(name=", this.name, ", value=", this.value, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Email;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Email extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Email(@NotNull String name, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = str;
            this.type = FormFieldType.EMAIL;
        }

        public static /* synthetic */ Email copy$default(Email email, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = email.name;
            }
            if ((i10 & 2) != 0) {
                str2 = email.value;
            }
            return email.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Email copy(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Email(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Email)) {
                return false;
            }
            Email email = (Email) other;
            return Intrinsics.a(this.name, email.name) && Intrinsics.a(this.value, email.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return j.n("Email(name=", this.name, ", value=", this.value, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Image;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "value", "getValue", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Image extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Image(@NotNull String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.type = FormFieldType.IMAGE;
        }

        public static /* synthetic */ Image copy$default(Image image, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = image.name;
            }
            return image.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Image copy(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Image(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.a(this.name, ((Image) other).name);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return c.k("Image(name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$NPS;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$NPS;", "equals", "", "other", "", "hashCode", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NPS extends FormField<Integer> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final Integer value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NPS(@NotNull String name, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = num;
            this.type = FormFieldType.NPS;
        }

        public static /* synthetic */ NPS copy$default(NPS nps, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = nps.name;
            }
            if ((i10 & 2) != 0) {
                num = nps.value;
            }
            return nps.copy(str, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getValue() {
            return this.value;
        }

        @NotNull
        public final NPS copy(@NotNull String name, @Nullable Integer value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new NPS(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NPS)) {
                return false;
            }
            NPS nps = (NPS) other;
            return Intrinsics.a(this.name, nps.name) && Intrinsics.a(this.value, nps.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.value;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "NPS(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$RadioButtons;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RadioButtons extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RadioButtons(@NotNull String name, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = str;
            this.type = FormFieldType.RADIO_BUTTONS;
        }

        public static /* synthetic */ RadioButtons copy$default(RadioButtons radioButtons, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = radioButtons.name;
            }
            if ((i10 & 2) != 0) {
                str2 = radioButtons.value;
            }
            return radioButtons.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final RadioButtons copy(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new RadioButtons(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RadioButtons)) {
                return false;
            }
            RadioButtons radioButtons = (RadioButtons) other;
            return Intrinsics.a(this.name, radioButtons.name) && Intrinsics.a(this.value, radioButtons.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return j.n("RadioButtons(name=", this.name, ", value=", this.value, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating;", "equals", "", "other", "", "hashCode", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rating extends FormField<Integer> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final Integer value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rating(@NotNull String name, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = num;
            this.type = FormFieldType.RATING;
        }

        public static /* synthetic */ Rating copy$default(Rating rating, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rating.name;
            }
            if ((i10 & 2) != 0) {
                num = rating.value;
            }
            return rating.copy(str, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getValue() {
            return this.value;
        }

        @NotNull
        public final Rating copy(@NotNull String name, @Nullable Integer value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Rating(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating)) {
                return false;
            }
            Rating rating = (Rating) other;
            return Intrinsics.a(this.name, rating.name) && Intrinsics.a(this.value, rating.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.value;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating0to10;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating0to10;", "equals", "", "other", "", "hashCode", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rating0to10 extends FormField<Integer> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final Integer value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rating0to10(@NotNull String name, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = num;
            this.type = FormFieldType.RATING_0_TO_10;
        }

        public static /* synthetic */ Rating0to10 copy$default(Rating0to10 rating0to10, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rating0to10.name;
            }
            if ((i10 & 2) != 0) {
                num = rating0to10.value;
            }
            return rating0to10.copy(str, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getValue() {
            return this.value;
        }

        @NotNull
        public final Rating0to10 copy(@NotNull String name, @Nullable Integer value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Rating0to10(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating0to10)) {
                return false;
            }
            Rating0to10 rating0to10 = (Rating0to10) other;
            return Intrinsics.a(this.name, rating0to10.name) && Intrinsics.a(this.value, rating0to10.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.value;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating0to10(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to10;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to10;", "equals", "", "other", "", "hashCode", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rating1to10 extends FormField<Integer> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final Integer value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rating1to10(@NotNull String name, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = num;
            this.type = FormFieldType.RATING_1_TO_10;
        }

        public static /* synthetic */ Rating1to10 copy$default(Rating1to10 rating1to10, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rating1to10.name;
            }
            if ((i10 & 2) != 0) {
                num = rating1to10.value;
            }
            return rating1to10.copy(str, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getValue() {
            return this.value;
        }

        @NotNull
        public final Rating1to10 copy(@NotNull String name, @Nullable Integer value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Rating1to10(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating1to10)) {
                return false;
            }
            Rating1to10 rating1to10 = (Rating1to10) other;
            return Intrinsics.a(this.name, rating1to10.name) && Intrinsics.a(this.value, rating1to10.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.value;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating1to10(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0011\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to7;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getName", "()Ljava/lang/String;", "getValue", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Rating1to7;", "equals", "", "other", "", "hashCode", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Rating1to7 extends FormField<Integer> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final Integer value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Rating1to7(@NotNull String name, @Nullable Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = num;
            this.type = FormFieldType.RATING_1_TO_7;
        }

        public static /* synthetic */ Rating1to7 copy$default(Rating1to7 rating1to7, String str, Integer num, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = rating1to7.name;
            }
            if ((i10 & 2) != 0) {
                num = rating1to7.value;
            }
            return rating1to7.copy(str, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getValue() {
            return this.value;
        }

        @NotNull
        public final Rating1to7 copy(@NotNull String name, @Nullable Integer value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Rating1to7(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rating1to7)) {
                return false;
            }
            Rating1to7 rating1to7 = (Rating1to7) other;
            return Intrinsics.a(this.name, rating1to7.name) && Intrinsics.a(this.value, rating1to7.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public Integer getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Integer num = this.value;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "Rating1to7(name=" + this.name + ", value=" + this.value + ")";
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\f\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$Text;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "value", "getValue", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Text extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(@NotNull String name) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.type = FormFieldType.TEXT;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = text.name;
            }
            return text.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Text copy(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Text(name);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.a(this.name, ((Text) other).name);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return c.k("Text(name=", this.name, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$TextArea;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextArea extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextArea(@NotNull String name, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = str;
            this.type = FormFieldType.TEXT_AREA;
        }

        public static /* synthetic */ TextArea copy$default(TextArea textArea, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = textArea.name;
            }
            if ((i10 & 2) != 0) {
                str2 = textArea.value;
            }
            return textArea.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final TextArea copy(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TextArea(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextArea)) {
                return false;
            }
            TextArea textArea = (TextArea) other;
            return Intrinsics.a(this.name, textArea.name) && Intrinsics.a(this.value, textArea.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return j.n("TextArea(name=", this.name, ", value=", this.value, ")");
        }
    }

    /* JADX INFO: compiled from: FormField.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u001f\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0002HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField$TextInput;", "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormField;", "", Constants.NAME, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getValue", S0.f24292a, "Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "getType", "()Lcom/medallia/mobile/sdk/internal/eventbus/events/model/FormFieldType;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "medallia-mobile-bridge-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class TextInput extends FormField<String> {

        @NotNull
        private final String name;

        @NotNull
        private final FormFieldType type;

        @Nullable
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TextInput(@NotNull String name, @Nullable String str) {
            super(null);
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.value = str;
            this.type = FormFieldType.TEXT_INPUT;
        }

        public static /* synthetic */ TextInput copy$default(TextInput textInput, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = textInput.name;
            }
            if ((i10 & 2) != 0) {
                str2 = textInput.value;
            }
            return textInput.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final TextInput copy(@NotNull String name, @Nullable String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new TextInput(name, value);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TextInput)) {
                return false;
            }
            TextInput textInput = (TextInput) other;
            return Intrinsics.a(this.name, textInput.name) && Intrinsics.a(this.value, textInput.value);
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public String getName() {
            return this.name;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @NotNull
        public FormFieldType getType() {
            return this.type;
        }

        @Override // com.medallia.mobile.sdk.internal.eventbus.events.model.FormField
        @Nullable
        public String getValue() {
            return this.value;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.value;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return j.n("TextInput(name=", this.name, ", value=", this.value, ")");
        }
    }

    private FormField() {
    }

    public /* synthetic */ FormField(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public abstract String getName();

    @NotNull
    public abstract FormFieldType getType();

    @Nullable
    public abstract T getValue();
}
