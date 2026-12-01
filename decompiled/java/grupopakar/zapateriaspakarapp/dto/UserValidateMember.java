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

/* compiled from: UserValidateMember.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002,-B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J1\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u000bHÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J%\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\b+R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012¨\u0006."}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;", "", "numeroTarjeta", "", "esClienteFrecuente", "", "esPakarClub", "vigencia", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;ZZLjava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getNumeroTarjeta", "()Ljava/lang/String;", "setNumeroTarjeta", "(Ljava/lang/String;)V", "getEsClienteFrecuente", "()Z", "setEsClienteFrecuente", "(Z)V", "getEsPakarClub", "setEsPakarClub", "getVigencia", "setVigencia", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$composeApp_release", "$serializer", "Companion", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Serializable
/* loaded from: classes3.dex */
public final /* data */ class UserValidateMember {
    private boolean esClienteFrecuente;
    private boolean esPakarClub;
    private String numeroTarjeta;
    private String vigencia;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public UserValidateMember() {
        this((String) null, false, false, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UserValidateMember copy$default(UserValidateMember userValidateMember, String str, boolean z, boolean z2, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = userValidateMember.numeroTarjeta;
        }
        if ((i & 2) != 0) {
            z = userValidateMember.esClienteFrecuente;
        }
        if ((i & 4) != 0) {
            z2 = userValidateMember.esPakarClub;
        }
        if ((i & 8) != 0) {
            str2 = userValidateMember.vigencia;
        }
        return userValidateMember.copy(str, z, z2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getNumeroTarjeta() {
        return this.numeroTarjeta;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEsClienteFrecuente() {
        return this.esClienteFrecuente;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEsPakarClub() {
        return this.esPakarClub;
    }

    /* renamed from: component4, reason: from getter */
    public final String getVigencia() {
        return this.vigencia;
    }

    public final UserValidateMember copy(String numeroTarjeta, boolean esClienteFrecuente, boolean esPakarClub, String vigencia) {
        Intrinsics.checkNotNullParameter(numeroTarjeta, "numeroTarjeta");
        Intrinsics.checkNotNullParameter(vigencia, "vigencia");
        return new UserValidateMember(numeroTarjeta, esClienteFrecuente, esPakarClub, vigencia);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserValidateMember)) {
            return false;
        }
        UserValidateMember userValidateMember = (UserValidateMember) other;
        return Intrinsics.areEqual(this.numeroTarjeta, userValidateMember.numeroTarjeta) && this.esClienteFrecuente == userValidateMember.esClienteFrecuente && this.esPakarClub == userValidateMember.esPakarClub && Intrinsics.areEqual(this.vigencia, userValidateMember.vigencia);
    }

    public int hashCode() {
        return (((((this.numeroTarjeta.hashCode() * 31) + Boolean.hashCode(this.esClienteFrecuente)) * 31) + Boolean.hashCode(this.esPakarClub)) * 31) + this.vigencia.hashCode();
    }

    public String toString() {
        return "UserValidateMember(numeroTarjeta=" + this.numeroTarjeta + ", esClienteFrecuente=" + this.esClienteFrecuente + ", esPakarClub=" + this.esPakarClub + ", vigencia=" + this.vigencia + ")";
    }

    /* compiled from: UserValidateMember.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/grupopakar/zapateriaspakarapp/dto/UserValidateMember;", "composeApp_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final KSerializer<UserValidateMember> serializer() {
            return UserValidateMember$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ UserValidateMember(int i, String str, boolean z, boolean z2, String str2, SerializationConstructorMarker serializationConstructorMarker) {
        if ((i & 1) == 0) {
            this.numeroTarjeta = "";
        } else {
            this.numeroTarjeta = str;
        }
        if ((i & 2) == 0) {
            this.esClienteFrecuente = false;
        } else {
            this.esClienteFrecuente = z;
        }
        if ((i & 4) == 0) {
            this.esPakarClub = false;
        } else {
            this.esPakarClub = z2;
        }
        if ((i & 8) == 0) {
            this.vigencia = "";
        } else {
            this.vigencia = str2;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$composeApp_release(UserValidateMember self, CompositeEncoder output, SerialDescriptor serialDesc) {
        if (output.shouldEncodeElementDefault(serialDesc, 0) || !Intrinsics.areEqual(self.numeroTarjeta, "")) {
            output.encodeStringElement(serialDesc, 0, self.numeroTarjeta);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 1) || self.esClienteFrecuente) {
            output.encodeBooleanElement(serialDesc, 1, self.esClienteFrecuente);
        }
        if (output.shouldEncodeElementDefault(serialDesc, 2) || self.esPakarClub) {
            output.encodeBooleanElement(serialDesc, 2, self.esPakarClub);
        }
        if (!output.shouldEncodeElementDefault(serialDesc, 3) && Intrinsics.areEqual(self.vigencia, "")) {
            return;
        }
        output.encodeStringElement(serialDesc, 3, self.vigencia);
    }

    public UserValidateMember(String numeroTarjeta, boolean z, boolean z2, String vigencia) {
        Intrinsics.checkNotNullParameter(numeroTarjeta, "numeroTarjeta");
        Intrinsics.checkNotNullParameter(vigencia, "vigencia");
        this.numeroTarjeta = numeroTarjeta;
        this.esClienteFrecuente = z;
        this.esPakarClub = z2;
        this.vigencia = vigencia;
    }

    public /* synthetic */ UserValidateMember(String str, boolean z, boolean z2, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? "" : str2);
    }

    public final String getNumeroTarjeta() {
        return this.numeroTarjeta;
    }

    public final void setNumeroTarjeta(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.numeroTarjeta = str;
    }

    public final boolean getEsClienteFrecuente() {
        return this.esClienteFrecuente;
    }

    public final void setEsClienteFrecuente(boolean z) {
        this.esClienteFrecuente = z;
    }

    public final boolean getEsPakarClub() {
        return this.esPakarClub;
    }

    public final void setEsPakarClub(boolean z) {
        this.esPakarClub = z;
    }

    public final String getVigencia() {
        return this.vigencia;
    }

    public final void setVigencia(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.vigencia = str;
    }
}
