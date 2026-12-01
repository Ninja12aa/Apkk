package com.grupopakar.zapateriaspakarapp.dto;

import androidx.camera.video.AudioStats;
import com.grupopakar.zapateriaspakarapp.enums.ActionOriginPreferences;
import com.grupopakar.zapateriaspakarapp.utils.Strings;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* compiled from: PreferencesDTO.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000245B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBK\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J?\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\rHÖ\u0001J\t\u0010+\u001a\u00020\u0003HÖ\u0001J%\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00002\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0001¢\u0006\u0002\b3R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u00066"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO;", "", "nombreComercial", "", "departamento", "origen", "Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;", "precio", "", "idCliente", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;DLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;DLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNombreComercial", "()Ljava/lang/String;", "setNombreComercial", "(Ljava/lang/String;)V", "getDepartamento", "setDepartamento", "getOrigen", "()Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;", "setOrigen", "(Lcom/grupopakar/zapateriaspakarapp/enums/ActionOriginPreferences;)V", "getPrecio", "()D", "setPrecio", "(D)V", "getIdCliente", "setIdCliente", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class PreferencesDTO {
    private String departamento;
    private String idCliente;
    private String nombreComercial;
    private ActionOriginPreferences origen;
    private double precio;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<KSerializer<Object>>[] $childSerializers = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.grupopakar.zapateriaspakarapp.dto.PreferencesDTO$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            KSerializer _childSerializers$_anonymous_;
            _childSerializers$_anonymous_ = PreferencesDTO._childSerializers$_anonymous_();
            return _childSerializers$_anonymous_;
        }
    }), null, null};

    public PreferencesDTO() {
        this((String) null, (String) null, (ActionOriginPreferences) null, AudioStats.AUDIO_AMPLITUDE_NONE, (String) null, 31, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
        return ActionOriginPreferences.INSTANCE.serializer();
    }

    public static /* synthetic */ PreferencesDTO copy$default(PreferencesDTO preferencesDTO, String str, String str2, ActionOriginPreferences actionOriginPreferences, double d, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preferencesDTO.nombreComercial;
        }
        if ((i & 2) != 0) {
            str2 = preferencesDTO.departamento;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            actionOriginPreferences = preferencesDTO.origen;
        }
        ActionOriginPreferences actionOriginPreferences2 = actionOriginPreferences;
        if ((i & 8) != 0) {
            d = preferencesDTO.precio;
        }
        double d2 = d;
        if ((i & 16) != 0) {
            str3 = preferencesDTO.idCliente;
        }
        return preferencesDTO.copy(str, str4, actionOriginPreferences2, d2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNombreComercial() {
        return this.nombreComercial;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDepartamento() {
        return this.departamento;
    }

    /* renamed from: component3, reason: from getter */
    public final ActionOriginPreferences getOrigen() {
        return this.origen;
    }

    /* renamed from: component4, reason: from getter */
    public final double getPrecio() {
        return this.precio;
    }

    /* renamed from: component5, reason: from getter */
    public final String getIdCliente() {
        return this.idCliente;
    }

    public final PreferencesDTO copy(String nombreComercial, String departamento, ActionOriginPreferences origen, double precio, String idCliente) {
        Intrinsics.checkNotNullParameter(departamento, "departamento");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        return new PreferencesDTO(nombreComercial, departamento, origen, precio, idCliente);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferencesDTO)) {
            return false;
        }
        PreferencesDTO preferencesDTO = (PreferencesDTO) other;
        return Intrinsics.areEqual(this.nombreComercial, preferencesDTO.nombreComercial) && Intrinsics.areEqual(this.departamento, preferencesDTO.departamento) && this.origen == preferencesDTO.origen && Double.compare(this.precio, preferencesDTO.precio) == 0 && Intrinsics.areEqual(this.idCliente, preferencesDTO.idCliente);
    }

    public int hashCode() {
        String str = this.nombreComercial;
        int hashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.departamento.hashCode()) * 31;
        ActionOriginPreferences actionOriginPreferences = this.origen;
        return ((((hashCode + (actionOriginPreferences != null ? actionOriginPreferences.hashCode() : 0)) * 31) + Double.hashCode(this.precio)) * 31) + this.idCliente.hashCode();
    }

    public String toString() {
        return "PreferencesDTO(nombreComercial=" + this.nombreComercial + ", departamento=" + this.departamento + ", origen=" + this.origen + ", precio=" + this.precio + ", idCliente=" + this.idCliente + ")";
    }

    /* compiled from: PreferencesDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/PreferencesDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<PreferencesDTO> serializer() {
            return PreferencesDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ PreferencesDTO(int i, String str, String str2, ActionOriginPreferences actionOriginPreferences, double d, String str3, SerializationConstructorMarker serializationConstructorMarker) {
        this.nombreComercial = (i & 1) == 0 ? Strings.lb_otros : str;
        if ((i & 2) == 0) {
            this.departamento = "";
        } else {
            this.departamento = str2;
        }
        if ((i & 4) == 0) {
            this.origen = ActionOriginPreferences.OT;
        } else {
            this.origen = actionOriginPreferences;
        }
        if ((i & 8) == 0) {
            this.precio = AudioStats.AUDIO_AMPLITUDE_NONE;
        } else {
            this.precio = d;
        }
        if ((i & 16) == 0) {
            this.idCliente = "";
        } else {
            this.idCliente = str3;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(PreferencesDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.nombreComercial, Strings.lb_otros)) {
            output.encodeNullableSerializableElement(serialDesc, 0, StringSerializer.INSTANCE, self.nombreComercial);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.departamento, "")) {
            output.encodeStringElement(serialDesc, 1, self.departamento);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.origen != ActionOriginPreferences.OT) {
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.origen);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || Double.compare(self.precio, AudioStats.AUDIO_AMPLITUDE_NONE) != 0) {
            output.encodeDoubleElement(serialDesc, 3, self.precio);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 4) && Intrinsics.areEqual(self.idCliente, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 4, self.idCliente);
    }

    public PreferencesDTO(String str, String departamento, ActionOriginPreferences actionOriginPreferences, double d, String idCliente) {
        Intrinsics.checkNotNullParameter(departamento, "departamento");
        Intrinsics.checkNotNullParameter(idCliente, "idCliente");
        this.nombreComercial = str;
        this.departamento = departamento;
        this.origen = actionOriginPreferences;
        this.precio = d;
        this.idCliente = idCliente;
    }

    public /* synthetic */ PreferencesDTO(String str, String str2, ActionOriginPreferences actionOriginPreferences, double d, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Strings.lb_otros : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? ActionOriginPreferences.OT : actionOriginPreferences, (i & 8) != 0 ? AudioStats.AUDIO_AMPLITUDE_NONE : d, (i & 16) == 0 ? str3 : "");
    }

    public final String getNombreComercial() {
        return this.nombreComercial;
    }

    public final void setNombreComercial(String str) {
        this.nombreComercial = str;
    }

    public final String getDepartamento() {
        return this.departamento;
    }

    public final void setDepartamento(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.departamento = str;
    }

    public final ActionOriginPreferences getOrigen() {
        return this.origen;
    }

    public final void setOrigen(ActionOriginPreferences actionOriginPreferences) {
        this.origen = actionOriginPreferences;
    }

    public final double getPrecio() {
        return this.precio;
    }

    public final void setPrecio(double d) {
        this.precio = d;
    }

    public final String getIdCliente() {
        return this.idCliente;
    }

    public final void setIdCliente(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idCliente = str;
    }
}
