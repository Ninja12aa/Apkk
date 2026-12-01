package com.grupopakar.zapateriaspakarapp.dto;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: InvoiceDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002CDB\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012B§\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0011\u0010\u0017J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u0095\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u0014HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001J%\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019¨\u0006E"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "", "razonSocial", "", "rfc", "regimenFsical", "usoCFDI", "correo", "telefono", "numeroPedido", "calle", "numCalle", "cp", "colonia", "ciudad", "estado", "base64", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getRazonSocial", "()Ljava/lang/String;", "getRfc", "getRegimenFsical", "getUsoCFDI", "getCorreo", "getTelefono", "getNumeroPedido", "getCalle", "getNumCalle", "getCp", "getColonia", "getCiudad", "getEstado", "getBase64", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class InvoiceDTO {
    public static final int $stable = 0;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String base64;
    private final String calle;
    private final String ciudad;
    private final String colonia;
    private final String correo;
    private final String cp;
    private final String estado;
    private final String numCalle;
    private final String numeroPedido;
    private final String razonSocial;
    private final String regimenFsical;
    private final String rfc;
    private final String telefono;
    private final String usoCFDI;

    public InvoiceDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 16383, (DefaultConstructorMarker) null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getRazonSocial() {
        return this.razonSocial;
    }

    /* renamed from: component10, reason: from getter */
    public final String getCp() {
        return this.cp;
    }

    /* renamed from: component11, reason: from getter */
    public final String getColonia() {
        return this.colonia;
    }

    /* renamed from: component12, reason: from getter */
    public final String getCiudad() {
        return this.ciudad;
    }

    /* renamed from: component13, reason: from getter */
    public final String getEstado() {
        return this.estado;
    }

    /* renamed from: component14, reason: from getter */
    public final String getBase64() {
        return this.base64;
    }

    /* renamed from: component2, reason: from getter */
    public final String getRfc() {
        return this.rfc;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRegimenFsical() {
        return this.regimenFsical;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUsoCFDI() {
        return this.usoCFDI;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCorreo() {
        return this.correo;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTelefono() {
        return this.telefono;
    }

    /* renamed from: component7, reason: from getter */
    public final String getNumeroPedido() {
        return this.numeroPedido;
    }

    /* renamed from: component8, reason: from getter */
    public final String getCalle() {
        return this.calle;
    }

    /* renamed from: component9, reason: from getter */
    public final String getNumCalle() {
        return this.numCalle;
    }

    public final InvoiceDTO copy(String razonSocial, String rfc, String regimenFsical, String usoCFDI, String correo, String telefono, String numeroPedido, String calle, String numCalle, String cp, String colonia, String ciudad, String estado, String base64) {
        Intrinsics.checkNotNullParameter(razonSocial, "razonSocial");
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(regimenFsical, "regimenFsical");
        Intrinsics.checkNotNullParameter(usoCFDI, "usoCFDI");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(numeroPedido, "numeroPedido");
        Intrinsics.checkNotNullParameter(calle, "calle");
        Intrinsics.checkNotNullParameter(numCalle, "numCalle");
        Intrinsics.checkNotNullParameter(cp, "cp");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(ciudad, "ciudad");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(base64, "base64");
        return new InvoiceDTO(razonSocial, rfc, regimenFsical, usoCFDI, correo, telefono, numeroPedido, calle, numCalle, cp, colonia, ciudad, estado, base64);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvoiceDTO)) {
            return false;
        }
        InvoiceDTO invoiceDTO = (InvoiceDTO) other;
        return Intrinsics.areEqual(this.razonSocial, invoiceDTO.razonSocial) && Intrinsics.areEqual(this.rfc, invoiceDTO.rfc) && Intrinsics.areEqual(this.regimenFsical, invoiceDTO.regimenFsical) && Intrinsics.areEqual(this.usoCFDI, invoiceDTO.usoCFDI) && Intrinsics.areEqual(this.correo, invoiceDTO.correo) && Intrinsics.areEqual(this.telefono, invoiceDTO.telefono) && Intrinsics.areEqual(this.numeroPedido, invoiceDTO.numeroPedido) && Intrinsics.areEqual(this.calle, invoiceDTO.calle) && Intrinsics.areEqual(this.numCalle, invoiceDTO.numCalle) && Intrinsics.areEqual(this.cp, invoiceDTO.cp) && Intrinsics.areEqual(this.colonia, invoiceDTO.colonia) && Intrinsics.areEqual(this.ciudad, invoiceDTO.ciudad) && Intrinsics.areEqual(this.estado, invoiceDTO.estado) && Intrinsics.areEqual(this.base64, invoiceDTO.base64);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.razonSocial.hashCode() * 31) + this.rfc.hashCode()) * 31) + this.regimenFsical.hashCode()) * 31) + this.usoCFDI.hashCode()) * 31) + this.correo.hashCode()) * 31) + this.telefono.hashCode()) * 31) + this.numeroPedido.hashCode()) * 31) + this.calle.hashCode()) * 31) + this.numCalle.hashCode()) * 31) + this.cp.hashCode()) * 31) + this.colonia.hashCode()) * 31) + this.ciudad.hashCode()) * 31) + this.estado.hashCode()) * 31) + this.base64.hashCode();
    }

    public String toString() {
        return "InvoiceDTO(razonSocial=" + this.razonSocial + ", rfc=" + this.rfc + ", regimenFsical=" + this.regimenFsical + ", usoCFDI=" + this.usoCFDI + ", correo=" + this.correo + ", telefono=" + this.telefono + ", numeroPedido=" + this.numeroPedido + ", calle=" + this.calle + ", numCalle=" + this.numCalle + ", cp=" + this.cp + ", colonia=" + this.colonia + ", ciudad=" + this.ciudad + ", estado=" + this.estado + ", base64=" + this.base64 + ")";
    }

    /* compiled from: InvoiceDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/InvoiceDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<InvoiceDTO> serializer() {
            return InvoiceDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ InvoiceDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.razonSocial = "";
        } else {
            this.razonSocial = str;
        }
        if ((i & 2) == 0) {
            this.rfc = "";
        } else {
            this.rfc = str2;
        }
        if ((i & 4) == 0) {
            this.regimenFsical = "";
        } else {
            this.regimenFsical = str3;
        }
        if ((i & 8) == 0) {
            this.usoCFDI = "";
        } else {
            this.usoCFDI = str4;
        }
        if ((i & 16) == 0) {
            this.correo = "";
        } else {
            this.correo = str5;
        }
        if ((i & 32) == 0) {
            this.telefono = "";
        } else {
            this.telefono = str6;
        }
        if ((i & 64) == 0) {
            this.numeroPedido = "";
        } else {
            this.numeroPedido = str7;
        }
        if ((i & 128) == 0) {
            this.calle = "";
        } else {
            this.calle = str8;
        }
        if ((i & 256) == 0) {
            this.numCalle = "";
        } else {
            this.numCalle = str9;
        }
        if ((i & 512) == 0) {
            this.cp = "";
        } else {
            this.cp = str10;
        }
        if ((i & 1024) == 0) {
            this.colonia = "";
        } else {
            this.colonia = str11;
        }
        if ((i & 2048) == 0) {
            this.ciudad = "";
        } else {
            this.ciudad = str12;
        }
        if ((i & 4096) == 0) {
            this.estado = "";
        } else {
            this.estado = str13;
        }
        if ((i & 8192) == 0) {
            this.base64 = "";
        } else {
            this.base64 = str14;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(InvoiceDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.razonSocial, "")) {
            output.encodeStringElement(serialDesc, 0, self.razonSocial);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.rfc, "")) {
            output.encodeStringElement(serialDesc, 1, self.rfc);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.regimenFsical, "")) {
            output.encodeStringElement(serialDesc, 2, self.regimenFsical);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.usoCFDI, "")) {
            output.encodeStringElement(serialDesc, 3, self.usoCFDI);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.correo, "")) {
            output.encodeStringElement(serialDesc, 4, self.correo);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.telefono, "")) {
            output.encodeStringElement(serialDesc, 5, self.telefono);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 6) || !Intrinsics.areEqual(self.numeroPedido, "")) {
            output.encodeStringElement(serialDesc, 6, self.numeroPedido);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 7) || !Intrinsics.areEqual(self.calle, "")) {
            output.encodeStringElement(serialDesc, 7, self.calle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 8) || !Intrinsics.areEqual(self.numCalle, "")) {
            output.encodeStringElement(serialDesc, 8, self.numCalle);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 9) || !Intrinsics.areEqual(self.cp, "")) {
            output.encodeStringElement(serialDesc, 9, self.cp);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 10) || !Intrinsics.areEqual(self.colonia, "")) {
            output.encodeStringElement(serialDesc, 10, self.colonia);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 11) || !Intrinsics.areEqual(self.ciudad, "")) {
            output.encodeStringElement(serialDesc, 11, self.ciudad);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 12) || !Intrinsics.areEqual(self.estado, "")) {
            output.encodeStringElement(serialDesc, 12, self.estado);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 13) && Intrinsics.areEqual(self.base64, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 13, self.base64);
    }

    public InvoiceDTO(String razonSocial, String rfc, String regimenFsical, String usoCFDI, String correo, String telefono, String numeroPedido, String calle, String numCalle, String cp, String colonia, String ciudad, String estado, String base64) {
        Intrinsics.checkNotNullParameter(razonSocial, "razonSocial");
        Intrinsics.checkNotNullParameter(rfc, "rfc");
        Intrinsics.checkNotNullParameter(regimenFsical, "regimenFsical");
        Intrinsics.checkNotNullParameter(usoCFDI, "usoCFDI");
        Intrinsics.checkNotNullParameter(correo, "correo");
        Intrinsics.checkNotNullParameter(telefono, "telefono");
        Intrinsics.checkNotNullParameter(numeroPedido, "numeroPedido");
        Intrinsics.checkNotNullParameter(calle, "calle");
        Intrinsics.checkNotNullParameter(numCalle, "numCalle");
        Intrinsics.checkNotNullParameter(cp, "cp");
        Intrinsics.checkNotNullParameter(colonia, "colonia");
        Intrinsics.checkNotNullParameter(ciudad, "ciudad");
        Intrinsics.checkNotNullParameter(estado, "estado");
        Intrinsics.checkNotNullParameter(base64, "base64");
        this.razonSocial = razonSocial;
        this.rfc = rfc;
        this.regimenFsical = regimenFsical;
        this.usoCFDI = usoCFDI;
        this.correo = correo;
        this.telefono = telefono;
        this.numeroPedido = numeroPedido;
        this.calle = calle;
        this.numCalle = numCalle;
        this.cp = cp;
        this.colonia = colonia;
        this.ciudad = ciudad;
        this.estado = estado;
        this.base64 = base64;
    }

    public /* synthetic */ InvoiceDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & 128) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9, (i & 512) != 0 ? "" : str10, (i & 1024) != 0 ? "" : str11, (i & 2048) != 0 ? "" : str12, (i & 4096) != 0 ? "" : str13, (i & 8192) == 0 ? str14 : "");
    }

    public final String getRazonSocial() {
        return this.razonSocial;
    }

    public final String getRfc() {
        return this.rfc;
    }

    public final String getRegimenFsical() {
        return this.regimenFsical;
    }

    public final String getUsoCFDI() {
        return this.usoCFDI;
    }

    public final String getCorreo() {
        return this.correo;
    }

    public final String getTelefono() {
        return this.telefono;
    }

    public final String getNumeroPedido() {
        return this.numeroPedido;
    }

    public final String getCalle() {
        return this.calle;
    }

    public final String getNumCalle() {
        return this.numCalle;
    }

    public final String getCp() {
        return this.cp;
    }

    public final String getColonia() {
        return this.colonia;
    }

    public final String getCiudad() {
        return this.ciudad;
    }

    public final String getEstado() {
        return this.estado;
    }

    public final String getBase64() {
        return this.base64;
    }
}
