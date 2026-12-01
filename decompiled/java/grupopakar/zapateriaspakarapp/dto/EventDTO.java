package com.grupopakar.zapateriaspakarapp.dto;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* compiled from: EventDTO.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000267BM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bBa\b\u0010\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\n\u0010\u0010J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003JO\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\rHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001J%\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0001¢\u0006\u0002\b5R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u00068"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;", "", "estatus", "", "fecha", "comentario", "usuario", "link", Constants.ScionAnalytics.PARAM_LABEL, "idReferencia", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getEstatus", "()Ljava/lang/String;", "setEstatus", "(Ljava/lang/String;)V", "getFecha", "setFecha", "getComentario", "setComentario", "getUsuario", "setUsuario", "getLink", "setLink", "getLabel", "setLabel", "getIdReferencia", "setIdReferencia", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class EventDTO {
    private String comentario;
    private String estatus;
    private String fecha;
    private String idReferencia;
    private String label;
    private String link;
    private String usuario;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public EventDTO() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ EventDTO copy$default(EventDTO eventDTO, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = eventDTO.estatus;
        }
        if ((i & 2) != 0) {
            str2 = eventDTO.fecha;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = eventDTO.comentario;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = eventDTO.usuario;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = eventDTO.link;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = eventDTO.label;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = eventDTO.idReferencia;
        }
        return eventDTO.copy(str, str8, str9, str10, str11, str12, str7);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEstatus() {
        return this.estatus;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFecha() {
        return this.fecha;
    }

    /* renamed from: component3, reason: from getter */
    public final String getComentario() {
        return this.comentario;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUsuario() {
        return this.usuario;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    /* renamed from: component6, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component7, reason: from getter */
    public final String getIdReferencia() {
        return this.idReferencia;
    }

    public final EventDTO copy(String estatus, String fecha, String comentario, String usuario, String link, String label, String idReferencia) {
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(comentario, "comentario");
        Intrinsics.checkNotNullParameter(usuario, "usuario");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(idReferencia, "idReferencia");
        return new EventDTO(estatus, fecha, comentario, usuario, link, label, idReferencia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventDTO)) {
            return false;
        }
        EventDTO eventDTO = (EventDTO) other;
        return Intrinsics.areEqual(this.estatus, eventDTO.estatus) && Intrinsics.areEqual(this.fecha, eventDTO.fecha) && Intrinsics.areEqual(this.comentario, eventDTO.comentario) && Intrinsics.areEqual(this.usuario, eventDTO.usuario) && Intrinsics.areEqual(this.link, eventDTO.link) && Intrinsics.areEqual(this.label, eventDTO.label) && Intrinsics.areEqual(this.idReferencia, eventDTO.idReferencia);
    }

    public int hashCode() {
        return (((((((((((this.estatus.hashCode() * 31) + this.fecha.hashCode()) * 31) + this.comentario.hashCode()) * 31) + this.usuario.hashCode()) * 31) + this.link.hashCode()) * 31) + this.label.hashCode()) * 31) + this.idReferencia.hashCode();
    }

    public String toString() {
        return "EventDTO(estatus=" + this.estatus + ", fecha=" + this.fecha + ", comentario=" + this.comentario + ", usuario=" + this.usuario + ", link=" + this.link + ", label=" + this.label + ", idReferencia=" + this.idReferencia + ")";
    }

    /* compiled from: EventDTO.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/EventDTO;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<EventDTO> serializer() {
            return EventDTO$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ EventDTO(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.estatus = "";
        } else {
            this.estatus = str;
        }
        if ((i & 2) == 0) {
            this.fecha = "";
        } else {
            this.fecha = str2;
        }
        if ((i & 4) == 0) {
            this.comentario = "";
        } else {
            this.comentario = str3;
        }
        if ((i & 8) == 0) {
            this.usuario = "";
        } else {
            this.usuario = str4;
        }
        if ((i & 16) == 0) {
            this.link = "";
        } else {
            this.link = str5;
        }
        if ((i & 32) == 0) {
            this.label = "";
        } else {
            this.label = str6;
        }
        if ((i & 64) == 0) {
            this.idReferencia = "";
        } else {
            this.idReferencia = str7;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(EventDTO self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.estatus, "")) {
            output.encodeStringElement(serialDesc, 0, self.estatus);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || !Intrinsics.areEqual(self.fecha, "")) {
            output.encodeStringElement(serialDesc, 1, self.fecha);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || !Intrinsics.areEqual(self.comentario, "")) {
            output.encodeStringElement(serialDesc, 2, self.comentario);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 3) || !Intrinsics.areEqual(self.usuario, "")) {
            output.encodeStringElement(serialDesc, 3, self.usuario);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 4) || !Intrinsics.areEqual(self.link, "")) {
            output.encodeStringElement(serialDesc, 4, self.link);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 5) || !Intrinsics.areEqual(self.label, "")) {
            output.encodeStringElement(serialDesc, 5, self.label);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 6) && Intrinsics.areEqual(self.idReferencia, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 6, self.idReferencia);
    }

    public EventDTO(String estatus, String fecha, String comentario, String usuario, String link, String label, String idReferencia) {
        Intrinsics.checkNotNullParameter(estatus, "estatus");
        Intrinsics.checkNotNullParameter(fecha, "fecha");
        Intrinsics.checkNotNullParameter(comentario, "comentario");
        Intrinsics.checkNotNullParameter(usuario, "usuario");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(idReferencia, "idReferencia");
        this.estatus = estatus;
        this.fecha = fecha;
        this.comentario = comentario;
        this.usuario = usuario;
        this.link = link;
        this.label = label;
        this.idReferencia = idReferencia;
    }

    public /* synthetic */ EventDTO(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7);
    }

    public final String getEstatus() {
        return this.estatus;
    }

    public final void setEstatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.estatus = str;
    }

    public final String getFecha() {
        return this.fecha;
    }

    public final void setFecha(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.fecha = str;
    }

    public final String getComentario() {
        return this.comentario;
    }

    public final void setComentario(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.comentario = str;
    }

    public final String getUsuario() {
        return this.usuario;
    }

    public final void setUsuario(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.usuario = str;
    }

    public final String getLink() {
        return this.link;
    }

    public final void setLink(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.link = str;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    public final String getIdReferencia() {
        return this.idReferencia;
    }

    public final void setIdReferencia(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.idReferencia = str;
    }
}
